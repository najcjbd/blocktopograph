package com.mithrilmania.blocktopograph.chunk;

import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.block.KnownBlockRepr;
import com.mithrilmania.blocktopograph.block.LegacyBlockCompat;
import com.mithrilmania.blocktopograph.map.Biome;
import com.mithrilmania.blocktopograph.map.Dimension;

import java.nio.ByteBuffer;

/**
 * v0.9.x (and early 1.0 legacy terrain) chunk stored in a single LegacyTerrain (0x30) record:
 * 32768 block ids, 16384 metadata nibbles, 16384 skylight nibbles, 16384 blocklight nibbles,
 * 256 height bytes and 256 x (biome id, r, g, b) entries.
 */
public final class PocketChunk extends Chunk {

    private static final int POS_BLOCK_IDS = 0;
    private static final int POS_META_DATA = 0x8000;
    private static final int POS_SKY_LIGHT = 0xc000;
    private static final int POS_BLOCK_LIGHT = 0x10000;
    private static final int POS_HEIGHTMAP = 0x14000;
    private static final int POS_BIOME_DATA = 0x14100;
    private static final int LENGTH = 0x14500;

    private volatile ByteBuffer mData;
    private boolean mDirty;
    private boolean mHasBlockLight;

    PocketChunk(WorldData worldData, Version version, int chunkX, int chunkZ, Dimension dimension) {
        super(worldData, version, chunkX, chunkZ, dimension);
        tryLoad();
    }

    private void tryLoad() {
        if (mData != null) return;
        try {
            WorldData worldData = mWorldData.get();
            byte[] rawData = worldData.getChunkData(mChunkX, mChunkZ, ChunkTag.V0_9_LEGACY_TERRAIN, mDimension, (byte) 0, false);
            if (rawData == null || rawData.length < POS_BIOME_DATA) {
                // 1.0/1.1 chunks do not have a LegacyTerrain record; treat as error/void here.
                mIsVoid = true;
                return;
            }
            byte[] data = new byte[LENGTH];
            System.arraycopy(rawData, 0, data, 0, Math.min(rawData.length, LENGTH));
            mData = ByteBuffer.wrap(data);
            mHasBlockLight = rawData.length >= POS_BLOCK_LIGHT;
            mIsVoid = false;
        } catch (Exception e) {
            mIsError = true;
            mIsVoid = true;
        }
    }

    private int getOffset(int x, int y, int z) {
        return (((x << 4) | z) << 7) | y;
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
        return 0;
    }

    @Override
    public int getHeightLimit() {
        return 128;
    }

    @Override
    public int getHeightMapValue(int x, int z) {
        if (x >= 16 || z >= 16 || x < 0 || z < 0 || mIsVoid) return 0;
        for (int y = 127; y >= 0; y--) {
            int offset = getOffset(x, y, z);
            if ((mData.get(POS_BLOCK_IDS + offset) & 0xff) != 0) return y + 1;
        }
        return 0;
    }

    @Override
    public int getBiome(int x, int z) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return 0;
        return mData.get(POS_BIOME_DATA + (get2dOffset(x, z) << 2)) & 0xff;
    }

    @Override
    public void setBiome(int x, int z, int id) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return;
        int offset = POS_BIOME_DATA + (get2dOffset(x, z) << 2);
        mData.put(offset, (byte) id);
        Biome biome = Biome.getBiome(id & 0xff);
        if (biome != null) {
            mData.put(offset + 1, (byte) biome.color.red);
            mData.put(offset + 2, (byte) biome.color.green);
            mData.put(offset + 3, (byte) biome.color.blue);
        }
        mDirty = true;
    }

    @Override
    public int getGrassColor(int x, int z) {
        if (mIsVoid || x < 0 || z < 0 || x >= 16 || z >= 16) return 0;
        int offset = POS_BIOME_DATA + (get2dOffset(x, z) << 2);
        int r = mData.get(offset + 1) & 0xff;
        int g = mData.get(offset + 2) & 0xff;
        int b = mData.get(offset + 3) & 0xff;
        if (r == 0 && g == 0 && b == 0) {
            Biome biome = Biome.getBiome(getBiome(x, z));
            if (biome != null) return Color.rgb(biome.color.red, biome.color.green, biome.color.blue);
        }
        return Color.rgb(r, g, b);
    }

    @Nullable
    private KnownBlockRepr getKnownBlock(int x, int y, int z) {
        if (x >= 16 || y >= 128 || z >= 16 || x < 0 || y < 0 || z < 0 || mIsVoid) return null;
        int offset = getOffset(x, y, z);
        int id = mData.get(POS_BLOCK_IDS + offset) & 0xff;
        int data = mData.get(POS_META_DATA + (offset >>> 1));
        data = (offset & 1) == 1 ? ((data >>> 4) & 0xf) : (data & 0xf);
        return KnownBlockRepr.getBestBlock(id, data);
    }

    @NonNull
    @Override
    public BlockTemplate getBlockTemplate(int x, int y, int z, int layer) {
        KnownBlockRepr repr = getKnownBlock(x, y, z);
        if (repr == null) return BlockTemplates.getAirTemplate();
        return LegacyBlockCompat.toTemplate(repr);
    }

    @NonNull
    @Override
    public Block getBlock(int x, int y, int z, int layer) {
        KnownBlockRepr repr = getKnownBlock(x, y, z);
        if (repr == null) return BlockTemplates.getAirTemplate().getBlock();
        return LegacyBlockCompat.toBlock(repr);
    }

    @Override
    public void setBlock(int x, int y, int z, int layer, @NonNull Block block) {
        if (mIsVoid || x < 0 || y < 0 || z < 0 || x >= 16 || y >= 128 || z >= 16) return;
        KnownBlockRepr repr = LegacyBlockCompat.toLegacy(block);
        int offset = getOffset(x, y, z);
        mData.put(POS_BLOCK_IDS + offset, (byte) repr.id);
        int metaOffset = POS_META_DATA + (offset >>> 1);
        int raw = mData.get(metaOffset) & 0xff;
        if ((offset & 1) == 1) raw = (raw & 0x0f) | ((repr.subId & 0x0f) << 4);
        else raw = (raw & 0xf0) | (repr.subId & 0x0f);
        mData.put(metaOffset, (byte) raw);
        updateStoredHeight(x, z);
        mDirty = true;
    }

    private void updateStoredHeight(int x, int z) {
        int height = 0;
        for (int yy = 127; yy >= 0; yy--) {
            if ((mData.get(POS_BLOCK_IDS + getOffset(x, yy, z)) & 0xff) != 0) {
                height = yy + 1;
                break;
            }
        }
        mData.put(POS_HEIGHTMAP + get2dOffset(x, z), (byte) height);
    }

    @Override
    public int getBlockLightValue(int x, int y, int z) {
        if (mIsVoid || !mHasBlockLight || x >= 16 || y >= 128 || z >= 16 || x < 0 || y < 0 || z < 0) return 0;
        int offset = getOffset(x, y, z);
        int b = mData.get(POS_BLOCK_LIGHT + (offset >>> 1)) & 0xff;
        return (offset & 1) == 1 ? (b >>> 4) : (b & 0xf);
    }

    @Override
    public int getSkyLightValue(int x, int y, int z) {
        if (mIsVoid || x >= 16 || y >= 128 || z >= 16 || x < 0 || y < 0 || z < 0) return 0;
        int offset = getOffset(x, y, z);
        int b = mData.get(POS_SKY_LIGHT + (offset >>> 1)) & 0xff;
        return (offset & 1) == 1 ? (b >>> 4) : (b & 0xf);
    }

    @Override
    public int getHighestBlockYUnderAt(int x, int z, int y) {
        if (mIsVoid) return -1;
        int top = Math.min(y, 127);
        for (int yy = top; yy >= 0; yy--) {
            KnownBlockRepr repr = getKnownBlock(x & 0xf, yy, z & 0xf);
            if (repr != null && repr != KnownBlockRepr.B_0_0_AIR) return yy;
        }
        return -1;
    }

    @Override
    public int getCaveYUnderAt(int x, int z, int y) {
        if (mIsVoid) return -1;
        int top = Math.min(y, 127);
        for (int yy = top; yy >= 0; yy--) {
            KnownBlockRepr repr = getKnownBlock(x & 0xf, yy, z & 0xf);
            if (repr == KnownBlockRepr.B_0_0_AIR) return yy;
        }
        return -1;
    }

    @Override
    public void save() throws WorldData.WorldDBException {
        if (mIsError || mIsVoid || !mDirty) return;
        WorldData worldData = mWorldData.get();
        if (worldData == null) throw new RuntimeException("World data is null.");
        worldData.writeChunkData(mChunkX, mChunkZ, ChunkTag.V0_9_LEGACY_TERRAIN, mDimension, (byte) 0, false, mData.array());
        mDirty = false;
    }
}
