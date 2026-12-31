package com.mithrilmania.blocktopograph.chunk;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.mithrilmania.blocktopograph.WorldData;
import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplate;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.map.Dimension;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * Integration test using a real 1.21-era chunk (version 41, Data3D, sub-chunk v9, negative Y)
 * extracted from a vanilla world.
 */
public class BedrockChunkIntegrationTest {

    private static final int CHUNK_X = 17;
    private static final int CHUNK_Z = -6;

    static class FakeWorldData extends WorldData {
        final Map<String, byte[]> records = new HashMap<>();

        FakeWorldData(byte[] fixture) throws Exception {
            super(null);
            java.nio.ByteBuffer bb = java.nio.ByteBuffer.wrap(fixture).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            while (bb.remaining() >= 8) {
                int kl = bb.getInt();
                int vl = bb.getInt();
                byte[] k = new byte[kl];
                bb.get(k);
                byte[] v = new byte[vl];
                bb.get(v);
                records.put(Base64.getEncoder().encodeToString(k), v);
            }
        }

        static String encodeKey(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            writeIntLE(baos, x);
            writeIntLE(baos, z);
            if (dimension != Dimension.OVERWORLD) writeIntLE(baos, dimension.id);
            baos.write(type.dataID);
            if (asSubChunk) baos.write(subChunk);
            return Base64.getEncoder().encodeToString(baos.toByteArray());
        }

        private static void writeIntLE(ByteArrayOutputStream baos, int v) {
            baos.write(v & 0xff);
            baos.write((v >> 8) & 0xff);
            baos.write((v >> 16) & 0xff);
            baos.write((v >> 24) & 0xff);
        }

        @Override
        public byte[] getChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk) {
            return records.get(encodeKey(x, z, type, dimension, subChunk, asSubChunk));
        }

        @Override
        public void writeChunkData(int x, int z, ChunkTag type, Dimension dimension, byte subChunk, boolean asSubChunk, byte[] chunkData) {
            records.put(encodeKey(x, z, type, dimension, subChunk, asSubChunk), chunkData);
        }

        @Override
        public void openDB() {
        }

        @Override
        public void closeDB() {
        }
    }

    private static byte[] loadFixture() throws Exception {
        return loadFixture("/chunk_modern.bin");
    }

    private static byte[] loadFixture(String resource) throws Exception {
        InputStream in = BedrockChunkIntegrationTest.class.getResourceAsStream(resource);
        assertNotNull(in);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) baos.write(buf, 0, n);
        in.close();
        return baos.toByteArray();
    }

    @Test
    public void readEditSaveModernChunk() throws Exception {
        FakeWorldData wd = new FakeWorldData(loadFixture());
        Chunk chunk = Chunk.create(wd, CHUNK_X, CHUNK_Z, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertFalse(chunk.isError());
        assertFalse(chunk.isVoid());
        assertEquals(-64, chunk.getMinY());
        assertEquals(320, chunk.getHeightLimit());

        int nonAir = 0;
        int unknown = 0;
        String firstName = null;
        int maxY = Integer.MIN_VALUE;
        for (int y = chunk.getMinY(); y < chunk.getHeightLimit(); y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    BlockTemplate t = chunk.getBlockTemplate(x, y, z, 0);
                    if (t != BlockTemplates.getAirTemplate()) {
                        nonAir++;
                        if (firstName == null) firstName = t.getBlock().getName();
                        if (t == BlockTemplates.getUnknownBlockTemplate()) unknown++;
                        if (y > maxY) maxY = y;
                    }
                }
            }
        }
        assertTrue("terrain should contain blocks", nonAir > 100);
        assertNotNull(firstName);
        assertTrue(firstName.startsWith("minecraft:"));
        assertEquals("all blocks should be mapped", 0, unknown);

        int height = chunk.getHeightMapValue(0, 0);
        assertTrue("heightmap should be above min Y: " + height, height > chunk.getMinY());
        int biome = chunk.getBiome(0, 0);
        assertTrue("biome should be valid: " + biome, biome >= 0 && biome < 256);

        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        // sub-chunk -4 covers Y -64..-49 and exists in the fixture
        chunk.setBlock(3, -60, 5, 0, glass);
        assertEquals("minecraft:glass", chunk.getBlock(3, -60, 5, 0).getName());
        chunk.setBiome(3, 5, 191);
        // placing a block in a previously missing high sub-chunk updates the heightmap
        int oldHeight = chunk.getHeightMapValue(0, 0);
        assertTrue(oldHeight < 300);
        chunk.setBlock(0, 300, 0, 0, glass);
        assertEquals(301, chunk.getHeightMapValue(0, 0));
        chunk.save();

        Chunk reloaded = Chunk.create(wd, CHUNK_X, CHUNK_Z, Dimension.OVERWORLD, false, null);
        assertTrue(reloaded instanceof BedrockChunk);
        assertEquals("minecraft:glass", reloaded.getBlock(3, -60, 5, 0).getName());
        assertEquals("minecraft:glass", reloaded.getBlock(0, 300, 0, 0).getName());
        assertEquals(301, reloaded.getHeightMapValue(0, 0));
        assertEquals(191, reloaded.getBiome(3, 5));
        // untouched block / biome remain
        assertEquals(biome, reloaded.getBiome(0, 0));
        assertTrue(reloaded.getHeightMapValue(0, 0) > reloaded.getMinY());

        // verify the rewritten sub-chunk kept v9 format and its signed Y index
        byte[] raw = wd.getChunkData(CHUNK_X, CHUNK_Z, ChunkTag.TERRAIN, Dimension.OVERWORLD, (byte) -4, true);
        assertNotNull(raw);
        assertEquals(9, raw[0] & 0xff);
        assertEquals(0xFC, raw[2] & 0xff);

        // verify Data3D was still written under the 0x2B tag
        byte[] data3d = wd.getChunkData(CHUNK_X, CHUNK_Z, ChunkTag.DATA_3D, Dimension.OVERWORLD, (byte) 0, false);
        assertNotNull(data3d);
        assertTrue(data3d.length >= 512);
        Chunk chunk2 = Chunk.create(wd, CHUNK_X, CHUNK_Z, Dimension.OVERWORLD, false, null);
        assertEquals("minecraft:glass", chunk2.getBlock(3, -60, 5, 0).getName());
    }

    @Test
    public void zeroHeightmapFallsBackToTerrainAndRoundTrips() throws Exception {
        FakeWorldData wd = new FakeWorldData(loadFixture());
        byte[] data3d = wd.getChunkData(CHUNK_X, CHUNK_Z, ChunkTag.DATA_3D, Dimension.OVERWORLD, (byte) 0, false);
        assertNotNull(data3d);
        byte[] zeroed = java.util.Arrays.copyOf(data3d, data3d.length);
        java.util.Arrays.fill(zeroed, 0, 512, (byte) 0);
        wd.writeChunkData(CHUNK_X, CHUNK_Z, ChunkTag.DATA_3D, Dimension.OVERWORLD, (byte) 0, false, zeroed);

        Chunk chunk = Chunk.create(wd, CHUNK_X, CHUNK_Z, Dimension.OVERWORLD, false, null);
        // Stored height 0 in Data3D means minY (-64); real chunks with terrain still
        // carry an all-zero heightmap, so the map must derive it from terrain.
        int actualTop = chunk.getHighestBlockYUnderAt(5, 5, chunk.getHeightLimit() - 1);
        assertTrue(actualTop > chunk.getMinY());
        assertEquals(actualTop + 1, chunk.getHeightMapValue(5, 5));

        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        chunk.setBlock(5, 200, 5, 0, glass);
        assertEquals(201, chunk.getHeightMapValue(5, 5));
        chunk.save();

        byte[] saved = wd.getChunkData(CHUNK_X, CHUNK_Z, ChunkTag.DATA_3D, Dimension.OVERWORLD, (byte) 0, false);
        assertNotNull(saved);
        int stored = (short) ((saved[(5 << 4 | 5) * 2] & 0xff) | ((saved[(5 << 4 | 5) * 2 + 1] & 0xff) << 8));
        assertEquals(201 - chunk.getMinY(), stored);
        Chunk reloaded = Chunk.create(wd, CHUNK_X, CHUNK_Z, Dimension.OVERWORLD, false, null);
        assertEquals(201, reloaded.getHeightMapValue(5, 5));
    }

    @Test
    public void readEarly118ChunkWithZeroBitSubchunk() throws Exception {
        FakeWorldData wd = new FakeWorldData(loadFixture("/chunk_1_18_0.bin"));
        Chunk chunk = Chunk.create(wd, 0, -1608, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertFalse(chunk.isError());
        assertFalse(chunk.isVoid());
        assertEquals(Version.V1_18_PLUS, chunk.mVersion);
        assertEquals(-64, chunk.getMinY());
        assertEquals(320, chunk.getHeightLimit());

        int nonAir = 0;
        int unknown = 0;
        for (int y = chunk.getMinY(); y < chunk.getHeightLimit(); y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    BlockTemplate t = chunk.getBlockTemplate(x, y, z, 0);
                    if (t != BlockTemplates.getAirTemplate()) {
                        nonAir++;
                        if (t == BlockTemplates.getUnknownBlockTemplate()) unknown++;
                    }
                }
            }
        }
        assertTrue("terrain should contain blocks", nonAir > 100);
        assertEquals(0, unknown);

        // Sub-chunk -2 stores a single-value water palette in the zero-bit format.
        assertEquals("minecraft:water", chunk.getBlock(0, -20, 0, 0).getName());
        assertEquals("minecraft:water", chunk.getBlockTemplate(5, -30, 9, 0).getBlock().getName());
        assertTrue(chunk.getHeightMapValue(0, 0) > chunk.getMinY());
        assertTrue(chunk.getBiome(0, 0) >= 0);

        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        chunk.setBlock(2, -20, 3, 0, glass);
        assertEquals("minecraft:glass", chunk.getBlock(2, -20, 3, 0).getName());
        chunk.save();

        byte[] raw = wd.getChunkData(0, -1608, ChunkTag.TERRAIN, Dimension.OVERWORLD, (byte) -2, true);
        assertNotNull(raw);
        assertEquals(9, raw[0] & 0xff);
        assertEquals(0xFE, raw[2] & 0xff);
        assertTrue("edited sub-chunk should no longer be zero-bit", (raw[3] >> 1) != 0);

        Chunk reloaded = Chunk.create(wd, 0, -1608, Dimension.OVERWORLD, false, null);
        assertEquals("minecraft:glass", reloaded.getBlock(2, -20, 3, 0).getName());
        assertEquals("minecraft:water", reloaded.getBlock(0, -20, 0, 0).getName());
    }

    @Test
    public void read260Chunk() throws Exception {
        FakeWorldData wd = new FakeWorldData(loadFixture("/chunk_26_0.bin"));
        Chunk chunk = Chunk.create(wd, 127, 67, Dimension.OVERWORLD, false, null);
        assertTrue(chunk instanceof BedrockChunk);
        assertFalse(chunk.isError());
        assertFalse(chunk.isVoid());
        assertEquals(Version.V1_18_PLUS, chunk.mVersion);
        assertEquals(-64, chunk.getMinY());
        assertEquals(320, chunk.getHeightLimit());

        int nonAir = 0;
        int unknown = 0;
        for (int y = chunk.getMinY(); y < chunk.getHeightLimit(); y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    BlockTemplate t = chunk.getBlockTemplate(x, y, z, 0);
                    if (t != BlockTemplates.getAirTemplate()) {
                        nonAir++;
                        if (t == BlockTemplates.getUnknownBlockTemplate()) unknown++;
                    }
                }
            }
        }
        assertTrue("terrain should contain blocks", nonAir > 1000);
        assertEquals("all vanilla blocks should be mapped", 0, unknown);
        assertTrue(chunk.getHeightMapValue(3, 4) > chunk.getMinY());
        assertTrue(chunk.getBiome(3, 4) >= 0);

        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        chunk.setBlock(1, -60, 2, 0, glass);
        assertEquals("minecraft:glass", chunk.getBlock(1, -60, 2, 0).getName());
        chunk.save();
        Chunk reloaded = Chunk.create(wd, 127, 67, Dimension.OVERWORLD, false, null);
        assertEquals("minecraft:glass", reloaded.getBlock(1, -60, 2, 0).getName());
        assertEquals(Version.V1_18_PLUS, reloaded.mVersion);
    }
}
