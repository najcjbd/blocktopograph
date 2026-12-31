package com.mithrilmania.blocktopograph.chunk.terrain;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.mithrilmania.blocktopograph.block.Block;
import com.mithrilmania.blocktopograph.block.BlockTemplates;
import com.mithrilmania.blocktopograph.nbt.convert.NBTOutputStream;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;
import com.mithrilmania.blocktopograph.util.LittleEndianOutputStream;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class TerrainSubChunkTest {

    private static byte[] nbtBlock(String name, int version, String... statePairs) throws IOException {
        ArrayList<Tag> states = new ArrayList<>();
        for (int i = 0; i + 1 < statePairs.length; i += 2) {
            states.add(new StringTag(statePairs[i], statePairs[i + 1]));
        }
        CompoundTag tag = new CompoundTag("", new ArrayList<Tag>(Arrays.asList(
                new StringTag("name", name),
                new CompoundTag("states", states),
                new IntTag("version", version)
        )));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        NBTOutputStream nos = new NBTOutputStream(baos, false, true);
        nos.writeTag(tag);
        return baos.toByteArray();
    }

    private static byte[] storage(int bits, int paletteSize, byte[]... paletteTags) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        LittleEndianOutputStream le = new LittleEndianOutputStream(baos);
        le.write(bits << 1);
        if (bits > 0) {
            int perWord = 32 / bits;
            int words = (4096 + perWord - 1) / perWord;
            le.write(new byte[words * 4]);
        }
        le.writeInt(paletteSize);
        for (byte[] tag : paletteTags) le.write(tag);
        le.flush();
        return baos.toByteArray();
    }

    private static byte[] concat(byte[]... parts) {
        int len = 0;
        for (byte[] p : parts) len += p.length;
        byte[] out = new byte[len];
        int pos = 0;
        for (byte[] p : parts) {
            System.arraycopy(p, 0, out, pos, p.length);
            pos += p.length;
        }
        return out;
    }

    private static byte[] subChunk(byte... header) {
        return header;
    }

    @Test
    public void palettedV8() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 18168865);
        byte[] raw = concat(subChunk((byte) 8, (byte) 1), storage(1, 1, tag));
        TerrainSubChunk sc = TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertTrue(sc instanceof V1d2d13TerrainSubChunk);
        assertFalse(sc.isError());
        V1d2d13TerrainSubChunk modern = (V1d2d13TerrainSubChunk) sc;
        assertEquals(8, modern.getVersion());
        assertEquals("minecraft:stone", sc.getBlockTemplate(3, 4, 5, 0).getBlock().getName());
        assertEquals("minecraft:stone", sc.getBlock(0, 0, 0, 0).getName());
        byte[] out = modern.serialize(0);
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(out);
        assertEquals("minecraft:stone", reparsed.getBlock(7, 8, 9, 0).getName());
        assertEquals(18168865, reparsed.getBlock(7, 8, 9, 0).getStateVersion());
    }

    @Test
    public void palettedV9NegativeIndex() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 18168865);
        byte[] raw = concat(subChunk((byte) 9, (byte) 1, (byte) 0xFD), storage(1, 1, tag));
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertEquals(9, sc.getVersion());
        assertEquals(-3, sc.getIndex());
        assertEquals("minecraft:stone", sc.getBlock(0, 0, 0, 0).getName());
        byte[] out = sc.serialize(-3);
        assertEquals(9, out[0] & 0xff);
        assertEquals(1, out[1] & 0xff);
        assertEquals(0xFD, out[2] & 0xff);
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(out);
        assertEquals(-3, reparsed.getIndex());
        assertEquals("minecraft:stone", reparsed.getBlock(0, 0, 0, 0).getName());
    }

    @Test
    public void palettedV1() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 2012);
        byte[] raw = concat(subChunk((byte) 1), storage(1, 1, tag));
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertEquals(1, sc.getVersion());
        assertEquals("minecraft:stone", sc.getBlock(0, 0, 0, 0).getName());
        byte[] out = sc.serialize(0);
        assertEquals(1, out[0] & 0xff);
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(out);
        assertEquals("minecraft:stone", reparsed.getBlock(1, 1, 1, 0).getName());
    }

    @Test
    public void zeroBitsStorage() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 18168865);
        byte[] raw = concat(subChunk((byte) 8, (byte) 1), storage(0, 1, tag));
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertFalse(sc.isError());
        assertEquals("minecraft:stone", sc.getBlock(15, 15, 15, 0).getName());
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(sc.serialize(0));
        assertEquals("minecraft:stone", reparsed.getBlock(0, 0, 0, 0).getName());
    }

    @Test
    public void statefulBlockAndVersion() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 18168865, "stone_type", "granite");
        byte[] raw = concat(subChunk((byte) 8, (byte) 1), storage(1, 1, tag));
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        Block b = sc.getBlock(0, 0, 0, 0);
        assertEquals("minecraft:stone", b.getName());
        assertEquals("granite", b.getProperty("stone_type"));
        assertEquals(18168865, b.getStateVersion());
        assertEquals("minecraft:stone", sc.getBlockTemplate(0, 0, 0, 0).getBlock().getName());
    }

    @Test
    public void extendPaletteOnSetBlock() throws Exception {
        byte[] tag = nbtBlock("minecraft:stone", 18168865);
        byte[] raw = concat(subChunk((byte) 8, (byte) 1), storage(1, 1, tag));
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        Block dirt = BlockTemplates.getOfType("minecraft:dirt")[0].getBlock();
        sc.setBlock(1, 2, 3, 0, glass);
        // palette now has 2 entries (bits=1 capacity); adding a third forces extension to bits=2
        sc.setBlock(4, 5, 6, 0, dirt);
        assertEquals("minecraft:glass", sc.getBlock(1, 2, 3, 0).getName());
        assertEquals("minecraft:dirt", sc.getBlock(4, 5, 6, 0).getName());
        assertEquals("minecraft:stone", sc.getBlock(0, 0, 0, 0).getName());
        byte[] out = sc.serialize(0);
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(out);
        assertNotNull(reparsed);
        assertFalse(reparsed.isError());
        assertEquals("minecraft:glass", reparsed.getBlock(1, 2, 3, 0).getName());
        assertEquals("minecraft:dirt", reparsed.getBlock(4, 5, 6, 0).getName());
        assertEquals("minecraft:stone", reparsed.getBlock(0, 0, 0, 0).getName());
    }

    @Test
    public void legacyNumericSubChunk() {
        byte[] raw = new byte[1 + 4096 + 2048 + 2048 + 2048];
        raw[0] = 0;
        // block light all 0xFF -> 15
        System.arraycopy(new byte[2048], 0, raw, 1 + 4096 + 2048, 0);
        java.util.Arrays.fill(raw, 1 + 4096 + 2048 + 2048, raw.length, (byte) 0xFF);
        TerrainSubChunk sc = TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertTrue(sc instanceof PreV1d2d13TerrainSubChunk);
        assertFalse(sc.isError());
        assertEquals(0, sc.getSkyLightValue(0, 0, 0));
        assertEquals(15, sc.getBlockLightValue(0, 0, 0));
        assertNotNull(sc.getBlockTemplate(0, 0, 0, 0));
        assertNotNull(sc.getBlock(0, 0, 0, 0));
    }

    @Test
    public void legacyNumericSubChunkSkyOnly() {
        byte[] raw = new byte[1 + 4096 + 2048 + 2048];
        raw[0] = 3;
        java.util.Arrays.fill(raw, 1 + 4096 + 2048, raw.length, (byte) 0xFF);
        TerrainSubChunk sc = TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertFalse(sc.isError());
        assertEquals(15, sc.getSkyLightValue(4, 5, 6));
        assertEquals(0, sc.getBlockLightValue(4, 5, 6));
    }

    @Test
    public void zeroBitSingleValueDirectNbt() throws Exception {
        // Real Bedrock format for a single-value storage: header byte 0, then one
        // palette NBT compound directly (no palette count, no index words).
        byte[] tag = nbtBlock("minecraft:water", 18168865);
        byte[] raw = concat(subChunk((byte) 9, (byte) 1, (byte) 0xFE), new byte[]{0}, tag);
        V1d2d13TerrainSubChunk sc = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(raw);
        assertNotNull(sc);
        assertFalse(sc.isError());
        assertEquals(9, sc.getVersion());
        assertEquals(-2, sc.getIndex());
        assertEquals("minecraft:water", sc.getBlock(0, 0, 0, 0).getName());
        assertEquals("minecraft:water", sc.getBlock(15, 15, 15, 0).getName());
        byte[] out = sc.serialize(-2);
        assertEquals(0, out[3] & 0xff); // zero-bit header
        assertEquals(0x0A, out[4] & 0xff); // palette NBT follows directly
        V1d2d13TerrainSubChunk reparsed = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(out);
        assertFalse(reparsed.isError());
        assertEquals("minecraft:water", reparsed.getBlock(1, 2, 3, 0).getName());

        // Editing the single-value sub-chunk extends it to a normal 1-bit palette.
        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        sc.setBlock(2, 3, 4, 0, glass);
        assertEquals("minecraft:glass", sc.getBlock(2, 3, 4, 0).getName());
        assertEquals("minecraft:water", sc.getBlock(0, 0, 0, 0).getName());
        V1d2d13TerrainSubChunk edited = (V1d2d13TerrainSubChunk) TerrainSubChunk.create(sc.serialize(-2));
        assertFalse(edited.isError());
        assertEquals("minecraft:glass", edited.getBlock(2, 3, 4, 0).getName());
        assertEquals("minecraft:water", edited.getBlock(0, 0, 0, 0).getName());
    }
}
