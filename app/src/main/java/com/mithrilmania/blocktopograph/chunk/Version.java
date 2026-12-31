package com.mithrilmania.blocktopograph.chunk;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.map.Dimension;

public enum Version {

    ERROR("ERROR", "failed to retrieve version number", -2, 16, 16),
    NULL("NULL", "no data", -1, 16, 16),
    OLD_LIMITED("v0.2.0", "classic mcpe, 16x16x16x16x18 world, level.dat; introduced in v0.2.0", 1, 128, 1),
    v0_9("v0.9.0", "infinite xz, zlib leveldb; introduced in v0.9.0", 2, 128, 1),
    V1_0("v1.0.0", "Stacked sub-chunks, 256 world-height, 16 high sub-chunks; introduced in alpha v1.0.0 (v0.17)", 3, 16, 16),
    V1_1("v1.1.0", "KnownBlockRepr-light is not stored anymore", 4, 16, 16),
    V1_2_PLUS("v1.2.0.13", "Global numeric id replaced with string id and per-chunk numeric id", 7, 16, 16),
    V1_16_PLUS("v1.16(17)", "val is replaced by block states, chunk version record moved to 0x2C", 0x16, 16, 16),
    V1_18_PLUS("v1.18+", "world height -64..320, Data3D heightmap/biomes, sub-chunk v9, negative sub-chunk indices", 0x27, 16, 24);

    /**
     * Chunk format 42, current since Bedrock 1.21.120.
     */
    public static final int LATEST_KNOWN_VERSION = 42;

    public final String displayName, description;
    public final int id, subChunkHeight, subChunks;


    Version(String displayName, String description, int id, int subChunkHeight, int subChunks) {
        this.displayName = displayName;
        this.description = description;
        this.id = id;
        this.subChunkHeight = subChunkHeight;
        this.subChunks = subChunks;
    }

    @NonNull
    public static Version getVersion(@Nullable byte[] data) {
        if (data == null || data.length <= 0) {
            return NULL;
        } else {
            int versionNumber = data[0] & 0xff;
            switch (versionNumber) {
                case 0:
                    return ERROR;
                case 1:
                    return OLD_LIMITED;
                case 2:
                    return v0_9;
                case 3:
                    return V1_0;
                case 4:
                case 5:
                case 6:
                    return V1_1;
                default:
                    break;
            }
            if (versionNumber >= 7 && versionNumber <= 21) { // 1.2.13 ~ 1.16.0
                return V1_2_PLUS;
            }
            if (versionNumber >= 22 && versionNumber <= 38) { // 1.16.100 ~ 1.17.x
                return V1_16_PLUS;
            }
            // 1.18.0 and newer (39..42+). Future versions fall back to the latest family.
            if (versionNumber >= 39) {
                return V1_18_PLUS;
            }
            return ERROR;
        }
    }

    public boolean isPaletted() {
        switch (this) {
            case V1_2_PLUS:
            case V1_16_PLUS:
            case V1_18_PLUS:
                return true;
            default:
                return false;
        }
    }

    public boolean usesData3D() {
        return this == V1_18_PLUS;
    }

    public boolean isLegacyNumericTerrain() {
        return this == V1_0 || this == V1_1;
    }

    public boolean isClassicFileWorld() {
        return this == OLD_LIMITED;
    }

    /**
     * Minimum block Y (inclusive) for a chunk of this version/dimension.
     */
    public int getMinY(@NonNull Dimension dimension) {
        if (this == V1_18_PLUS && dimension == Dimension.OVERWORLD) {
            return -64;
        }
        return 0;
    }

    /**
     * Maximum block Y (exclusive) for a chunk of this version/dimension.
     */
    public int getMaxY(@NonNull Dimension dimension) {
        switch (this) {
            case v0_9:
            case OLD_LIMITED:
                return 128;
            case V1_18_PLUS:
                if (dimension == Dimension.OVERWORLD) return 320;
                return 256;
            default:
                return 256;
        }
    }

    public int getMinSubChunk(@NonNull Dimension dimension) {
        return Math.floorDiv(getMinY(dimension), 16);
    }

    public int getMaxSubChunk(@NonNull Dimension dimension) {
        return Math.floorDiv(getMaxY(dimension) - 1, 16) + 1;
    }

    @Nullable
    public NBTChunkData createEntityChunkData(Chunk chunk) throws VersionException {
        switch (this) {
            case ERROR:
            case NULL:
                return null;
            case OLD_LIMITED:
                throw new VersionException("Handling terrain chunk data is NOT supported for this version!", this);
            default:
                // Legacy entity record. Modern worlds use digp/actorprefix records, handled by
                // a separate reader when the legacy record is absent.
                return new NBTChunkData(chunk, ChunkTag.ENTITY);
        }
    }

    @Nullable
    public NBTChunkData createBlockEntityChunkData(Chunk chunk) throws VersionException {
        switch (this) {
            case ERROR:
            case NULL:
                return null;
            case OLD_LIMITED:
                throw new VersionException("Handling terrain chunk data is NOT supported for this version!", this);
            default:
                return new NBTChunkData(chunk, ChunkTag.BLOCK_ENTITY);
        }
    }

    @NonNull

    @Override
    public String toString() {
        return "[MCPE version \"" + displayName + "\" (version-code: " + id + ")]";
    }

    public static class VersionException extends Exception {

        VersionException(String msg, @NonNull Version version) {
            super(msg + " " + version.toString());
        }
    }
}
