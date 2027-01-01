package com.mithrilmania.blocktopograph.chunk;

import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.nbt.convert.DataConverter;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.LongTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;


public class NBTChunkData extends ChunkData {

    public List<Tag> tags = new ArrayList<>();

    public final ChunkTag dataType;

    private boolean mModernActors;
    private final List<ActorEntry> mOriginalActors = new ArrayList<>();

    private static final class ActorEntry {
        final byte[] token;
        @Nullable
        final Long uniqueId;

        ActorEntry(byte[] token, @Nullable Long uniqueId) {
            this.token = token;
            this.uniqueId = uniqueId;
        }
    }

    public NBTChunkData(Chunk chunk, ChunkTag dataType) {
        super(chunk);
        this.dataType = dataType;
    }

    public void load() throws WorldData.WorldDBLoadException, WorldData.WorldDBException, IOException {
        Chunk chunk = this.chunk.get();
        if (chunk == null) return;
        if (dataType == ChunkTag.ENTITY) {
            if (loadModernActors(chunk)) return;
            loadFromByteArray(chunk.getWorldData().getChunkData(chunk.mChunkX, chunk.mChunkZ, dataType, chunk.mDimension, (byte) 0, false));
            if ((tags == null || tags.isEmpty()) && chunk.mVersion == Version.V1_18_PLUS) {
                // New/empty 1.18+ chunks store actors in digp/actorprefix, not the legacy 0x32 record.
                tags = new ArrayList<>();
                mOriginalActors.clear();
                mModernActors = true;
            }
            return;
        }
        loadFromByteArray(chunk.getWorldData().getChunkData(chunk.mChunkX, chunk.mChunkZ, dataType, chunk.mDimension, (byte) 0, false));
    }

    private boolean loadModernActors(Chunk chunk) throws WorldData.WorldDBLoadException, WorldData.WorldDBException, IOException {
        WorldData worldData = chunk.getWorldData();
        if (worldData == null) return false;
        byte[] digest = worldData.getActorDigest(chunk.mChunkX, chunk.mChunkZ, chunk.mDimension);
        if (digest != null && digest.length >= 8) {
            List<Tag> loaded = new ArrayList<>();
            List<ActorEntry> entries = new ArrayList<>();
            for (int i = 0; i + 8 <= digest.length; i += 8) {
                byte[] token = Arrays.copyOfRange(digest, i, i + 8);
                byte[] payload = worldData.getActorData(token);
                if (payload == null || payload.length == 0) continue;
                List<Tag> parsed = DataConverter.read(payload);
                if (parsed == null) continue;
                for (Tag tag : parsed) {
                    if (!(tag instanceof CompoundTag)) continue;
                    loaded.add(tag);
                    entries.add(new ActorEntry(token, getUniqueId(tag)));
                }
            }
            if (!loaded.isEmpty()) {
                tags = loaded;
                mOriginalActors.clear();
                mOriginalActors.addAll(entries);
                mModernActors = true;
                return true;
            }
        }
        return false;
    }

    private static Long getUniqueId(Tag tag) {
        if (!(tag instanceof CompoundTag)) return null;
        Tag uid = ((CompoundTag) tag).getChildTagByKey("UniqueID");
        if (uid instanceof LongTag) return ((LongTag) uid).getValue();
        if (uid instanceof IntTag) {
            Integer v = ((IntTag) uid).getValue();
            return v == null ? null : v.longValue();
        }
        return null;
    }

    public void loadFromByteArray(byte[] data) throws IOException {
        if (data != null && data.length > 0) this.tags = DataConverter.read(data);
    }

    public void write() throws WorldData.WorldDBException, IOException {
        if (this.tags == null) this.tags = new ArrayList<>();
        Chunk chunk = this.chunk.get();
        if (chunk == null) return;
        if (dataType == ChunkTag.ENTITY && mModernActors) {
            writeModernActors(chunk);
            return;
        }
        byte[] data = DataConverter.write(this.tags);
        chunk.getWorldData().writeChunkData(chunk.mChunkX, chunk.mChunkZ, this.dataType, chunk.mDimension, (byte) 0, false, data);
    }

    private static byte[] newActorToken() {
        UUID uuid = UUID.randomUUID();
        ByteBuffer bb = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        bb.putLong(uuid.getMostSignificantBits() ^ uuid.getLeastSignificantBits());
        return bb.array();
    }

    private void writeModernActors(Chunk chunk) throws WorldData.WorldDBException, IOException {
        WorldData worldData = chunk.getWorldData();
        if (worldData == null) throw new IOException("WorldData unavailable");
        List<ActorEntry> remaining = new ArrayList<>(mOriginalActors);
        List<ActorEntry> written = new ArrayList<>();
        ByteArrayOutputStream digest = new ByteArrayOutputStream();

        for (Tag tag : this.tags) {
            if (!(tag instanceof CompoundTag)) continue;
            Long uniqueId = getUniqueId(tag);
            ActorEntry matched = null;
            if (uniqueId != null) {
                for (ActorEntry entry : remaining) {
                    if (uniqueId.equals(entry.uniqueId)) {
                        matched = entry;
                        break;
                    }
                }
            }
            byte[] token;
            if (matched != null) {
                token = matched.token;
                remaining.remove(matched);
            } else {
                token = newActorToken();
                boolean collision;
                do {
                    collision = false;
                    for (ActorEntry entry : remaining) {
                        if (Arrays.equals(entry.token, token)) { collision = true; break; }
                    }
                    if (!collision) {
                        for (ActorEntry entry : written) {
                            if (Arrays.equals(entry.token, token)) { collision = true; break; }
                        }
                    }
                    if (collision) token = newActorToken();
                } while (collision);
            }
            byte[] payload = DataConverter.write(Collections.singletonList(tag));
            worldData.writeActorData(token, payload);
            digest.write(token);
            written.add(new ActorEntry(token, uniqueId));
        }

        for (ActorEntry removed : remaining) {
            worldData.removeActorData(removed.token);
        }
        worldData.writeActorDigest(chunk.mChunkX, chunk.mChunkZ, chunk.mDimension,
                digest.size() >= 8 ? digest.toByteArray() : null);
        mOriginalActors.clear();
        mOriginalActors.addAll(written);
    }

    @Override
    public void createEmpty() {
        if (this.tags == null) this.tags = new ArrayList<>();
        this.tags.add(new IntTag("Placeholder", 42));
    }

}
