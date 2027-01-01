package com.mithrilmania.blocktopograph.block;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class LegacyBlockCompatTest {
    @Test
    public void simpleBlocksMapToLegacyIds() {
        Block glass = BlockTemplates.getOfType("minecraft:glass")[0].getBlock();
        assertEquals("minecraft:glass", glass.getName());
        KnownBlockRepr g = LegacyBlockCompat.toLegacy(glass);
        assertEquals("glass id", KnownBlockRepr.B_20_0_GLASS, g);
        KnownBlockRepr stone = LegacyBlockCompat.toLegacy(BlockTemplates.getOfType("minecraft:stone")[0].getBlock());
        assertEquals("stone id", KnownBlockRepr.B_1_0_STONE, stone);
        KnownBlockRepr dirt = LegacyBlockCompat.toLegacy(BlockTemplates.getOfType("minecraft:dirt")[0].getBlock());
        assertEquals("dirt id", KnownBlockRepr.B_3_0_DIRT, dirt);
        assertEquals(KnownBlockRepr.B_20_0_GLASS, KnownBlockRepr.getBestBlock(20, 0));

        Block granite = new Block.Builder(BlockType.STONE).setProperty("stone_type", "granite").build();
        com.mithrilmania.blocktopograph.nbt.tags.CompoundTag graniteStates = LegacyBlockCompat.buildStates(granite);
        com.mithrilmania.blocktopograph.nbt.tags.Tag stoneTypeTag = graniteStates.getChildTagByKey("stone_type");
        assertEquals("granite", ((com.mithrilmania.blocktopograph.nbt.tags.StringTag) stoneTypeTag).getValue());
        assertEquals(KnownBlockRepr.B_1_1_STONE_GRANITE,
                BlockWithStatesToLegacyBlockMapper.getBestRepr(
                        new OldBlock(new OldBlockType("minecraft:stone"), graniteStates, 2012)));
        assertEquals(KnownBlockRepr.B_1_1_STONE_GRANITE, LegacyBlockCompat.toLegacy(granite));

        Block redWool = BlockTemplates.getOfType("minecraft:red_wool")[0].getBlock();
        assertEquals(KnownBlockRepr.B_35_14_WOOL_RED, LegacyBlockCompat.toLegacy(redWool));
        Block lightGrayConcrete = BlockTemplates.getOfType("minecraft:light_gray_concrete")[0].getBlock();
        assertEquals(KnownBlockRepr.B_236_8_CONCRETE_SILVER, LegacyBlockCompat.toLegacy(lightGrayConcrete));
        Block redGlass = BlockTemplates.getOfType("minecraft:red_stained_glass")[0].getBlock();
        assertEquals(KnownBlockRepr.B_241_14_STAINED_GLASS_RED, LegacyBlockCompat.toLegacy(redGlass));
    }
}
