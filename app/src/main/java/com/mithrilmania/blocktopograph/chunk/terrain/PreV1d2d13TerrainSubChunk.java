package com.mithrilmania.blocktopograph.chunk.terrain;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.block.KnownBlockRepr;
import com.mithrilmania.blocktopograph.block.LegacyBlockCompat;
import com.mithrilmania.blocktopograph.chunk.ChunkTag;
import com.mithrilmania.blocktopograph.map.Dimension;

import java.io.IOException;
import java.util.Arrays;

/**
 * Pre-1.2.13 numeric sub-chunk: version byte, 4096 block ids, 2048 metadata nibbles,
 * then optional skylight (2048) and blocklight (2048) nibble arrays.
 */
public final class PreV1d2d13TerrainSubChunk extends TerrainSubChunk {

    private static final int POS_VERSION = 0;
    private static final int POS_BLOCK_IDS = 1;
    private static final int POS_META_DATA = POS_BLOCK_IDS + 4096;
    private static final int POS_SKY_LIGHT = POS_META_DATA + 2048;
    private static final int POS_BLOCK_LIGHT = POS_SKY_LIGHT + 2048;
    private static final int MIN_LENGTH = POS_SKY_LIGHT;
    private static final int FULL_LENGTH = POS_BLOCK_LIGHT + 2048;

    private final byte[] mData;

    PreV1d2d13TerrainSubChunk() {
        mData = new byte[FULL_LENGTH];
        mData[POS_VERSION] = 0;
        mHasSkyLight = true;
        mHasBlockLight = true;
        for (int i = POS_SKY_LIGHT; i < POS_BLOCK_LIGHT; i++) mData[i] = (byte) 0xff;
    }

    PreV1d2d13TerrainSubChunk(@NonNull byte[] raw) {
        if (raw.length <= 1) {
            mData = new byte[FULL_LENGTH];
            mData[POS_VERSION] = raw.length == 1 ? raw[0] : 0;
            mHasSkyLight = true;
            mHasBlockLight = true;
            for (int i = POS_SKY_LIGHT; i < POS_BLOCK_LIGHT; i++) mData[i] = (byte) 0xff;
            return;
        }
        if (raw.length < MIN_LENGTH) {
            mIsError = true;
            mData = new byte[0];
            return;
        }
        mData = raw.length == FULL_LENGTH ? raw : Arrays.copyOf(raw, Math.max(raw.length, FULL_LENGTH));
        mHasSkyLight = raw.length >= POS_BLOCK_LIGHT;
        mHasBlockLight = raw.length >= FULL_LENGTH;
    }

    @NonNull
    @Override
    public BlockTemplate getBlockTemplate(int x, int y, int z, int layer) {
        if (mIsError) return BlockTemplates.getAirTemplate();
        return LegacyBlockCompat.toTemplate(getRepr(x, y, z));
    }

    @NonNull
    @Override
    public Block getBlock(int x, int y, int z, int layer) {
        if (mIsError) return BlockTemplates.getAirTemplate().getBlock();
        return LegacyBlockCompat.toBlock(getRepr(x, y, z));
    }

    @NonNull
    private KnownBlockRepr getRepr(int x, int y, int z) {
        int offset = getOffset(x, y, z);
        int id = mData[POS_BLOCK_IDS + offset] & 0xff;
        int metaByte = mData[POS_META_DATA + (offset >>> 1)];
        int meta = ((offset & 1) == 1 ? (metaByte >>> 4) : metaByte) & 0xf;
        return KnownBlockRepr.getBestBlock(id, meta);
    }

    @Override
    public void setBlock(int x, int y, int z, int layer, @NonNull Block block) {
        if (mIsError) return;
        KnownBlockRepr repr = LegacyBlockCompat.toLegacy(block);
        int offset = getOffset(x, y, z);
        mData[POS_BLOCK_IDS + offset] = (byte) repr.id;
        int metaOffset = POS_META_DATA + (offset >>> 1);
        int raw = mData[metaOffset] & 0xff;
        if ((offset & 1) == 1) raw = (raw & 0x0f) | ((repr.subId & 0x0f) << 4);
        else raw = (raw & 0xf0) | (repr.subId & 0x0f);
        mData[metaOffset] = (byte) raw;
    }

    @Override
    public int getBlockLightValue(int x, int y, int z) {
        if (mIsError || !mHasBlockLight) return 0;
        int offset = getOffset(x, y, z);
        int b = mData[POS_BLOCK_LIGHT + (offset >>> 1)] & 0xff;
        return (offset & 1) == 1 ? (b >>> 4) : (b & 0xf);
    }

    @Override
    public int getSkyLightValue(int x, int y, int z) {
        if (mIsError || !mHasSkyLight) return 0;
        int offset = getOffset(x, y, z);
        int b = mData[POS_SKY_LIGHT + (offset >>> 1)] & 0xff;
        return (offset & 1) == 1 ? (b >>> 4) : (b & 0xf);
    }

    @Override
    public void save(WorldData worldData, int chunkX, int chunkZ, Dimension dimension, int subChunk) throws WorldData.WorldDBException, IOException {
        if (mIsError) return;
        worldData.writeChunkData(chunkX, chunkZ, ChunkTag.TERRAIN, dimension, (byte) subChunk, true, mData);
    }
}
