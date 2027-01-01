package com.mithrilmania.blocktopograph.chunk;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.map.Dimension;
import com.mithrilmania.blocktopograph.nbt.convert.DataConverter;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModernNBTTest {

    static class FakeWorldData extends WorldData {
        final Map<String, byte[]> records = new HashMap<>();
        final Map<String, byte[]> actors = new HashMap<>();
        final Map<String, byte[]> digests = new HashMap<>();

        FakeWorldData() {
            super(null);
        }

        static String chunkKey(int x, int z, ChunkTag type, Dimension dim) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            writeIntLE(baos, x);
            writeIntLE(baos, z);
            if (dim != Dimension.OVERWORLD) writeIntLE(baos, dim.id);
            baos.write(type.dataID);
            return Base64.getEncoder().encodeToString(baos.toByteArray());
        }

        static void writeIntLE(ByteArrayOutputStream baos, int v) {
            baos.write(v & 0xff);
            baos.write((v >> 8) & 0xff);
            baos.write((v >> 16) & 0xff);
            baos.write((v >> 24) & 0xff);
        }

        @Override
        public byte[] getChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk) {
            return records.get(chunkKey(x, z, type, dimension));
        }

        @Override
        public void writeChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk, byte[] chunkData) {
            records.put(chunkKey(x, z, type, dimension), chunkData);
        }

        @Override
        public void openDB() {
        }

        @Override
        public void closeDB() {
        }

        @Override
        public byte[] getActorDigest(int x, int z, Dimension dimension) {
            return digests.get(x + "," + z + "," + dimension.name());
        }

        @Override
        public void writeActorDigest(int x, int z, Dimension dimension, byte[] digest) {
            String k = x + "," + z + "," + dimension.name();
            if (digest == null || digest.length < 8) digests.remove(k);
            else digests.put(k, digest);
        }

        @Override
        public byte[] getActorData(byte[] actorToken) {
            return actors.get(Base64.getEncoder().encodeToString(actorToken));
        }

        @Override
        public void writeActorData(byte[] actorToken, byte[] payload) {
            actors.put(Base64.getEncoder().encodeToString(actorToken), payload);
        }

        @Override
        public void removeActorData(byte[] actorToken) {
            actors.remove(Base64.getEncoder().encodeToString(actorToken));
        }
    }

    private static byte[] loadResource(String name) throws Exception {
        InputStream in = ModernNBTTest.class.getResourceAsStream(name);
        assertNotNull(in);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) baos.write(buf, 0, n);
        in.close();
        return baos.toByteArray();
    }

    @Test
    public void modernActorLoadEditAddRemove() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.records.put(FakeWorldData.chunkKey(2, 3, ChunkTag.VERSION, Dimension.OVERWORLD), new byte[]{39});
        byte[] tokenA = new byte[]{0, 0, 0, 1, 0, 0, 0, 2};
        byte[] actor = loadResource("/actor_item_1_21.bin");
        wd.actors.put(Base64.getEncoder().encodeToString(tokenA), actor);
        wd.digests.put("2,3,OVERWORLD", tokenA);

        Chunk chunk = Chunk.create(wd, 2, 3, Dimension.OVERWORLD, false, null);
        assertNotNull(chunk);
        NBTChunkData data = chunk.getEntity();
        data.load();
        assertEquals(1, data.tags.size());
        CompoundTag entity = (CompoundTag) data.tags.get(0);
        assertEquals("minecraft:item", ((StringTag) entity.getChildTagByKey("identifier")).getValue());

        // edit and save: token stays the same, payload contains the edit
        entity.getValue().add(new IntTag("TestEdit", 123));
        data.write();
        assertNotNull(wd.actors.get(Base64.getEncoder().encodeToString(tokenA)));
        assertEquals(tokenA.length, wd.digests.get("2,3,OVERWORLD").length);
        List<Tag> reparsed = DataConverter.read(wd.actors.get(Base64.getEncoder().encodeToString(tokenA)));
        CompoundTag edited = (CompoundTag) reparsed.get(0);
        assertEquals(Integer.valueOf(123), ((IntTag) edited.getChildTagByKey("TestEdit")).getValue());

        // remove all actors: actor payload and digest entry are deleted
        data.tags = new ArrayList<>();
        data.write();
        assertFalse(wd.actors.containsKey(Base64.getEncoder().encodeToString(tokenA)));
        assertNull(wd.digests.get("2,3,OVERWORLD"));

        // add an actor: token is generated and written to digp + actorprefix
        CompoundTag fresh = entity.getDeepCopy();
        for (Tag t : fresh.getValue()) {
            if ("UniqueID".equals(t.getName())) {
                ((com.mithrilmania.blocktopograph.nbt.tags.LongTag) t).setValue(123456L);
                break;
            }
        }
        data.tags = new ArrayList<>();
        data.tags.add(fresh);
        data.write();
        byte[] digest = wd.digests.get("2,3,OVERWORLD");
        assertNotNull(digest);
        assertEquals(8, digest.length);
        byte[] payload = wd.actors.get(Base64.getEncoder().encodeToString(digest));
        assertNotNull(payload);
        Chunk chunk2 = Chunk.create(wd, 2, 3, Dimension.OVERWORLD, false, null);
        NBTChunkData data2 = chunk2.getEntity();
        data2.load();
        assertEquals(1, data2.tags.size());
        assertEquals("minecraft:item", ((StringTag) ((CompoundTag) data2.tags.get(0)).getChildTagByKey("identifier")).getValue());
    }

    @Test
    public void legacyEntityRecordInModernChunkStillReadable() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.records.put(FakeWorldData.chunkKey(7, 8, ChunkTag.VERSION, Dimension.OVERWORLD), new byte[]{39});
        byte[] actor = loadResource("/actor_item_1_21.bin");
        wd.records.put(FakeWorldData.chunkKey(7, 8, ChunkTag.ENTITY, Dimension.OVERWORLD), actor);

        Chunk chunk = Chunk.create(wd, 7, 8, Dimension.OVERWORLD, false, null);
        NBTChunkData data = chunk.getEntity();
        data.load();
        assertEquals(1, data.tags.size());
        assertEquals("minecraft:item",
                ((StringTag) ((CompoundTag) data.tags.get(0)).getChildTagByKey("identifier")).getValue());
        ((CompoundTag) data.tags.get(0)).getValue().add(new IntTag("LegacyEdit", 1));
        data.write();
        assertNotNull(wd.records.get(FakeWorldData.chunkKey(7, 8, ChunkTag.ENTITY, Dimension.OVERWORLD)));
        CompoundTag saved = (CompoundTag) DataConverter.read(
                wd.records.get(FakeWorldData.chunkKey(7, 8, ChunkTag.ENTITY, Dimension.OVERWORLD))).get(0);
        assertEquals(Integer.valueOf(1), ((IntTag) saved.getChildTagByKey("LegacyEdit")).getValue());
    }

    @Test
    public void blockEntityNbtLoadEditSave() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.records.put(FakeWorldData.chunkKey(5, 6, ChunkTag.VERSION, Dimension.OVERWORLD), new byte[]{39});
        byte[] be = loadResource("/block_entity_1_21.bin");
        wd.records.put(FakeWorldData.chunkKey(5, 6, ChunkTag.BLOCK_ENTITY, Dimension.OVERWORLD), be);

        Chunk chunk = Chunk.create(wd, 5, 6, Dimension.OVERWORLD, false, null);
        NBTChunkData data = chunk.getBlockEntity();
        data.load();
        assertEquals(1, data.tags.size());
        CompoundTag chest = (CompoundTag) data.tags.get(0);
        assertEquals("Chest", ((StringTag) chest.getChildTagByKey("id")).getValue());
        chest.getValue().add(new IntTag("TestEdit", 456));
        data.write();

        byte[] written = wd.records.get(FakeWorldData.chunkKey(5, 6, ChunkTag.BLOCK_ENTITY, Dimension.OVERWORLD));
        assertNotNull(written);
        CompoundTag saved = (CompoundTag) DataConverter.read(written).get(0);
        assertEquals("Chest", ((StringTag) saved.getChildTagByKey("id")).getValue());
        assertEquals(Integer.valueOf(456), ((IntTag) saved.getChildTagByKey("TestEdit")).getValue());
        assertEquals(Integer.valueOf(8), ((IntTag) saved.getChildTagByKey("x")).getValue());
    }
}
