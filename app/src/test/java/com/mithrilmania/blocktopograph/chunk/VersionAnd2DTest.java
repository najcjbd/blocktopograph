package com.mithrilmania.blocktopograph.chunk;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import com.mithrilmania.blocktopograph.map.Dimension;

import org.junit.Test;

public class VersionAnd2DTest {

    @Test
    public void versionMapping() {
        assertEquals(Version.NULL, Version.getVersion(null));
        assertEquals(Version.NULL, Version.getVersion(new byte[0]));
        assertEquals(Version.ERROR, Version.getVersion(new byte[]{0}));
        assertEquals(Version.v0_9, Version.getVersion(new byte[]{2}));
        assertEquals(Version.V1_0, Version.getVersion(new byte[]{3}));
        assertEquals(Version.V1_1, Version.getVersion(new byte[]{4}));
        assertEquals(Version.V1_1, Version.getVersion(new byte[]{6}));
        for (int v = 7; v <= 21; v++) {
            assertEquals(Version.V1_2_PLUS, Version.getVersion(new byte[]{(byte) v}));
        }
        for (int v = 22; v <= 38; v++) {
            assertEquals(Version.V1_16_PLUS, Version.getVersion(new byte[]{(byte) v}));
        }
        assertEquals(Version.V1_18_PLUS, Version.getVersion(new byte[]{39}));
        assertEquals(Version.V1_18_PLUS, Version.getVersion(new byte[]{42}));
        assertEquals(Version.V1_18_PLUS, Version.getVersion(new byte[]{99}));
    }

    @Test
    public void heightRanges() {
        assertEquals(0, Version.v0_9.getMinY(Dimension.OVERWORLD));
        assertEquals(128, Version.v0_9.getMaxY(Dimension.OVERWORLD));
        assertEquals(0, Version.V1_2_PLUS.getMinY(Dimension.OVERWORLD));
        assertEquals(256, Version.V1_2_PLUS.getMaxY(Dimension.OVERWORLD));
        assertEquals(-64, Version.V1_18_PLUS.getMinY(Dimension.OVERWORLD));
        assertEquals(320, Version.V1_18_PLUS.getMaxY(Dimension.OVERWORLD));
        assertEquals(-4, Version.V1_18_PLUS.getMinSubChunk(Dimension.OVERWORLD));
        assertEquals(20, Version.V1_18_PLUS.getMaxSubChunk(Dimension.OVERWORLD));
        assertEquals(0, Version.V1_18_PLUS.getMinY(Dimension.NETHER));
        assertEquals(256, Version.V1_18_PLUS.getMaxY(Dimension.NETHER));
        assertEquals(0, Version.V1_18_PLUS.getMinSubChunk(Dimension.NETHER));
        assertEquals(16, Version.V1_18_PLUS.getMaxSubChunk(Dimension.NETHER));
    }

    @Test
    public void data3dSingleBiome() {
        byte[] data = new byte[512 + 1 + 4 + 15];
        for (int i = 0; i < 256; i++) {
            int stored = i;
            data[i * 2] = (byte) stored;
            data[i * 2 + 1] = (byte) (stored >> 8);
        }
        data[512] = 1;
        data[513] = (byte) (191 & 0xff);
        data[514] = (byte) ((191 >> 8) & 0xff);
        data[515] = (byte) ((191 >> 16) & 0xff);
        data[516] = (byte) ((191 >> 24) & 0xff);
        for (int i = 517; i < data.length; i++) data[i] = (byte) 0xff;
        int[] heights = new int[256];
        int[] biomes = new int[256];
        BedrockChunk.parseData3D(data, heights, biomes, -64);
        for (int i = 0; i < 256; i++) {
            assertEquals(i - 64, heights[i]);
            assertEquals(191, biomes[i]);
        }
    }

    @Test
    public void data3dBiomesRoundTrip() {
        int[] biomes = new int[256];
        for (int i = 0; i < 256; i++) biomes[i] = 1 + (i % 5);
        boolean[] present = new boolean[24];
        java.util.Arrays.fill(present, 0, 10, true);
        byte[] section = BedrockChunk.buildData3DBiomeSection(biomes, present);
        byte[] data = new byte[512 + section.length];
        System.arraycopy(section, 0, data, 512, section.length);
        int[] heights = new int[256];
        int[] parsed = new int[256];
        BedrockChunk.parseData3D(data, heights, parsed, -64);
        assertArrayEquals(biomes, parsed);

        // single value round trip
        int[] single = new int[256];
        for (int i = 0; i < 256; i++) single[i] = 190;
        boolean[] singlePresent = new boolean[16];
        java.util.Arrays.fill(singlePresent, true);
        byte[] singleSection = BedrockChunk.buildData3DBiomeSection(single, singlePresent);
        byte[] singleData = new byte[512 + singleSection.length];
        System.arraycopy(singleSection, 0, singleData, 512, singleSection.length);
        int[] parsedSingle = new int[256];
        BedrockChunk.parseData3D(singleData, new int[256], parsedSingle, -64);
        assertArrayEquals(single, parsedSingle);
    }

    @Test
    public void data2dParsing() {
        byte[] data = new byte[768];
        for (int i = 0; i < 256; i++) {
            int h = 100 + i;
            data[i * 2] = (byte) h;
            data[i * 2 + 1] = (byte) (h >> 8);
            data[512 + i] = (byte) (i % 200);
        }
        int[] heights = new int[256];
        int[] biomes = new int[256];
        BedrockChunk.parseData2D(data, heights, biomes);
        for (int i = 0; i < 256; i++) {
            assertEquals(100 + i, heights[i]);
            assertEquals(i % 200, biomes[i]);
        }
    }

    @Test
    public void data2dWideBiomes() {
        byte[] data = new byte[1024];
        for (int i = 0; i < 256; i++) {
            int b = 300 + i;
            data[512 + i * 2] = (byte) b;
            data[512 + i * 2 + 1] = (byte) (b >> 8);
        }
        int[] heights = new int[256];
        int[] biomes = new int[256];
        BedrockChunk.parseData2D(data, heights, biomes);
        for (int i = 0; i < 256; i++) assertEquals(300 + i, biomes[i]);
    }

    @Test
    public void data2dLegacyParsing() {
        byte[] data = new byte[512 + 1024];
        for (int i = 0; i < 256; i++) {
            data[512 + i * 4] = (byte) (i % 50);
            data[512 + i * 4 + 1] = 10;
            data[512 + i * 4 + 2] = 20;
            data[512 + i * 4 + 3] = 30;
        }
        int[] heights = new int[256];
        int[] biomes = new int[256];
        BedrockChunk.parseData2DLegacy(data, heights, biomes);
        for (int i = 0; i < 256; i++) assertEquals(i % 50, biomes[i]);
    }

    @Test
    public void writeHeightsSigned() {
        byte[] data = new byte[512];
        int[] heights = new int[256];
        for (int i = 0; i < 256; i++) heights[i] = i - 64;
        BedrockChunk.writeHeights(data, heights, -64);
        int[] parsed = new int[256];
        BedrockChunk.parseData3D(data, parsed, new int[256], -64);
        assertArrayEquals(heights, parsed);
        byte[] legacy = new byte[512];
        int[] legacyHeights = new int[256];
        for (int i = 0; i < 256; i++) legacyHeights[i] = i;
        BedrockChunk.writeHeights(legacy, legacyHeights, 0);
        BedrockChunk.parseData3D(legacy, parsed, new int[256], 0);
        assertArrayEquals(legacyHeights, parsed);
    }
}
