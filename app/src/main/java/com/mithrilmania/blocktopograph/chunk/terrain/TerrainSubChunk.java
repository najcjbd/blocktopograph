package com.mithrilmania.blocktopograph.chunk.terrain;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.map.Dimension;

import java.io.IOException;

public abstract class TerrainSubChunk {

    boolean mHasSkyLight;
    boolean mHasBlockLight;
    boolean mIsError;

    protected TerrainSubChunk() {
    }

    @Nullable
    public static TerrainSubChunk create(@NonNull byte[] rawData) {
        if (rawData.length == 0) return null;
        int version = rawData[0] & 0xff;
        switch (version) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return new PreV1d2d13TerrainSubChunk(rawData);
            case 1:
            case 8:
            case 9:
                return new V1d2d13TerrainSubChunk(rawData);
            default:
                // Unknown future sub-chunk version. Current Bedrock only uses up to 9, and newer
                // versions keep the paletted layout, so try the latest known layout.
                if (version > 9) return new V1d2d13TerrainSubChunk(rawData);
                return null;
        }
    }

    @Nullable
    public static TerrainSubChunk createEmpty(int preferredVersion, int subChunkIndex) {
        switch (preferredVersion) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return new PreV1d2d13TerrainSubChunk();
            case 1:
                return new V1d2d13TerrainSubChunk(1, subChunkIndex == 0 ? -1 : subChunkIndex);
            case 8:
                return new V1d2d13TerrainSubChunk(8, subChunkIndex);
            case 9:
            default:
                return new V1d2d13TerrainSubChunk(9, subChunkIndex);
        }
    }

    @NonNull
    abstract public BlockTemplate getBlockTemplate(int x, int y, int z, int layer);

    @NonNull
    abstract public Block getBlock(int x, int y, int z, int layer);

    abstract public void setBlock(int x, int y, int z, int layer, @NonNull Block block);

    abstract public int getBlockLightValue(int x, int y, int z);

    abstract public int getSkyLightValue(int x, int y, int z);

    protected static int getOffset(int x, int y, int z) {
        return (((x << 4) | z) << 4) | y;
    }

    public final boolean hasBlockLight() {
        return mHasBlockLight;
    }

    public final boolean hasSkyLight() {
        return mHasSkyLight;
    }

    public final boolean isError() {
        return mIsError;
    }

    abstract public void save(WorldData worldData, int chunkX, int chunkZ, Dimension dimension, int subChunk) throws WorldData.WorldDBException, IOException;

}
