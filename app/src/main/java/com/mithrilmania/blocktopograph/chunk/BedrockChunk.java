package com.mithrilmania.blocktopograph.chunk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.BuildConfig;
import com.mithrilmania.blocktopograph.Log;
import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.chunk.terrain.TerrainSubChunk;
import com.mithrilmania.blocktopograph.map.Biome;
import com.mithrilmania.blocktopograph.map.Dimension;
import com.mithrilmania.blocktopograph.util.ColorUtil;
import com.mithrilmania.blocktopograph.util.Noise;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class BedrockChunk extends Chunk {

    private static final int POS_HEIGHTMAP = 0;
    private static final int POS_BIOME_DATA_2D = 0x200;
    private static final int POS_BIOME_DATA_LEGACY = 0x200;
    public static final int DATA2D_LENGTH = 0x300;
    private static final int DATA3D_MIN_LENGTH = 512;

    private boolean mHasBlockLight;
    private final boolean[] mDirtyList;
    private final boolean[] mVoidList;
    private final boolean[] mErrorList;
    private final TerrainSubChunk[] mTerrainSubChunks;
    private final int mMinSubChunk, mMaxSubChunk;
    private final int mMinY, mMaxY;

    private boolean mIs2dDirty;
    private boolean mHeightsDirty;
    private boolean mBiomesDirty;

    private ChunkTag m2dTag;
    private byte[] mData3D;
    private byte[] mData2D;

    private final int[] mHeights = new int[256];
    private final int[] mBiomes = new int[256];
    private final boolean[] mHeightsFromTerrain = new boolean[256];
    private boolean mHasStoredHeights;

    BedrockChunk(WorldData worldData, Version version, int chunkX, int chunkZ, Dimension dimension,
                 boolean createIfMissing) {
        super(worldData, version, chunkX, chunkZ, dimension);
        mMinY = version.getMinY(dimension);
        mMaxY = version.getMaxY(dimension);
        mMinSubChunk = version.getMinSubChunk(dimension);
        mMaxSubChunk = version.getMaxSubChunk(dimension);
        int count = Math.max(0, mMaxSubChunk - mMinSubChunk);
        mVoidList = new boolean[count];
        mErrorList = new boolean[count];
        mDirtyList = new boolean[count];
        mTerrainSubChunks = new TerrainSubChunk[count];
        load2dData(createIfMissing);
        mHasBlockLight = true;
        mIs2dDirty = false;
    }

    private void load2dData(boolean createIfMissing) {
        WorldData worldData = mWorldData.get();
        if (worldData == null) {
            mIsError = true;
            return;
        }
        try {
            byte[] data3d = null;
            byte[] data2d = null;
            byte[] data2dLegacy = null;
            if (mVersion.usesData3D()) {
                data3d = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_3D, mDimension, (byte) 0, false);
                if (data3d == null || data3d.length < DATA3D_MIN_LENGTH) {
                    data2d = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D, mDimension, (byte) 0, false);
                    if (data2d == null) {
                        data2dLegacy = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D_LEGACY, mDimension, (byte) 0, false);
                    }
                }
            } else {
                data2d = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D, mDimension, (byte) 0, false);
                if (data2d == null) {
                    data2dLegacy = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D_LEGACY, mDimension, (byte) 0, false);
                }
                if (data2d == null && data2dLegacy == null) {
                    data3d = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.DATA_3D, mDimension, (byte) 0, false);
                }
            }
            if (data3d != null && data3d.length >= DATA3D_MIN_LENGTH) {
                mData3D = data3d;
                m2dTag = ChunkTag.DATA_3D;
                parseData3D(mData3D, mHeights, mBiomes, mMinY);
                mHasStoredHeights = true;
            } else if (data2d != null) {
                mData2D = data2d;
                m2dTag = ChunkTag.DATA_2D;
                parseData2D(mData2D, mHeights, mBiomes);
                mHasStoredHeights = mData2D.length >= POS_HEIGHTMAP + 512;
            } else if (data2dLegacy != null) {
                mData2D = data2dLegacy;
                m2dTag = ChunkTag.DATA_2D_LEGACY;
                parseData2DLegacy(mData2D, mHeights, mBiomes);
                mHasStoredHeights = mData2D.length >= POS_HEIGHTMAP + 512;
            } else if (createIfMissing) {
                if (mVersion.usesData3D()) {
                    m2dTag = ChunkTag.DATA_3D;
                    mData3D = new byte[DATA3D_MIN_LENGTH];
                    java.util.Arrays.fill(mHeights, mMinY);
                    java.util.Arrays.fill(mBiomes, 1);
                    mHasStoredHeights = true;
                    mBiomesDirty = true;
                } else {
                    m2dTag = ChunkTag.DATA_2D;
                    mData2D = new byte[DATA2D_LENGTH];
                    mHasStoredHeights = true;
                }
            } else {
                // No 2D/3D helper record. Old chunks in upgraded worlds may rely on terrain only;
                // derive heights and biome lazily instead of invalidating the whole chunk.
                m2dTag = null;
                mHasStoredHeights = false;
                java.util.Arrays.fill(mBiomes, 0);
            }
        } catch (Exception e) {
            if (BuildConfig.DEBUG) Log.d(this, e);
            m2dTag = null;
            mHasStoredHeights = false;
        }
    }

    private static int readIntLE(byte[] data, int pos) {
        return (data[pos] & 0xff) | ((data[pos + 1] & 0xff) << 8)
                | ((data[pos + 2] & 0xff) << 16) | ((data[pos + 3] & 0xff) << 24);
    }

    private static int readShortLE(byte[] data, int pos) {
        return (short) ((data[pos] & 0xff) | ((data[pos + 1] & 0xff) << 8));
    }

    private static int readUnsignedShortLE(byte[] data, int pos) {
        return (data[pos] & 0xff) | ((data[pos + 1] & 0xff) << 8);
    }

    private static void writeShortLE(byte[] data, int pos, int value) {
        data[pos] = (byte) value;
        data[pos + 1] = (byte) (value >> 8);
    }

    static void parseData3D(byte[] data, int[] heights, int[] biomes, int minY) {
        if (data == null || data.length < DATA3D_MIN_LENGTH) return;
        // Data3D stores heights relative to the dimension's minimum Y.
        for (int i = 0; i < 256; i++) {
            heights[i] = readShortLE(data, i * 2) + minY;
        }
        java.util.Arrays.fill(biomes, 1); // plains fallback
        parseData3DBiomes(data, biomes);
    }

    static void parseData3DBiomes(byte[] data, int[] biomes) {
        int len = data.length;
        int off = DATA3D_MIN_LENGTH;
        while (off < len) {
            int header = data[off] & 0xff;
            if (header == 0xff) {
                off++;
                continue;
            }
            int bits = header >> 1;
            if (bits == 0) {
                if (off + 5 > len) break;
                int id = readIntLE(data, off + 1);
                java.util.Arrays.fill(biomes, id);
                off += 5;
                continue;
            }
            if (bits < 1 || bits > 16) return;
            int perWord = 32 / bits;
            int words = (4096 + perWord - 1) / perWord;
            int idxStart = off + 1;
            int idxEnd = idxStart + words * 4;
            if (idxEnd + 4 > len) return;
            int paletteSize = readIntLE(data, idxEnd);
            int palStart = idxEnd + 4;
            if (paletteSize <= 0 || paletteSize > 65536 || palStart + paletteSize * 4 > len) return;
            int[] palette = new int[paletteSize];
            for (int i = 0; i < paletteSize; i++) palette[i] = readIntLE(data, palStart + i * 4);
            int mask = bits >= 16 ? 0xffff : ((1 << bits) - 1);
            // Later storages are higher sub-chunks, so keep overwriting to end up with the top sub-chunk's biomes.
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    int idx = x * 256 + z * 16 + 15;
                    int wordIdx = idx / perWord;
                    int shift = (idx % perWord) * bits;
                    int word = readIntLE(data, idxStart + wordIdx * 4);
                    int local = (word >>> shift) & mask;
                    if (local >= paletteSize) local = 0;
                    biomes[(z << 4) | x] = palette[local];
                }
            }
            off = palStart + paletteSize * 4;
        }
    }

    static void parseData2D(byte[] data, int[] heights, int[] biomes) {
        if (data == null) return;
        if (data.length >= POS_HEIGHTMAP + 512) {
            for (int i = 0; i < 256; i++) {
                heights[i] = readUnsignedShortLE(data, POS_HEIGHTMAP + i * 2);
            }
        }
        java.util.Arrays.fill(biomes, 0);
        // 1.21.40.23+ may store 16-bit biome ids in Data2D (rare, Old world type).
        if (data.length >= POS_BIOME_DATA_2D + 512) {
            for (int i = 0; i < 256; i++) {
                biomes[i] = readUnsignedShortLE(data, POS_BIOME_DATA_2D + i * 2);
            }
        } else if (data.length >= POS_BIOME_DATA_2D + 256) {
            for (int i = 0; i < 256; i++) {
                biomes[i] = data[POS_BIOME_DATA_2D + i] & 0xff;
            }
        }
    }

    static void parseData2DLegacy(byte[] data, int[] heights, int[] biomes) {
        if (data == null) return;
        if (data.length >= POS_HEIGHTMAP + 512) {
            for (int i = 0; i < 256; i++) {
                heights[i] = readUnsignedShortLE(data, POS_HEIGHTMAP + i * 2);
            }
        }
        java.util.Arrays.fill(biomes, 0);
        if (data.length >= POS_BIOME_DATA_LEGACY + 1024) {
            for (int i = 0; i < 256; i++) {
                biomes[i] = data[POS_BIOME_DATA_LEGACY + i * 4] & 0xff;
            }
        }
    }

    static void writeHeights(byte[] data, int[] heights, int minY) {
        for (int i = 0; i < 256; i++) {
            int stored = heights[i] - minY;
            if (stored < 0) stored = 0;
            if (stored > 32767) stored = 32767;
            writeShortLE(data, i * 2, stored);
        }
    }

    static byte[] buildData3DBiomeSection(int[] biomes, boolean[] presentSubChunks) {
        int[] palette = new int[256];
        int paletteSize = 0;
        for (int i = 0; i < 256; i++) {
            int id = biomes[i];
            boolean found = false;
            for (int j = 0; j < paletteSize; j++) if (palette[j] == id) { found = true; break; }
            if (!found && paletteSize < palette.length) palette[paletteSize++] = id;
        }
        if (paletteSize == 0) palette[paletteSize++] = 1;
        int[] columnPaletteIdx = new int[256];
        for (int i = 0; i < 256; i++) {
            for (int j = 0; j < paletteSize; j++) if (palette[j] == biomes[i]) { columnPaletteIdx[i] = j; break; }
        }

        ByteBuffer storage = ByteBuffer.allocate(4096 * 4 + 64).order(ByteOrder.LITTLE_ENDIAN);
        if (paletteSize == 1) {
            storage.put((byte) 1); // bits=0, runtime flag set
            storage.putInt(palette[0]);
        } else {
            int bits = 16;
            for (int b : new int[]{1, 2, 3, 4, 5, 6, 8, 16}) {
                if (paletteSize <= (1 << b)) { bits = b; break; }
            }
            storage.put((byte) ((bits << 1) | 1));
            int perWord = 32 / bits;
            int words = (4096 + perWord - 1) / perWord;
            int[] wordVals = new int[words];
            int mask = bits >= 16 ? 0xffff : ((1 << bits) - 1);
            for (int i = 0; i < 4096; i++) {
                int x = i >> 8;
                int z = (i >> 4) & 0xf;
                int code = columnPaletteIdx[(z << 4) | x] & mask;
                wordVals[i / perWord] |= code << ((i % perWord) * bits);
            }
            for (int w : wordVals) storage.putInt(w);
            storage.putInt(paletteSize);
            for (int j = 0; j < paletteSize; j++) storage.putInt(palette[j]);
        }
        byte[] storageBytes = new byte[storage.position()];
        storage.flip();
        storage.get(storageBytes);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int count = presentSubChunks == null ? 0 : presentSubChunks.length;
        if (count == 0) {
            // Keep backwards compatible behavior when no presence info is supplied: one storage.
            out.write(storageBytes, 0, storageBytes.length);
            return out.toByteArray();
        }
        for (int i = 0; i < count; i++) {
            if (presentSubChunks[i]) out.write(storageBytes, 0, storageBytes.length);
            else out.write(0xff);
        }
        return out.toByteArray();
    }

    private int getSubChunkArrayIndex(int which) {
        return which - mMinSubChunk;
    }

    @Nullable
    private TerrainSubChunk getSubChunk(int which, boolean createIfMissing) {
        if (which < mMinSubChunk || which >= mMaxSubChunk) return null;
        int idx = getSubChunkArrayIndex(which);
        if (mIsError) return null;
        if (mVoidList[idx]) {
            if (!createIfMissing || mErrorList[idx]) return null;
            // The sub-chunk was missing on a previous read; allow creating it when editing.
            mVoidList[idx] = false;
        }
        TerrainSubChunk ret = mTerrainSubChunks[idx];
        if (ret == null) {
            byte[] raw;
            WorldData worldData = mWorldData.get();
            if (worldData == null) return null;
            try {
                raw = worldData.getChunkData(mChunkX, mChunkZ,
                        ChunkTag.TERRAIN, mDimension, (byte) which, true);
                if (raw == null && !createIfMissing) {
                    mVoidList[idx] = true;
                    return null;
                }
            } catch (Exception e) {
                if (BuildConfig.DEBUG) Log.d(this, e);
                mErrorList[idx] = true;
                mVoidList[idx] = true;
                return null;
            }
            if (raw == null || raw.length == 0) {
                int preferredVersion;
                if (mVersion.isLegacyNumericTerrain()) preferredVersion = 0;
                else if (mVersion.usesData3D()) preferredVersion = 9;
                else preferredVersion = 8;
                ret = TerrainSubChunk.createEmpty(preferredVersion, which);
            } else {
                ret = TerrainSubChunk.create(raw);
            }
            if (ret == null || ret.isError()) {
                mVoidList[idx] = true;
                mErrorList[idx] = true;
                return null;
            }
            if (!ret.hasBlockLight()) mHasBlockLight = false;
            mTerrainSubChunks[idx] = ret;
        }
        return ret;
    }

    private int get2dOffset(int x, int z) {
        return (z << 4) | x;
    }

    @Override
    public boolean supportsBlockLightValues() {
        return mHasBlockLight;
    }

    @Override
    public boolean supportsHeightMap() {
        return true;
    }

    @Override
    public int getMinY() {
        return mMinY;
    }

    @Override
    public int getHeightLimit() {
        return mMaxY;
    }

    private int computeHeightFromTerrain(int x, int z) {
        for (int which = mMaxSubChunk - 1; which >= mMinSubChunk; which--) {
            TerrainSubChunk subChunk = getSubChunk(which, false);
            if (subChunk == null) continue;
            for (int innerY = 15; innerY >= 0; innerY--) {
                if (subChunk.getBlockTemplate(x, innerY, z, 0) != BlockTemplates.getAirTemplate()) {
                    return (which << 4) + innerY + 1;
                }
            }
        }
        return mMinY;
    }

    @Override
    public int getHeightMapValue(int x, int z) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return 0;
        int idx = get2dOffset(x, z);
        // Missing or zeroed heightmaps (seen in real 1.18+ chunks and legacy-data chunks)
        // must fall back to scanning the terrain for the highest non-air block.
        if (!mHeightsFromTerrain[idx] && (!mHasStoredHeights || mHeights[idx] <= mMinY)) {
            mHeights[idx] = computeHeightFromTerrain(x, z);
            mHeightsFromTerrain[idx] = true;
        }
        return mHeights[idx];
    }

    private void setHeightMapValue(int x, int z, int height) {
        if (mIsVoid) return;
        mHeights[get2dOffset(x, z)] = height;
        mHasStoredHeights = true;
        mHeightsDirty = true;
        mIs2dDirty = true;
    }

    @Override
    public int getBiome(int x, int z) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return 0;
        return mBiomes[get2dOffset(x, z)];
    }

    @Override
    public void setBiome(int x, int z, int id) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return;
        mBiomes[get2dOffset(x, z)] = id;
        mBiomesDirty = true;
        mIs2dDirty = true;
    }

    private int getNoise(int x, int z) {
        double xval = (mChunkX << 4) | x;
        double zval = (mChunkZ << 4) | z;
        double oct1 = Noise.noise(
                (xval / 100.0) % 256 + 0.0001,
                (zval / 100.0) % 256 + 0.0001);
        double oct2 = Noise.noise(
                (xval / 20.0) % 256 + 0.0001,
                (zval / 20.0) % 256 + 0.0001);
        double oct3 = Noise.noise(
                (xval / 3.0) % 256 + 0.0001,
                (zval / 3.0) % 256 + 0.0001);
        return (int) (60 + (40 * oct1) + (14 * oct2) + (6 * oct3));
    }

    @Override
    public int getGrassColor(int x, int z) {
        int biomeId = getBiome(x, z) & 0xffff;
        Biome biome = Biome.getBiome(biomeId);
        if (biome == null) biome = Biome.PLAINS;
        int noise = getNoise(x, z);
        int r = 30 + (biome.color.red / 5) + noise;
        int g = 110 + (biome.color.green / 5) + noise;
        int b = 30 + (biome.color.blue / 5) + noise;
        return ColorUtil.truncateRgb(r, g, b);
    }

    @NonNull
    @Override
    public BlockTemplate getBlockTemplate(int x, int y, int z, int layer) {
        if (x >= 16 || y >= mMaxY || z >= 16 || x < 0 || y < mMinY || z < 0 || mIsVoid)
            return BlockTemplates.getAirTemplate();
        TerrainSubChunk subChunk = getSubChunk(y >> 4, false);
        if (subChunk == null)
            return BlockTemplates.getAirTemplate();
        return subChunk.getBlockTemplate(x, y & 0xf, z, layer);
    }

    @NonNull
    @Override
    public Block getBlock(int x, int y, int z, int layer) {
        if (x >= 16 || y >= mMaxY || z >= 16 || x < 0 || y < mMinY || z < 0 || mIsVoid)
            throw new IllegalArgumentException();
        TerrainSubChunk subChunk = getSubChunk(y >> 4, false);
        if (subChunk == null)
            return BlockTemplates.getAirTemplate().getBlock();
        return subChunk.getBlock(x, y & 0xf, z, layer);
    }

    @Override
    public void setBlock(int x, int y, int z, int layer, @NonNull Block block) {
        if (x >= 16 || y >= mMaxY || z >= 16 || x < 0 || y < mMinY || z < 0 || mIsVoid)
            return;
        int which = y >> 4;
        TerrainSubChunk subChunk = getSubChunk(which, true);
        if (subChunk == null) return;
        subChunk.setBlock(x, y & 0xf, z, layer, block);
        mDirtyList[getSubChunkArrayIndex(which)] = true;
        BlockTemplate template = BlockTemplates.getBest(block);
        int currentHeight = getHeightMapValue(x, z);
        if (template != BlockTemplates.getAirTemplate() && currentHeight < y + 1) {
            setHeightMapValue(x, z, y + 1);
        } else if (template == BlockTemplates.getAirTemplate() && currentHeight == y + 1) {
            int height = mMinY;
            for (int h = y - 1; h >= mMinY; h--) {
                if (getBlockTemplate(x, h, z) != BlockTemplates.getAirTemplate()) {
                    height = h + 1;
                    break;
                }
            }
            setHeightMapValue(x, z, height);
        }
    }

    @Override
    public int getBlockLightValue(int x, int y, int z) {
        if (!mHasBlockLight || x >= 16 || y >= mMaxY || z >= 16 || x < 0 || y < mMinY || z < 0 || mIsVoid)
            return 0;
        TerrainSubChunk subChunk = getSubChunk(y >> 4, false);
        if (subChunk == null) return 0;
        return subChunk.getBlockLightValue(x, y & 0xf, z);
    }

    @Override
    public int getSkyLightValue(int x, int y, int z) {
        if (x >= 16 || y >= mMaxY || z >= 16 || x < 0 || y < mMinY || z < 0 || mIsVoid)
            return 0;
        TerrainSubChunk subChunk = getSubChunk(y >> 4, false);
        if (subChunk == null) return 0;
        return subChunk.getSkyLightValue(x, y & 0xf, z);
    }

    @Override
    public int getHighestBlockYUnderAt(int x, int z, int y) {
        if (x >= 16 || z >= 16 || x < 0 || z < 0 || mIsVoid) return -1;
        if (y >= mMaxY) y = mMaxY - 1;
        if (y < mMinY) return -1;
        TerrainSubChunk subChunk;
        for (int which = y >> 4; which >= mMinSubChunk; which--) {
            subChunk = getSubChunk(which, false);
            if (subChunk == null) continue;
            for (int innerY = (which == (y >> 4)) ? y & 0xf : 15; innerY >= 0; innerY--) {
                if (subChunk.getBlockTemplate(x, innerY, z, 0) != BlockTemplates.getAirTemplate())
                    return (which << 4) | innerY;
            }
        }
        return -1;
    }

    @Override
    public int getCaveYUnderAt(int x, int z, int y) {
        if (x >= 16 || z >= 16 || x < 0 || z < 0 || mIsVoid) return -1;
        if (y >= mMaxY) y = mMaxY - 1;
        if (y < mMinY) return -1;
        TerrainSubChunk subChunk;
        for (int which = y >> 4; which >= mMinSubChunk; which--) {
            subChunk = getSubChunk(which, false);
            if (subChunk == null) continue;
            for (int innerY = (which == (y >> 4)) ? y & 0xf : 15; innerY >= 0; innerY--) {
                if (subChunk.getBlockTemplate(x, innerY, z, 0) == BlockTemplates.getAirTemplate())
                    return (which << 4) | innerY;
            }
        }
        return -1;
    }

    private void ensure2dBufferForWrite() {
        if (m2dTag == null) {
            m2dTag = mVersion.usesData3D() ? ChunkTag.DATA_3D : ChunkTag.DATA_2D;
        }
        if (m2dTag == ChunkTag.DATA_3D) {
            if (mData3D == null || mData3D.length < DATA3D_MIN_LENGTH) {
                byte[] b = new byte[DATA3D_MIN_LENGTH];
                if (mData3D != null) System.arraycopy(mData3D, 0, b, 0, Math.min(mData3D.length, b.length));
                mData3D = b;
                mBiomesDirty = true;
            }
        } else {
            int needed = m2dTag == ChunkTag.DATA_2D_LEGACY ? POS_BIOME_DATA_LEGACY + 1024 : DATA2D_LENGTH;
            if (mData2D == null || mData2D.length < needed) {
                byte[] b = new byte[needed];
                if (mData2D != null) System.arraycopy(mData2D, 0, b, 0, Math.min(mData2D.length, b.length));
                mData2D = b;
                mBiomesDirty = true;
            }
        }
    }

    private void flush2dData() {
        if (!mIs2dDirty) return;
        ensure2dBufferForWrite();
        if (m2dTag == ChunkTag.DATA_3D) {
            if (mHeightsDirty) {
                writeHeights(mData3D, mHeights, mMinY);
            }
            if (mBiomesDirty) {
                byte[] heightsPart = new byte[DATA3D_MIN_LENGTH];
                System.arraycopy(mData3D, 0, heightsPart, 0, DATA3D_MIN_LENGTH);
                int count = Math.max(1, mMaxSubChunk - mMinSubChunk);
                boolean[] present = new boolean[count];
                WorldData worldData = mWorldData.get();
                for (int i = 0; i < count; i++) {
                    if (mTerrainSubChunks[i] != null && !mErrorList[i]) {
                        present[i] = true;
                    } else if (mVoidList[i] || mErrorList[i]) {
                        present[i] = false;
                    } else if (worldData != null) {
                        int which = mMinSubChunk + i;
                        try {
                            present[i] = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.TERRAIN,
                                    mDimension, (byte) which, true) != null;
                        } catch (Exception e) {
                            present[i] = false;
                        }
                    }
                }
                byte[] biomePart = buildData3DBiomeSection(mBiomes, present);
                byte[] out = new byte[DATA3D_MIN_LENGTH + biomePart.length];
                System.arraycopy(heightsPart, 0, out, 0, DATA3D_MIN_LENGTH);
                System.arraycopy(biomePart, 0, out, DATA3D_MIN_LENGTH, biomePart.length);
                mData3D = out;
            }
        } else if (m2dTag == ChunkTag.DATA_2D_LEGACY) {
            if (mHeightsDirty) {
                for (int i = 0; i < 256; i++) writeShortLE(mData2D, POS_HEIGHTMAP + i * 2, mHeights[i]);
            }
            if (mBiomesDirty) {
                for (int i = 0; i < 256; i++) {
                    mData2D[POS_BIOME_DATA_LEGACY + i * 4] = (byte) (mBiomes[i] & 0xff);
                }
            }
        } else {
            boolean wideBiomes = mData2D.length >= POS_BIOME_DATA_2D + 512;
            if (mHeightsDirty) {
                for (int i = 0; i < 256; i++) writeShortLE(mData2D, POS_HEIGHTMAP + i * 2, Math.max(0, mHeights[i]));
            }
            if (mBiomesDirty) {
                if (wideBiomes) {
                    for (int i = 0; i < 256; i++) writeShortLE(mData2D, POS_BIOME_DATA_2D + i * 2, mBiomes[i]);
                } else {
                    for (int i = 0; i < 256; i++) mData2D[POS_BIOME_DATA_2D + i] = (byte) (mBiomes[i] & 0xff);
                }
            }
        }
        mHeightsDirty = false;
        mBiomesDirty = false;
    }

    @Override
    public void save() throws WorldData.WorldDBException, IOException {
        if (mIsError || mIsVoid) return;
        WorldData worldData = mWorldData.get();
        if (worldData == null) throw new RuntimeException("World data is null.");

        if (mIs2dDirty) {
            flush2dData();
            if (m2dTag == ChunkTag.DATA_3D) {
                worldData.writeChunkData(mChunkX, mChunkZ, ChunkTag.DATA_3D, mDimension, (byte) 0, false, mData3D);
            } else if (m2dTag == ChunkTag.DATA_2D_LEGACY) {
                worldData.writeChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D_LEGACY, mDimension, (byte) 0, false, mData2D);
            } else if (m2dTag == ChunkTag.DATA_2D) {
                worldData.writeChunkData(mChunkX, mChunkZ, ChunkTag.DATA_2D, mDimension, (byte) 0, false, mData2D);
            }
            mIs2dDirty = false;
        }

        for (int i = 0; i < mTerrainSubChunks.length; i++) {
            TerrainSubChunk subChunk = mTerrainSubChunks[i];
            if (subChunk == null || mVoidList[i] || !mDirtyList[i]) continue;
            int which = mMinSubChunk + i;
            subChunk.save(worldData, mChunkX, mChunkZ, mDimension, which);
            mDirtyList[i] = false;
        }
    }
}
