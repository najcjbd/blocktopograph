package com.mithrilmania.blocktopograph.chunk.terrain;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.BuildConfig;
import com.mithrilmania.blocktopograph.Log;
import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.block.BlockType;
import com.mithrilmania.blocktopograph.block.LegacyBlockCompat;
import com.mithrilmania.blocktopograph.chunk.ChunkTag;
import com.mithrilmania.blocktopograph.map.Dimension;
import com.mithrilmania.blocktopograph.nbt.convert.NBTInputStream;
import com.mithrilmania.blocktopograph.nbt.convert.NBTOutputStream;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;
import com.mithrilmania.blocktopograph.util.LittleEndianOutputStream;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class V1d2d13TerrainSubChunk extends TerrainSubChunk {

    private static final int[] VALID_BITS = {1, 2, 3, 4, 5, 6, 8, 16};

    // Sub-chunk format version actually used on disk: 1, 8 or 9 (or >9 treated as v9-like).
    private int mVersion;
    // For v9 this is stored in the sub-chunk header; for older formats it is the key index.
    private int mIndex;
    private int mDeclaredStorageCount = 1;
    private boolean mIsDualStorageSupported;
    private final BlockStorage[] mStorages = new BlockStorage[2];
    // Any layers beyond the first two are kept verbatim so that saving does not destroy them.
    private byte[] mExtraStorageBytes;

    V1d2d13TerrainSubChunk(int version, int index) {
        mVersion = version;
        mIndex = index;
        mDeclaredStorageCount = 1;
        mIsDualStorageSupported = version != 1;
        mStorages[0] = BlockStorage.createNew();
        mHasBlockLight = false;
        mHasSkyLight = false;
    }

    V1d2d13TerrainSubChunk(@NonNull byte[] raw) {
        mHasBlockLight = false;
        mHasSkyLight = false;
        if (raw.length == 0) {
            mIsError = true;
            mIsDualStorageSupported = true;
            return;
        }
        mVersion = raw[0] & 0xff;
        if (raw.length == 1) {
            // Uninitialized / empty sub-chunk: only the version byte was written.
            mDeclaredStorageCount = 1;
            mIsDualStorageSupported = mVersion != 1;
            mStorages[0] = BlockStorage.createNew();
            return;
        }
        int pos = 1;
        int count;
        switch (mVersion) {
            case 1:
                mIsDualStorageSupported = false;
                count = 1;
                break;
            case 8:
                mIsDualStorageSupported = true;
                count = raw[pos++] & 0xff;
                break;
            case 9:
            default:
                mIsDualStorageSupported = true;
                if (mVersion > 9) {
                    // Best-effort for future versions: assume v9 header layout.
                }
                if (pos >= raw.length) {
                    mIsError = true;
                    mStorages[0] = BlockStorage.createNew();
                    return;
                }
                count = raw[pos++] & 0xff;
                if (pos >= raw.length) {
                    mIsError = true;
                    mStorages[0] = BlockStorage.createNew();
                    return;
                }
                mIndex = raw[pos++]; // signed byte
                break;
        }
        if (count < 1) {
            mIsError = true;
            mStorages[0] = BlockStorage.createNew();
            return;
        }
        mDeclaredStorageCount = count;
        try {
            BlockStorage.Cursor cursor = new BlockStorage.Cursor(raw, pos);
            mStorages[0] = BlockStorage.load(cursor);
            if (count > 1 && cursor.pos < raw.length) {
                mStorages[1] = BlockStorage.load(cursor);
            }
            if (count > 2 && cursor.pos < raw.length) {
                mExtraStorageBytes = Arrays.copyOfRange(raw, cursor.pos, raw.length);
            }
        } catch (Exception e) {
            if (BuildConfig.DEBUG) Log.d(this, e);
            mIsError = true;
            if (mStorages[0] == null) mStorages[0] = BlockStorage.createNew();
        }
    }

    public int getVersion() {
        return mVersion;
    }

    public int getIndex() {
        return mIndex;
    }

    @NonNull
    @Override
    public BlockTemplate getBlockTemplate(int x, int y, int z, int layer) {
        if (mIsError) return BlockTemplates.getAirTemplate();
        BlockStorage storage = layer >= 0 && layer < mStorages.length ? mStorages[layer] : null;
        if (storage == null) return BlockTemplates.getAirTemplate();
        return storage.getBlock(x, y, z).template;
    }

    @NonNull
    @Override
    public Block getBlock(int x, int y, int z, int layer) {
        if (mIsError) return BlockTemplates.getAirTemplate().getBlock();
        BlockStorage storage = layer >= 0 && layer < mStorages.length ? mStorages[layer] : null;
        if (storage == null) return BlockTemplates.getAirTemplate().getBlock();
        return storage.getBlock(x, y, z).block;
    }

    @Override
    public void setBlock(int x, int y, int z, int layer, @NonNull Block block) {
        if (mIsError || layer < 0 || layer > 1 || (layer > 0 && !mIsDualStorageSupported)) {
            throw new RuntimeException();
        }
        BlockStorage storage = mStorages[layer];
        if (storage == null) {
            storage = BlockStorage.createNew();
            mStorages[layer] = storage;
        }
        if (storage.setBlockIfSpace(x, y, z, block)) return;
        storage = BlockStorage.extend(storage);
        mStorages[layer] = storage;
        storage.setBlockIfSpace(x, y, z, block);
    }

    @Override
    public int getBlockLightValue(int x, int y, int z) {
        return 0;
    }

    @Override
    public int getSkyLightValue(int x, int y, int z) {
        return 0;
    }

    byte[] serialize(int subChunk) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        LittleEndianOutputStream leos = new LittleEndianOutputStream(baos);
        int storageCount = 1;
        if (mStorages[1] != null) storageCount = 2;
        if (mDeclaredStorageCount > storageCount) storageCount = mDeclaredStorageCount;
        if (mVersion == 1) {
            leos.write(1);
            mStorages[0].write(leos);
        } else if (mVersion == 8) {
            leos.write(8);
            leos.write(storageCount);
            mStorages[0].write(leos);
            if (storageCount >= 2 && mStorages[1] != null) mStorages[1].write(leos);
        } else {
            // version 9 (and newer treated as v9-like)
            leos.write(mVersion);
            leos.write(storageCount);
            int index = mVersion == 9 ? mIndex : subChunk;
            if (mVersion > 9 && mIndex == 0) index = subChunk;
            leos.write(index & 0xff);
            mStorages[0].write(leos);
            if (storageCount >= 2 && mStorages[1] != null) mStorages[1].write(leos);
            if (mExtraStorageBytes != null) leos.write(mExtraStorageBytes);
        }
        leos.flush();
        return baos.toByteArray();
    }

    @Override
    public void save(WorldData worldData, int chunkX, int chunkZ, Dimension dimension, int subChunk) throws WorldData.WorldDBException, IOException {
        if (mIsError) return;
        byte[] arr = serialize(subChunk);
        worldData.writeChunkData(chunkX, chunkZ, ChunkTag.TERRAIN, dimension, (byte) subChunk, true, arr);
    }

    static final class BlockEntry {
        final Block block;
        final BlockTemplate template;

        BlockEntry(Block block, BlockTemplate template) {
            this.block = block;
            this.template = template;
        }
    }

    private static int maskFor(int bits) {
        return bits >= 16 ? 0xFFFF : ((1 << bits) - 1);
    }

    private static boolean blocksEqual(@NonNull Block a, @NonNull Block b) {
        if (a == b) return true;
        if (!Objects.equals(a.getName(), b.getName())) return false;
        if (!Arrays.deepEquals(a.getKnownProperties(), b.getKnownProperties())) return false;
        if (!Objects.equals(a.getCustomProperties(), b.getCustomProperties())) return false;
        return a.getStateVersion() == b.getStateVersion();
    }

    private static class BlockStorage {

        static final class Cursor {
            final byte[] data;
            int pos;

            Cursor(byte[] data, int pos) {
                this.data = data;
                this.pos = pos;
            }
        }

        private final byte[] raw;
        // records is a view into raw, little-endian uint32 words
        private final IntBuffer records;
        private final List<Block> palette;
        private final List<BlockTemplate> renderPalette;
        // Original NBT tags of palette entries read from disk; preserved on save.
        private final List<CompoundTag> rawPalette;
        private final int blockCodeLength;

        private BlockStorage() {
            blockCodeLength = 1;
            raw = new byte[512];
            ByteBuffer bbuff = ByteBuffer.wrap(raw);
            bbuff.order(ByteOrder.LITTLE_ENDIAN);
            records = bbuff.asIntBuffer();
            palette = new ArrayList<>(4);
            renderPalette = new ArrayList<>(4);
            rawPalette = new ArrayList<>(4);
            BlockTemplate air = BlockTemplates.getAirTemplate();
            renderPalette.add(air);
            palette.add(air.getBlock());
            rawPalette.add(null);
        }

        private BlockStorage(@NonNull Cursor cursor) throws IOException {
            byte[] data = cursor.data;
            int pos = cursor.pos;
            if (pos >= data.length) throw new IOException("Truncated block storage");
            int header = data[pos++] & 0xff;
            blockCodeLength = header >> 1;
            if (blockCodeLength < 0 || blockCodeLength > 16) throw new IOException("bits per block out of range: " + blockCodeLength);
            if (blockCodeLength == 0) {
                raw = new byte[0];
                records = IntBuffer.allocate(0);
            } else {
                int perWord = 32 / blockCodeLength;
                int words = (4096 + perWord - 1) / perWord;
                int byteCount = words * 4;
                if (pos + byteCount > data.length) throw new IOException("Truncated block indices");
                raw = Arrays.copyOfRange(data, pos, pos + byteCount);
                pos += byteCount;
                ByteBuffer bbuff = ByteBuffer.wrap(raw);
                bbuff.order(ByteOrder.LITTLE_ENDIAN);
                records = bbuff.asIntBuffer();
            }
            int paletteSize;
            if (blockCodeLength == 0) {
                // Single-value storage: Bedrock writes one palette NBT compound directly
                // after the header, without a 4-byte palette count.
                if (pos < data.length && (data[pos] & 0xff) == 0x0a) {
                    paletteSize = 1;
                } else {
                    if (pos + 4 > data.length) throw new IOException("Truncated palette size");
                    paletteSize = readIntLE(data, pos);
                    pos += 4;
                }
            } else {
                if (pos + 4 > data.length) throw new IOException("Truncated palette size");
                paletteSize = readIntLE(data, pos);
                pos += 4;
            }
            if (paletteSize < 0 || paletteSize > 65536) throw new IOException("Invalid palette size: " + paletteSize);
            palette = new ArrayList<>(Math.max(4, paletteSize));
            renderPalette = new ArrayList<>(Math.max(4, paletteSize));
            rawPalette = new ArrayList<>(Math.max(4, paletteSize));
            for (int i = 0; i < paletteSize; i++) {
                ByteArrayInputStream bais = new ByteArrayInputStream(data, pos, data.length - pos);
                NBTInputStream nis = new NBTInputStream(bais, false);
                Tag tag = nis.readTag();
                int consumed = nis.getReadCount();
                if (consumed <= 0) break;
                pos += consumed;
                CompoundTag compound;
                if (tag instanceof CompoundTag) {
                    compound = (CompoundTag) tag;
                } else {
                    continue;
                }
                Block block = deserializeBlock(compound);
                palette.add(block);
                rawPalette.add(compound);
                renderPalette.add(BlockTemplates.getBest(block));
            }
            if (palette.isEmpty()) {
                BlockTemplate air = BlockTemplates.getAirTemplate();
                palette.add(air.getBlock());
                renderPalette.add(air);
                rawPalette.add(null);
            }
            cursor.pos = pos;
        }

        private BlockStorage(@NonNull BlockStorage old) {
            int newBits = old.blockCodeLength + 1;
            if (old.blockCodeLength == 0) newBits = 1;
            else {
                for (int b : VALID_BITS) {
                    if (b > old.blockCodeLength) {
                        newBits = b;
                        break;
                    }
                    newBits = 16;
                }
            }
            if (newBits > 16) throw new RuntimeException("Block palette cannot grow beyond 16 bits");
            blockCodeLength = newBits;
            palette = new ArrayList<>(old.palette);
            renderPalette = new ArrayList<>(old.renderPalette);
            rawPalette = new ArrayList<>(old.rawPalette);
            int perWordNew = 32 / blockCodeLength;
            int wordsNew = (4096 + perWordNew - 1) / perWordNew;
            byte[] newRecs = new byte[wordsNew * 4];
            ByteBuffer newBb = ByteBuffer.wrap(newRecs);
            newBb.order(ByteOrder.LITTLE_ENDIAN);
            records = newBb.asIntBuffer();
            raw = newRecs;
            int oldBits = old.blockCodeLength;
            int oldPerWord = oldBits == 0 ? 4096 : 32 / oldBits;
            int newMask = maskFor(blockCodeLength);
            for (int i = 0; i < 4096; i++) {
                int oldIdx;
                if (oldBits == 0) oldIdx = 0;
                else {
                    int word = old.records.get(i / oldPerWord);
                    int shift = (i % oldPerWord) * oldBits;
                    oldIdx = (word >>> shift) & maskFor(oldBits);
                }
                int newWordIdx = i / perWordNew;
                int newShift = (i % perWordNew) * blockCodeLength;
                int cur = records.get(newWordIdx);
                cur |= (oldIdx & newMask) << newShift;
                records.put(newWordIdx, cur);
            }
        }

        private static int readIntLE(byte[] data, int pos) {
            return (data[pos] & 0xff) | ((data[pos + 1] & 0xff) << 8)
                    | ((data[pos + 2] & 0xff) << 16) | ((data[pos + 3] & 0xff) << 24);
        }

        public static BlockStorage createNew() {
            return new BlockStorage();
        }

        public static BlockStorage load(@NonNull Cursor cursor) throws IOException {
            return new BlockStorage(cursor);
        }

        public static BlockStorage extend(@NonNull BlockStorage storage) {
            return new BlockStorage(storage);
        }

        public boolean setBlockIfSpace(int x, int y, int z, @NonNull Block block) {
            int code = -1;
            for (int localId = 0, paletteSize = palette.size(); localId < paletteSize; localId++) {
                if (blocksEqual(block, palette.get(localId))) {
                    code = localId;
                    break;
                }
            }
            if (code < 0) {
                int max = blockCodeLength == 0 ? 1 : (1 << blockCodeLength);
                int size = palette.size();
                if (size >= max) return false;
                palette.add(block);
                renderPalette.add(BlockTemplates.getBest(block));
                rawPalette.add(null);
                code = size;
            }
            if (blockCodeLength == 0) return true;
            int codeOffset = getOffset(x, y, z);
            int intCapa = 32 / blockCodeLength;
            int whichInt = codeOffset / intCapa;
            int stick = records.get(whichInt);
            int shift = (codeOffset % intCapa) * blockCodeLength;
            int mask = maskFor(blockCodeLength);
            stick &= ~(mask << shift);
            stick |= (code & mask) << shift;
            records.put(whichInt, stick);
            return true;
        }

        public BlockEntry getBlock(int x, int y, int z) {
            int ind = 0;
            if (blockCodeLength != 0) {
                int codeOffset = getOffset(x, y, z);
                int intCapa = 32 / blockCodeLength;
                int whichInt = codeOffset / intCapa;
                if (whichInt < records.capacity()) {
                    int stick = records.get(whichInt);
                    ind = (stick >>> ((codeOffset % intCapa) * blockCodeLength)) & maskFor(blockCodeLength);
                }
            }
            if (ind < 0 || ind >= palette.size()) ind = 0;
            return new BlockEntry(palette.get(ind), renderPalette.get(ind));
        }

        private void write(@NonNull LittleEndianOutputStream stream) throws IOException {
            stream.write(blockCodeLength << 1);
            stream.write(raw);
            int size = palette.size();
            // Single-value storage has no palette count; the single NBT compound follows directly.
            if (blockCodeLength != 0) {
                stream.writeInt(size);
            }
            NBTOutputStream nos = new NBTOutputStream(stream, false, true);
            int defaultStateVersion = 2012;
            for (int i = 0; i < palette.size(); i++) {
                if (rawPalette.get(i) != null) {
                    Tag versionTag = rawPalette.get(i).getChildTagByKey(PALETTE_KEY_VERSION);
                    if (versionTag instanceof IntTag && ((IntTag) versionTag).getValue() != null) {
                        defaultStateVersion = ((IntTag) versionTag).getValue();
                        break;
                    }
                }
            }
            int limit = blockCodeLength == 0 ? 1 : size;
            for (int j = 0; j < limit; j++) {
                CompoundTag rawTag = rawPalette.get(j);
                if (rawTag != null) {
                    nos.writeTag(rawTag);
                } else {
                    nos.writeTag(serializeBlock(palette.get(j), defaultStateVersion));
                }
            }
        }

        private static final String PALETTE_KEY_ROOT = "";
        private static final String PALETTE_KEY_NAME = "name";
        private static final String PALETTE_KEY_STATES = "states";
        private static final String PALETTE_KEY_VAL = "val";
        private static final String PALETTE_KEY_VERSION = "version";

        private static CompoundTag serializeBlock(@NonNull Block block, int defaultStateVersion) {
            int version = block.getStateVersion();
            if (version == 2012) version = defaultStateVersion;
            ArrayList<Tag> children = new ArrayList<>(3);
            children.add(new StringTag(PALETTE_KEY_NAME, block.getName()));
            children.add(LegacyBlockCompat.buildStates(block));
            children.add(new IntTag(PALETTE_KEY_VERSION, version));
            return new CompoundTag(PALETTE_KEY_ROOT, children);
        }

        @NonNull
        private static Block deserializeBlock(@NonNull CompoundTag tag) {
            Tag nameTag = tag.getChildTagByKey(PALETTE_KEY_NAME);
            if (!(nameTag instanceof StringTag) || ((StringTag) nameTag).getValue() == null) {
                return BlockTemplates.getAirTemplate().getBlock();
            }
            String name = ((StringTag) nameTag).getValue();
            int version = 2012;
            Tag versionTag = tag.getChildTagByKey(PALETTE_KEY_VERSION);
            if (versionTag instanceof IntTag && ((IntTag) versionTag).getValue() != null) {
                version = ((IntTag) versionTag).getValue();
            }
            Tag statesTag = tag.getChildTagByKey(PALETTE_KEY_STATES);
            if (statesTag instanceof CompoundTag) {
                BlockType blockType = BlockType.get(name);
                Block.Builder builder = blockType == null ? new Block.Builder(name) : new Block.Builder(blockType);
                for (Tag state : ((CompoundTag) statesTag).getValue()) {
                    builder.setProperty(state);
                }
                builder.setStateVersion(version);
                return builder.build();
            }
            // Pre-1.12.1 palette entries use a single "val" tag instead of "states".
            Tag valTag = tag.getChildTagByKey(PALETTE_KEY_VAL);
            if (valTag != null) {
                int val = 0;
                Object v = valTag.getValue();
                if (v instanceof Number) val = ((Number) v).intValue();
                Block legacy = LegacyBlockCompat.fromLegacyVal(name, val);
                return legacy;
            }
            BlockType blockType = BlockType.get(name);
            if (blockType != null) {
                return new Block.Builder(blockType).setStateVersion(version).build();
            }
            return new Block.Builder(name).setStateVersion(version).build();
        }
    }
}
