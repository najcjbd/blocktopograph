package com.mithrilmania.blocktopograph.chunk;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.map.Dimension;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class LegacyChunksIntegrationTest {

    static class FakeWorldData extends WorldData {
        final Map<String, byte[]> records = new HashMap<>();

        FakeWorldData() {
            super(null);
        }

        static String key(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            writeIntLE(baos, x);
            writeIntLE(baos, z);
            if (dimension != Dimension.OVERWORLD) writeIntLE(baos, dimension.id);
            baos.write(type.dataID);
            if (asSubChunk) baos.write(subChunk);
            return Base64.getEncoder().encodeToString(baos.toByteArray());
        }

        void put(int x, int z, ChunkTag type, Dimension dim, byte sub, boolean asSub, byte[] value) {
            records.put(key(x, z, type, dim, sub, asSub), value);
        }

        byte[] get(int x, int z, ChunkTag type, Dimension dim, byte sub, boolean asSub) {
            return records.get(key(x, z, type, dim, sub, asSub));
        }

        private static void writeIntLE(ByteArrayOutputStream baos, int v) {
            baos.write(v & 0xff);
            baos.write((v >> 8) & 0xff);
            baos.write((v >> 16) & 0xff);
            baos.write((v >> 24) & 0xff);
        }

        @Override
        public byte[] getChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk) {
            return get(x, z, type, dimension, subChunk, asSubChunk);
        }

        @Override
        public void writeChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk, byte[] chunkData) {
            put(x, z, type, dimension, subChunk, asSubChunk, chunkData);
        }

        @Override
        public void openDB() {
        }

        @Override
        public void closeDB() {
        }
    }

    private static byte[] legacyTerrainRecord() {
        byte[] raw = new byte[0x14500];
        // block id 1 (stone) at (0,0,0): offset = (((x<<4)|z)<<7)|y = 0
        raw[0] = 1;
        // biome id 5 for column (0,0)
        raw[0x14100] = 5;
        raw[0x14101] = 10;
        raw[0x14102] = 20;
        raw[0x14103] = 30;
        return raw;
    }

    @Test
    public void v09ChunkWithoutVersionRecord() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.put(0, 0, ChunkTag.V0_9_LEGACY_TERRAIN, Dimension.OVERWORLD, (byte) 0, false, legacyTerrainRecord());
        Chunk chunk = Chunk.create(wd, 0, 0, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof PocketChunk);
        assertFalse(chunk.isError());
        assertFalse(chunk.isVoid());
        assertEquals(0, chunk.getMinY());
        assertEquals(128, chunk.getHeightLimit());
        assertEquals(1, chunk.getHeightMapValue(0, 0));
        assertEquals(5, chunk.getBiome(0, 0));
        chunk.setBiome(1, 1, 4);
        com.mithrilmania.blocktopograph.block.Block glass =
                com.mithrilmania.blocktopograph.block.BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        chunk.setBlock(2, 4, 3, 0, glass);
        assertEquals(5, chunk.getHeightMapValue(2, 3));
        chunk.save();
        byte[] written = wd.get(0, 0, ChunkTag.V0_9_LEGACY_TERRAIN, Dimension.OVERWORLD, (byte) 0, false);
        assertNotNull(written);
        assertEquals(4, written[0x14100 + ((1 << 4) | 1) * 4] & 0xff);
        assertEquals(5, written[0x14000 + ((3 << 4) | 2)] & 0xff);
        Chunk reloaded = Chunk.create(wd, 0, 0, Dimension.OVERWORLD, false, null);
        assertTrue(reloaded instanceof PocketChunk);
        assertFalse(reloaded.isVoid());
        assertEquals("legacy id", 20, written[(((2 << 4) | 3) << 7) | 4] & 0xff);
        assertEquals("block direct", "minecraft:glass",
                com.mithrilmania.blocktopograph.block.LegacyBlockCompat
                        .toBlock(com.mithrilmania.blocktopograph.block.KnownBlockRepr.B_20_0_GLASS).getName());
        assertEquals(4, reloaded.getBiome(1, 1));
        assertEquals("written len", 0x14500, written.length);
        assertEquals("reloaded height scan", 5, reloaded.getHeightMapValue(2, 3));
        assertEquals("bestblock", com.mithrilmania.blocktopograph.block.KnownBlockRepr.B_20_0_GLASS,
                com.mithrilmania.blocktopograph.block.KnownBlockRepr.getBestBlock(20, 0));
        assertEquals("template id", "minecraft:glass",
                com.mithrilmania.blocktopograph.block.LegacyBlockCompat
                        .toTemplate(com.mithrilmania.blocktopograph.block.KnownBlockRepr.B_20_0_GLASS).getBlock().getName());
        assertEquals("minecraft:glass", reloaded.getBlockTemplate(2, 4, 3, 0).getBlock().getName());
        assertEquals(5, reloaded.getHeightMapValue(2, 3));
    }

    @Test
    public void v10ChunkWithLegacyNumericSubChunk() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.put(0, 0, ChunkTag.VERSION_PRE16, Dimension.OVERWORLD, (byte) 0, false, new byte[]{3});
        byte[] data2d = new byte[768];
        int[] heights = new int[256];
        // column (0,0) height = 50
        data2d[0] = 50;
        data2d[1] = 0;
        data2d[512] = 7; // biome
        wd.put(0, 0, ChunkTag.DATA_2D, Dimension.OVERWORLD, (byte) 0, false, data2d);
        byte[] terrain = new byte[1 + 4096 + 2048 + 2048 + 2048];
        terrain[0] = 0;
        // block id 1 at (0, 49, 0)
        int offset = (((0 << 4) | 0) << 4) | 9;
        terrain[1 + offset] = 1;
        wd.put(0, 0, ChunkTag.TERRAIN, Dimension.OVERWORLD, (byte) 0, true, terrain);

        Chunk chunk = Chunk.create(wd, 0, 0, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertFalse(chunk.isError());
        assertEquals(0, chunk.getMinY());
        assertEquals(256, chunk.getHeightLimit());
        assertEquals(50, chunk.getHeightMapValue(0, 0));
        assertEquals(7, chunk.getBiome(0, 0));
        assertNotNull(chunk.getBlockTemplate(0, 9, 0, 0));
        chunk.setBiome(2, 3, 8);
        chunk.save();
        byte[] written2d = wd.get(0, 0, ChunkTag.DATA_2D, Dimension.OVERWORLD, (byte) 0, false);
        assertNotNull(written2d);
        assertEquals(8, written2d[512 + ((3 << 4) | 2)] & 0xff);
    }

    @Test
    public void v116ChunkWithData2DAndPalettedSubChunk() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        wd.put(0, 0, ChunkTag.VERSION, Dimension.OVERWORLD, (byte) 0, false, new byte[]{22});
        byte[] data2d = new byte[768];
        data2d[0] = 64;
        data2d[512] = 1;
        wd.put(0, 0, ChunkTag.DATA_2D, Dimension.OVERWORLD, (byte) 0, false, data2d);

        // v8 subchunk with a palette entry "minecraft:stone"
        ByteArrayOutputStream pal = new ByteArrayOutputStream();
        com.mithrilmania.blocktopograph.nbt.convert.NBTOutputStream nos =
                new com.mithrilmania.blocktopograph.nbt.convert.NBTOutputStream(pal, false, true);
        nos.writeTag(new com.mithrilmania.blocktopograph.nbt.tags.CompoundTag("",
                new java.util.ArrayList<>(java.util.Arrays.asList(
                        new com.mithrilmania.blocktopograph.nbt.tags.StringTag("name", "minecraft:stone"),
                        new com.mithrilmania.blocktopograph.nbt.tags.CompoundTag("states", new java.util.ArrayList<>()),
                        new com.mithrilmania.blocktopograph.nbt.tags.IntTag("version", 2012)))));
        ByteArrayOutputStream raw = new ByteArrayOutputStream();
        com.mithrilmania.blocktopograph.util.LittleEndianOutputStream le =
                new com.mithrilmania.blocktopograph.util.LittleEndianOutputStream(raw);
        le.write(8);
        le.write(1);
        le.write(1 << 1); // bits=1
        le.write(new byte[128 * 4 - 4]); // 128 words, last word written below
        le.writeInt(0); // last word zero
        le.writeInt(1); // palette size
        le.write(pal.toByteArray());
        le.flush();
        wd.put(0, 0, ChunkTag.TERRAIN, Dimension.OVERWORLD, (byte) 0, true, raw.toByteArray());

        Chunk chunk = Chunk.create(wd, 0, 0, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertEquals(64, chunk.getHeightMapValue(0, 0));
        assertEquals(1, chunk.getBiome(0, 0));
        assertEquals("minecraft:stone", chunk.getBlockTemplate(3, 10, 5, 0).getBlock().getName());
        assertArrayEquals(new byte[]{22}, wd.get(0, 0, ChunkTag.VERSION, Dimension.OVERWORLD, (byte) 0, false));
    }

    @Test
    public void modernVersionRecordWinsOverLegacyVersionRecord() throws Exception {
        FakeWorldData wd = new FakeWorldData();
        // Real 1.21.50 worlds can contain both records: 0x76 = 7 and 0x2C = 41.
        wd.put(0, 0, ChunkTag.VERSION_PRE16, Dimension.OVERWORLD, (byte) 0, false, new byte[]{7});
        wd.put(0, 0, ChunkTag.VERSION, Dimension.OVERWORLD, (byte) 0, false, new byte[]{41});
        Chunk chunk = Chunk.create(wd, 0, 0, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertEquals(Version.V1_18_PLUS, chunk.mVersion);
        assertEquals(-64, chunk.getMinY());
        assertEquals(320, chunk.getHeightLimit());
    }
}
