package com.mithrilmania.blocktopograph.block;

import androidx.annotation.NonNull;

import com.google.common.collect.Streams;
import com.mithrilmania.blocktopograph.block.icon.NoBlockIcon;
import com.mithrilmania.blocktopograph.block.icon.TexPathBlockIcon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

public class BlockTemplates {

    private static final Map<String, BlockTemplate[]> allTemplates = new HashMap<>();

    private static final BlockTemplate unknownBlockTemplate = new BlockTemplate(
            null, new Block.Builder(BlockType.UNKNOWN).build(),
            new NoBlockIcon(), 0xff808080, false);

    static {
        init();
    }

    private static void init() {
        initGenerated();




        allTemplates.put("minecraft:air", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.AIR).build(), new TexPathBlockIcon(null), 0x00000000, false)
        });
        allTemplates.put("minecraft:stone", new BlockTemplate[]{
                new BlockTemplate("stone", new Block.Builder(BlockType.STONE).setProperty("stone_type", "stone").build(), new TexPathBlockIcon("blocks/stone.png"), 0xff464646, false),
                new BlockTemplate("granite", new Block.Builder(BlockType.STONE).setProperty("stone_type", "granite").build(), new TexPathBlockIcon("blocks/stone_granite.png"), 0xff8c7167, false),
                new BlockTemplate("granite_smooth", new Block.Builder(BlockType.STONE).setProperty("stone_type", "granite_smooth").build(), new TexPathBlockIcon("blocks/stone_granite_smooth.png"), 0xff946251, false),
                new BlockTemplate("diorite", new Block.Builder(BlockType.STONE).setProperty("stone_type", "diorite").build(), new TexPathBlockIcon("blocks/stone_diorite.png"), 0xffc6c6c6, false),
                new BlockTemplate("diorite_smooth", new Block.Builder(BlockType.STONE).setProperty("stone_type", "diorite_smooth").build(), new TexPathBlockIcon("blocks/stone_diorite_smooth.png"), 0xffbebec1, false),
                new BlockTemplate("andesite", new Block.Builder(BlockType.STONE).setProperty("stone_type", "andesite").build(), new TexPathBlockIcon("blocks/stone_andesite.png"), 0xff797777, false),
                new BlockTemplate("andesite_smooth", new Block.Builder(BlockType.STONE).setProperty("stone_type", "andesite_smooth").build(), new TexPathBlockIcon("blocks/stone_andesite_smooth.png"), 0xff828382, false)
        });
        allTemplates.put("minecraft:grass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GRASS).build(), new TexPathBlockIcon("blocks/grass_side_carried.png"), 0xff939393, true)
        });
        allTemplates.put("minecraft:dirt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DIRT).setProperty("dirt_type", "normal").build(), new TexPathBlockIcon("blocks/dirt.png"), 0xff866043, true)
        });
        allTemplates.put("minecraft:cobblestone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.COBBLESTONE).build(), new TexPathBlockIcon("blocks/cobblestone.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:planks", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "oak").build(), new TexPathBlockIcon("blocks/planks_oak.png"), 0xff9c7f4e, false),
                new BlockTemplate("spruce", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "spruce").build(), new TexPathBlockIcon("blocks/planks_spruce.png"), 0xff5a3d0d, false),
                new BlockTemplate("birch", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "birch").build(), new TexPathBlockIcon("blocks/planks_birch.png"), 0xffdabd8d, false),
                new BlockTemplate("jungle", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "jungle").build(), new TexPathBlockIcon("blocks/planks_jungle.png"), 0xffBa7d5d, false),
                new BlockTemplate("acacia", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "acacia").build(), new TexPathBlockIcon("blocks/planks_acacia.png"), 0xff934f39, false),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.PLANKS).setProperty("wood_type", "dark_oak").build(), new TexPathBlockIcon("blocks/planks_big_oak.png"), 0xff3b260f, false)
        });
        allTemplates.put("minecraft:sapling", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "oak").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_oak.png"), 0x6b476625, false),
                new BlockTemplate("spruce", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "spruce").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_spruce.png"), 0x53333a21, false),
                new BlockTemplate("birch", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "birch").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_birch.png"), 0x6b769654, false),
                new BlockTemplate("jungle", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "jungle").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_jungle.png"), 0x55305612, false),
                new BlockTemplate("acacia", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "acacia").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_acacia.png"), 0xff718919, false),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.SAPLING).setProperty("sapling_type", "dark_oak").setProperty("age_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sapling_roofed_oak.png"), 0xff6f522d, false)
        });
        allTemplates.put("minecraft:bedrock", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BEDROCK).setProperty("infiniburn_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/bedrock.png"), 0xff535353, false)
        });
        allTemplates.put("minecraft:flowing_water", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FLOWING_WATER).setProperty("liquid_depth", 0).build(), new TexPathBlockIcon("blocks/water_flow.png"), 0x802e43f4, false)
        });
        allTemplates.put("minecraft:water", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WATER).setProperty("liquid_depth", 0).build(), new TexPathBlockIcon("blocks/water_still.png"), 0x802e43f4, false)
        });
        allTemplates.put("minecraft:flowing_lava", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FLOWING_LAVA).setProperty("liquid_depth", 0).build(), new TexPathBlockIcon("blocks/lava_flow.png"), 0xf0d45a12, false)
        });
        allTemplates.put("minecraft:lava", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LAVA).setProperty("liquid_depth", 0).build(), new TexPathBlockIcon("blocks/lava_still.png"), 0xf0d45a12, false)
        });
        allTemplates.put("minecraft:sand", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.SAND).setProperty("sand_type", "normal").build(), new TexPathBlockIcon("blocks/sand.png"), 0xffdbd3a0, false),
                new BlockTemplate("red", new Block.Builder(BlockType.SAND).setProperty("sand_type", "red").build(), new TexPathBlockIcon("blocks/red_sand.png"), 0xffa7531f, false)
        });
        allTemplates.put("minecraft:gravel", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GRAVEL).build(), new TexPathBlockIcon("blocks/gravel.png"), 0xff7e7c7a, false)
        });
        allTemplates.put("minecraft:gold_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GOLD_ORE).build(), new TexPathBlockIcon("blocks/gold_ore.png"), 0xff8f8b7c, false)
        });
        allTemplates.put("minecraft:iron_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.IRON_ORE).build(), new TexPathBlockIcon("blocks/iron_ore.png"), 0xff87827e, false)
        });
        allTemplates.put("minecraft:coal_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.COAL_ORE).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff737373, false)
        });
        allTemplates.put("minecraft:log", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.LOG).setProperty("old_log_type", "oak").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log_oak.png"), 0xff9a7d4d, false),
                new BlockTemplate("spruce", new Block.Builder(BlockType.LOG).setProperty("old_log_type", "spruce").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log_spruce.png"), 0xff5a3d0d, false),
                new BlockTemplate("birch", new Block.Builder(BlockType.LOG).setProperty("old_log_type", "birch").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log_birch.png"), 0xffdabd8d, false),
                new BlockTemplate("jungle", new Block.Builder(BlockType.LOG).setProperty("old_log_type", "jungle").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log_jungle.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:leaves", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.LEAVES).setProperty("old_leaf_type", "oak").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves_oak.png"), 0xff878787, true),
                new BlockTemplate("spruce", new Block.Builder(BlockType.LEAVES).setProperty("old_leaf_type", "spruce").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves_spruce.png"), 0xff132613, true),
                new BlockTemplate("birch", new Block.Builder(BlockType.LEAVES).setProperty("old_leaf_type", "birch").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves_birch.png"), 0xff283816, true),
                new BlockTemplate("jungle", new Block.Builder(BlockType.LEAVES).setProperty("old_leaf_type", "jungle").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves_jungle.png"), 0xff918e86, true)
        });
        allTemplates.put("minecraft:sponge", new BlockTemplate[]{
                new BlockTemplate("dry", new Block.Builder(BlockType.SPONGE).setProperty("sponge_type", "dry").build(), new TexPathBlockIcon("blocks/sponge_dry.png"), 0xffb6b639, false),
                new BlockTemplate("wet", new Block.Builder(BlockType.SPONGE).setProperty("sponge_type", "wet").build(), new TexPathBlockIcon("blocks/sponge_wet.png"), 0xff9b9a33, false)
        });
        allTemplates.put("minecraft:glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GLASS).build(), new TexPathBlockIcon("blocks/glass.png"), 0x46daf0f4, false)
        });
        allTemplates.put("minecraft:lapis_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LAPIS_ORE).build(), new TexPathBlockIcon("blocks/lapis_ore.png"), 0xff667086, false)
        });
        allTemplates.put("minecraft:lapis_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LAPIS_BLOCK).build(), new TexPathBlockIcon("blocks/lapis_block.png"), 0xff1d47a5, false)
        });
        allTemplates.put("minecraft:dispenser", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DISPENSER).setProperty("facing_direction", 0).setProperty("triggered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/dispenser.png"), 0xff606060, false)
        });
        allTemplates.put("minecraft:sandstone", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.SANDSTONE).setProperty("sand_stone_type", "default").build(), new TexPathBlockIcon("blocks/sandstone_default.png"), 0xffdad29e, false),
                new BlockTemplate("chiseled", new Block.Builder(BlockType.SANDSTONE).setProperty("sand_stone_type", "heiroglyphs").build(), new TexPathBlockIcon("blocks/sandstone_chiseled.png"), 0xffdad1a2, false),
                new BlockTemplate("smooth", new Block.Builder(BlockType.SANDSTONE).setProperty("sand_stone_type", "cut").build(), new TexPathBlockIcon("blocks/sandstone_smooth.png"), 0xffdad1a2, false)
        });
        allTemplates.put("minecraft:noteblock", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NOTEBLOCK).build(), new TexPathBlockIcon("blocks/noteblock.png"), 0xff644332, false)
        });
        allTemplates.put("minecraft:bed", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BED).setProperty("direction", 0).setProperty("head_piece_bit", (byte) 0).setProperty("occupied_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/bed.png"), 0xff8e1616, false)
        });
        allTemplates.put("minecraft:golden_rail", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GOLDEN_RAIL).setProperty("rail_direction", 0).setProperty("rail_data_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/golden_rail.png"), 0xab9a6846, false)
        });
        allTemplates.put("minecraft:detector_rail", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DETECTOR_RAIL).setProperty("rail_direction", 0).setProperty("rail_data_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/detector_rail.png"), 0x9b786559, false)
        });
        allTemplates.put("minecraft:sticky_piston", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STICKY_PISTON).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/sticky_piston.png"), 0xff8d9263, false)
        });
        allTemplates.put("minecraft:web", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WEB).build(), new TexPathBlockIcon("blocks/web.png"), 0x68dcdcdc, false)
        });
        allTemplates.put("minecraft:tallgrass", new BlockTemplate[]{
                new BlockTemplate("fern", new Block.Builder(BlockType.TALLGRASS).setProperty("tall_grass_type", "tall").build(), new TexPathBlockIcon("blocks/tallgrass_fern.png"), 0xff747474, true),
                new BlockTemplate("grass", new Block.Builder(BlockType.TALLGRASS).setProperty("tall_grass_type", "fern").build(), new TexPathBlockIcon("blocks/tallgrass_grass.png"), 0x4e787878, true)
        });
        allTemplates.put("minecraft:deadbush", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DEADBUSH).build(), new TexPathBlockIcon("blocks/deadbush.png"), 0x517b4f19, false)
        });
        allTemplates.put("minecraft:piston", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PISTON).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/piston.png"), 0xff998159, false)
        });
        allTemplates.put("minecraft:pistonArmCollision", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PISTONARMCOLLISION).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/pistonArmCollision.png"), 0xff9c7f4e, false)
        });
        allTemplates.put("minecraft:wool", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.WOOL).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/wool_colored_white.png"), 0xffdddddd, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.WOOL).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/wool_colored_orange.png"), 0xffdb7d3e, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.WOOL).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/wool_colored_magenta.png"), 0xffb350bc, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.WOOL).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/wool_colored_light_blue.png"), 0xff6a8ac9, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.WOOL).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/wool_colored_yellow.png"), 0xffb1a627, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.WOOL).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/wool_colored_lime.png"), 0xff41ae38, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.WOOL).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/wool_colored_pink.png"), 0xffd08499, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.WOOL).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/wool_colored_gray.png"), 0xff404040, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.WOOL).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/wool_colored_silver.png"), 0xff9aa1a1, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.WOOL).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/wool_colored_cyan.png"), 0xff2e6e89, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.WOOL).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/wool_colored_purple.png"), 0xff7e3db5, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.WOOL).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/wool_colored_blue.png"), 0xff2e388d, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.WOOL).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/wool_colored_brown.png"), 0xff4f321f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.WOOL).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/wool_colored_green.png"), 0xff35461b, false),
                new BlockTemplate("red", new Block.Builder(BlockType.WOOL).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/wool_colored_red.png"), 0xff963430, false),
                new BlockTemplate("black", new Block.Builder(BlockType.WOOL).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/wool_colored_black.png"), 0xff191616, false)
        });
        allTemplates.put("minecraft:element_0", new BlockTemplate[]{
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false),
                new BlockTemplate("unknown", new Block.Builder(BlockType.ELEMENT_0).build(), new TexPathBlockIcon("blocks/coal_ore.png"), 0xff191616, false)
        });
        allTemplates.put("minecraft:yellow_flower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.YELLOW_FLOWER).build(), new TexPathBlockIcon("blocks/yellow_flower.png"), 0x1e6ca200, false)
        });
        allTemplates.put("minecraft:red_flower", new BlockTemplate[]{
                new BlockTemplate("poppy", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "poppy").build(), new TexPathBlockIcon("blocks/flower_poppy.png"), 0x1d8a2b0d, false),
                new BlockTemplate("blue_orchid", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "orchid").build(), new TexPathBlockIcon("blocks/flower_blue_orchid.png"), 0x1d188fd3, false),
                new BlockTemplate("allium", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "allium").build(), new TexPathBlockIcon("blocks/flower_allium.png"), 0x1ddbb7f8, false),
                new BlockTemplate("houstonia", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "houstonia").build(), new TexPathBlockIcon("blocks/flower_houstonia.png"), 0x1defef99, false),
                new BlockTemplate("tulip_red", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "tulip_red").build(), new TexPathBlockIcon("blocks/flower_tulip_red.png"), 0x1dbd2604, false),
                new BlockTemplate("tulip_orange", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "tulip_orange").build(), new TexPathBlockIcon("blocks/flower_tulip_orange.png"), 0x1dd06713, false),
                new BlockTemplate("tulip_white", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "tulip_white").build(), new TexPathBlockIcon("blocks/flower_tulip_white.png"), 0x1df9f9f9, false),
                new BlockTemplate("tulip_pink", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "tulip_pink").build(), new TexPathBlockIcon("blocks/flower_tulip_pink.png"), 0x1dbeb3be, false),
                new BlockTemplate("oxeye_daisy", new Block.Builder(BlockType.RED_FLOWER).setProperty("flower_type", "oxeye").build(), new TexPathBlockIcon("blocks/flower_oxeye_daisy.png"), 0x1ddadada, false)
        });
        allTemplates.put("minecraft:brown_mushroom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BROWN_MUSHROOM).build(), new TexPathBlockIcon("blocks/brown_mushroom.png"), 0x198a6953, false)
        });
        allTemplates.put("minecraft:red_mushroom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.RED_MUSHROOM).build(), new TexPathBlockIcon("blocks/red_mushroom.png"), 0x21c33538, false)
        });
        allTemplates.put("minecraft:gold_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GOLD_BLOCK).build(), new TexPathBlockIcon("blocks/gold_block.png"), 0xfff9ec4e, false)
        });
        allTemplates.put("minecraft:iron_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.IRON_BLOCK).build(), new TexPathBlockIcon("blocks/iron_block.png"), 0xffdbdbdb, false)
        });
        allTemplates.put("minecraft:double_stone_slab", new BlockTemplate[]{
                new BlockTemplate("stone", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "smooth_stone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_stone.png"), 0xff9f9f9f, false),
                new BlockTemplate("sand", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "sandstone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_sand.png"), 0xffdad29e, false),
                new BlockTemplate("wood", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "wood").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_wood.png"), 0xff9c7f4e, false),
                new BlockTemplate("cobble", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "cobblestone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_cobble.png"), 0xff7a7a7a, false),
                new BlockTemplate("brick", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_brick.png"), 0xff926356, false),
                new BlockTemplate("smooth_stone_brick", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "stone_brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_smooth_stone_brick.png"), 0xff7d7d7d, false),
                new BlockTemplate("quartz", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "quartz").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_quartz.png"), 0xff2c161a, false),
                new BlockTemplate("nether_brick", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "nether_brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab_nether_brick.png"), 0xffece9e2, false),
                new BlockTemplate("red_sandstone", new Block.Builder(BlockType.DOUBLE_STONE_SLAB).setProperty("stone_slab_type", "smooth_stone").setProperty("top_slot_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/double_stone_slab_red_sandstone.png"), 0xff9f9f9f, false)
        });
        allTemplates.put("minecraft:stone_slab", new BlockTemplate[]{
                new BlockTemplate("stone", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "smooth_stone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff9f9f9f, false),
                new BlockTemplate("sand", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "sandstone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xffdad29e, false),
                new BlockTemplate("wood", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "wood").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff9c7f4e, false),
                new BlockTemplate("cobble", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "cobblestone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff7a7a7a, false),
                new BlockTemplate("brick", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff926356, false),
                new BlockTemplate("smooth_stone_brick", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "stone_brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff7d7d7d, false),
                new BlockTemplate("quartz", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "quartz").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xff2c161a, false),
                new BlockTemplate("nether_brick", new Block.Builder(BlockType.STONE_SLAB).setProperty("stone_slab_type", "nether_brick").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab_side.png"), 0xffece9e2, false)
        });
        allTemplates.put("minecraft:brick_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BRICK_BLOCK).build(), new TexPathBlockIcon("blocks/brick_block.png"), 0xff926356, false)
        });
        allTemplates.put("minecraft:tnt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TNT).setProperty("allow_underwater_bit", (byte) 0).setProperty("explode_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/tnt.png"), 0xff82412f, false)
        });
        allTemplates.put("minecraft:bookshelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BOOKSHELF).build(), new TexPathBlockIcon("blocks/bookshelf.png"), 0xff6b5839, false)
        });
        allTemplates.put("minecraft:mossy_cobblestone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MOSSY_COBBLESTONE).build(), new TexPathBlockIcon("blocks/mossy_cobblestone.png"), 0xff677967, false)
        });
        allTemplates.put("minecraft:obsidian", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.OBSIDIAN).build(), new TexPathBlockIcon("blocks/obsidian.png"), 0xff14121d, false)
        });
        allTemplates.put("minecraft:torch", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TORCH).setProperty("torch_facing_direction", "unknown").build(), new TexPathBlockIcon("blocks/torch.png"), 0x13826a3a, false)
        });
        allTemplates.put("minecraft:fire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FIRE).setProperty("age", 0).build(), new TexPathBlockIcon("blocks/fire.png"), 0x8bd38c35, false)
        });
        allTemplates.put("minecraft:mob_spawner", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MOB_SPAWNER).build(), new TexPathBlockIcon("blocks/mob_spawner.png"), 0x9b1a2731, false)
        });
        allTemplates.put("minecraft:oak_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.OAK_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/oak_stairs.png"), 0xff9c7f4e, false)
        });
        allTemplates.put("minecraft:chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CHEST).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/chest_front.png"), 0xc86f5739, false)
        });
        allTemplates.put("minecraft:redstone_wire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REDSTONE_WIRE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/redstone_wire.png"), 0x80fa1010, false)
        });
        allTemplates.put("minecraft:diamond_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DIAMOND_ORE).build(), new TexPathBlockIcon("blocks/diamond_ore.png"), 0xff818c8f, false)
        });
        allTemplates.put("minecraft:diamond_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DIAMOND_BLOCK).build(), new TexPathBlockIcon("blocks/diamond_block.png"), 0xff61dbd5, false)
        });
        allTemplates.put("minecraft:crafting_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CRAFTING_TABLE).build(), new TexPathBlockIcon("blocks/crafting_table.png"), 0xff6b472a, false)
        });
        allTemplates.put("minecraft:wheat", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WHEAT).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/wheat.png"), 0x0500b312, false)
        });
        allTemplates.put("minecraft:farmland", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FARMLAND).setProperty("moisturized_amount", 0).build(), new TexPathBlockIcon("blocks/farmland.png"), 0xff734b2d, false)
        });
        allTemplates.put("minecraft:furnace", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FURNACE).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/furnace.png"), 0xff606060, false)
        });
        allTemplates.put("minecraft:lit_furnace", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LIT_FURNACE).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/lit_furnace.png"), 0xff606060, false)
        });
        allTemplates.put("minecraft:standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STANDING_SIGN).setProperty("ground_sign_direction", 0).build(), new TexPathBlockIcon("blocks/standing_sign.png"), 0x566f5739, false)
        });
        allTemplates.put("minecraft:wooden_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WOODEN_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_door.png"), 0xcf866733, false)
        });
        allTemplates.put("minecraft:ladder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LADDER).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/ladder.png"), 0x8f795f34, false)
        });
        allTemplates.put("minecraft:rail", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.RAIL).setProperty("rail_direction", 0).build(), new TexPathBlockIcon("blocks/rail.png"), 0x8f796c58, false)
        });
        allTemplates.put("minecraft:stone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STONE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_stairs.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WALL_SIGN).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/wall_sign.png"), 0x206f5739, false)
        });
        allTemplates.put("minecraft:lever", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LEVER).setProperty("lever_direction", "down_east_west").setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/lever.png"), 0x136a5940, false)
        });
        allTemplates.put("minecraft:stone_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STONE_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/stone_pressure_plate.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:iron_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.IRON_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/iron_door.png"), 0xcfbababa, false)
        });
        allTemplates.put("minecraft:wooden_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WOODEN_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/wooden_pressure_plate.png"), 0xff9c7f4e, false)
        });
        allTemplates.put("minecraft:redstone_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REDSTONE_ORE).build(), new TexPathBlockIcon("blocks/redstone_ore.png"), 0xff846b6b, false)
        });
        allTemplates.put("minecraft:lit_redstone_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LIT_REDSTONE_ORE).build(), new TexPathBlockIcon("blocks/lit_redstone_ore.png"), 0xff846b6b, false)
        });
        allTemplates.put("minecraft:unlit_redstone_torch", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:redstone_torch", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REDSTONE_TORCH).setProperty("torch_facing_direction", "unknown").build(), new TexPathBlockIcon("blocks/redstone_torch.png"), 0x46a74b29, false)
        });
        allTemplates.put("minecraft:stone_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STONE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_button.png"), 0x28565656, false)
        });
        allTemplates.put("minecraft:snow_layer", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SNOW_LAYER).setProperty("covered_bit", (byte) 0).setProperty("height", 0).build(), new TexPathBlockIcon("blocks/snow_layer.png"), 0xffeffbfb, false)
        });
        allTemplates.put("minecraft:ice", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ICE).build(), new TexPathBlockIcon("blocks/ice.png"), 0x9f7dadff, false)
        });
        allTemplates.put("minecraft:snow", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SNOW).build(), new TexPathBlockIcon("blocks/snow.png"), 0xffeffbfb, false)
        });
        allTemplates.put("minecraft:cactus", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CACTUS).setProperty("age", 0).build(), new TexPathBlockIcon("blocks/cactus.png"), 0xc30d6318, false)
        });
        allTemplates.put("minecraft:clay", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CLAY).build(), new TexPathBlockIcon("blocks/clay.png"), 0xff9ea4b0, false)
        });
        allTemplates.put("minecraft:reeds", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REEDS).setProperty("age", 0).build(), new TexPathBlockIcon("blocks/reeds.png"), 0x8c94c065, false)
        });
        allTemplates.put("minecraft:jukebox", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUKEBOX).build(), new TexPathBlockIcon("blocks/fence_birch_fence.png"), 0x8f463822, false)
        });
        allTemplates.put("minecraft:fence", new BlockTemplate[]{
                new BlockTemplate("fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "oak").build(), new TexPathBlockIcon("blocks/fence_fence.png"), 0x8f463822, false),
                new BlockTemplate("spruce_fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "spruce").build(), new TexPathBlockIcon("blocks/fence_spruce_fence.png"), 0x8f5a3d0d, false),
                new BlockTemplate("birch_fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "birch").build(), new TexPathBlockIcon("blocks/fence_birch_fence.png"), 0x8fdabd8d, false),
                new BlockTemplate("jungle_fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "jungle").build(), new TexPathBlockIcon("blocks/fence_jungle_fence.png"), 0x8fBa7d5d, false),
                new BlockTemplate("acacia_fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "acacia").build(), new TexPathBlockIcon("blocks/fence_acacia_fence.png"), 0x8f934f39, false),
                new BlockTemplate("dark_oak_fence", new Block.Builder(BlockType.FENCE).setProperty("wood_type", "dark_oak").build(), new TexPathBlockIcon("blocks/fence_dark_oak_fence.png"), 0x8f2d2213, false)
        });
        allTemplates.put("minecraft:pumpkin", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PUMPKIN).setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/pumpkin.png"), 0xffc07615, false)
        });
        allTemplates.put("minecraft:netherrack", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NETHERRACK).build(), new TexPathBlockIcon("blocks/netherrack.png"), 0xff6f3634, false)
        });
        allTemplates.put("minecraft:soul_sand", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SOUL_SAND).build(), new TexPathBlockIcon("blocks/soul_sand.png"), 0xff544033, false)
        });
        allTemplates.put("minecraft:glowstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GLOWSTONE).build(), new TexPathBlockIcon("blocks/glowstone.png"), 0xff8f7645, false)
        });
        allTemplates.put("minecraft:portal", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PORTAL).setProperty("portal_axis", "unknown").build(), new TexPathBlockIcon("blocks/portal.png"), 0xc8410491, false)
        });
        allTemplates.put("minecraft:lit_pumpkin", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LIT_PUMPKIN).setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/lit_pumpkin.png"), 0xffc07615, false)
        });
        allTemplates.put("minecraft:cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CAKE).setProperty("bite_counter", 0).build(), new TexPathBlockIcon("blocks/cake.png"), 0xc3e4cdce, false)
        });
        allTemplates.put("minecraft:unpowered_repeater", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.UNPOWERED_REPEATER).setProperty("direction", 0).setProperty("repeater_delay", 0).build(), new TexPathBlockIcon("blocks/unpowered_repeater.png"), 0xff979393, false)
        });
        allTemplates.put("minecraft:powered_repeater", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:invisibleBedrock", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.INVISIBLEBEDROCK).build(), new TexPathBlockIcon("blocks/invisibleBedrock.png"), 0x3c282828, false)
        });
        allTemplates.put("minecraft:trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/trapdoor.png"), 0xdb7e5d2d, false)
        });
        allTemplates.put("minecraft:monster_egg", new BlockTemplate[]{
                new BlockTemplate("stone", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "stone").build(), new TexPathBlockIcon("blocks/monster_egg_stone.png"), 0xff7d7d7d, false),
                new BlockTemplate("cobble", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "cobblestone").build(), new TexPathBlockIcon("blocks/monster_egg_cobble.png"), 0xff7a7a7a, false),
                new BlockTemplate("brick", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "stone_brick").build(), new TexPathBlockIcon("blocks/monster_egg_brick.png"), 0xff7a7a7a, false),
                new BlockTemplate("mossybrick", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "mossy_stone_brick").build(), new TexPathBlockIcon("blocks/monster_egg_mossybrick.png"), 0xff7b6651, false),
                new BlockTemplate("crackedbrick", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "cracked_stone_brick").build(), new TexPathBlockIcon("blocks/monster_egg_crackedbrick.png"), 0xff7b6651, false),
                new BlockTemplate("chiseledbrick", new Block.Builder(BlockType.MONSTER_EGG).setProperty("monster_egg_stone_type", "chiseled_stone_brick").build(), new TexPathBlockIcon("blocks/monster_egg_chiseledbrick.png"), 0xff7b6651, false)
        });
        allTemplates.put("minecraft:stonebrick", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.STONEBRICK).setProperty("stone_brick_type", "default").build(), new TexPathBlockIcon("blocks/stonebrick_default.png"), 0xff7a7a7a, false),
                new BlockTemplate("mossy", new Block.Builder(BlockType.STONEBRICK).setProperty("stone_brick_type", "mossy").build(), new TexPathBlockIcon("blocks/stonebrick_mossy.png"), 0xff72776a, false),
                new BlockTemplate("cracked", new Block.Builder(BlockType.STONEBRICK).setProperty("stone_brick_type", "cracked").build(), new TexPathBlockIcon("blocks/stonebrick_cracked.png"), 0xff767676, false),
                new BlockTemplate("chiseled", new Block.Builder(BlockType.STONEBRICK).setProperty("stone_brick_type", "chiseled").build(), new TexPathBlockIcon("blocks/stonebrick_chiseled.png"), 0xff767676, false),
                new BlockTemplate("smooth", new Block.Builder(BlockType.STONEBRICK).setProperty("stone_brick_type", "smooth").build(), new TexPathBlockIcon("blocks/stonebrick_smooth.png"), 0xff767676, false)
        });
        allTemplates.put("minecraft:brown_mushroom_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BROWN_MUSHROOM_BLOCK).setProperty("huge_mushroom_bits", 0).build(), new TexPathBlockIcon("blocks/brown_mushroom_block.png"), 0xff8d6a53, false)
        });
        allTemplates.put("minecraft:red_mushroom_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.RED_MUSHROOM_BLOCK).setProperty("huge_mushroom_bits", 0).build(), new TexPathBlockIcon("blocks/red_mushroom_block.png"), 0xffb62524, false)
        });
        allTemplates.put("minecraft:iron_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.IRON_BARS).build(), new TexPathBlockIcon("blocks/iron_bars.png"), 0x736d6c6a, false)
        });
        allTemplates.put("minecraft:glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GLASS_PANE).build(), new TexPathBlockIcon("blocks/glass_pane.png"), 0x1fd3eff4, false)
        });
        allTemplates.put("minecraft:melon_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MELON_BLOCK).build(), new TexPathBlockIcon("blocks/melon_block.png"), 0xff979924, false)
        });
        allTemplates.put("minecraft:pumpkin_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PUMPKIN_STEM).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/pumpkin_stem.png"), 0x1e87b759, false)
        });
        allTemplates.put("minecraft:melon_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MELON_STEM).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/melon_stem.png"), 0x1e87b759, false)
        });
        allTemplates.put("minecraft:vine", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.VINE).setProperty("vine_direction_bits", 0).build(), new TexPathBlockIcon("blocks/vine.png"), 0x8a6f6f6f, false)
        });
        allTemplates.put("minecraft:fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/fence_gate.png"), 0x7b463822, false)
        });
        allTemplates.put("minecraft:brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BRICK_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/brick_stairs.png"), 0xff926356, false)
        });
        allTemplates.put("minecraft:stone_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STONE_BRICK_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_brick_stairs.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:mycelium", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MYCELIUM).build(), new TexPathBlockIcon("blocks/mycelium.png"), 0xff6f6369, false)
        });
        allTemplates.put("minecraft:waterlily", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WATERLILY).build(), new TexPathBlockIcon("blocks/waterlily.png"), 0x93335a21, false)
        });
        allTemplates.put("minecraft:nether_brick", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NETHER_BRICK).build(), new TexPathBlockIcon("blocks/nether_brick.png"), 0xff2c161a, false)
        });
        allTemplates.put("minecraft:nether_brick_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NETHER_BRICK_FENCE).build(), new TexPathBlockIcon("blocks/nether_brick_fence.png"), 0xff2c161a, false)
        });
        allTemplates.put("minecraft:nether_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NETHER_BRICK_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/nether_brick_stairs.png"), 0xff2c161a, false)
        });
        allTemplates.put("minecraft:nether_wart", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.NETHER_WART).setProperty("age", 0).build(), new TexPathBlockIcon("blocks/nether_wart.png"), 0x2a6a0e1e, false)
        });
        allTemplates.put("minecraft:enchanting_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ENCHANTING_TABLE).build(), new TexPathBlockIcon("blocks/enchanting_table.png"), 0xff67403b, false)
        });
        allTemplates.put("minecraft:brewing_stand", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BREWING_STAND).setProperty("brewing_stand_slot_a_bit", (byte) 0).setProperty("brewing_stand_slot_b_bit", (byte) 0).setProperty("brewing_stand_slot_c_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/brewing_stand.png"), 0x767c6751, false)
        });
        allTemplates.put("minecraft:cauldron", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CAULDRON).setProperty("cauldron_liquid", "water").setProperty("fill_level", 0).build(), new TexPathBlockIcon("blocks/cauldron.png"), 0xff373737, false)
        });
        allTemplates.put("minecraft:end_portal", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_PORTAL).build(), new TexPathBlockIcon("blocks/endframe_top.png"), 0xff101010, false)
        });
        allTemplates.put("minecraft:end_portal_frame", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_PORTAL_FRAME).setProperty("direction", 0).setProperty("end_portal_eye_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/endframe_side.png"), 0xff597560, false)
        });
        allTemplates.put("minecraft:end_stone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_STONE).build(), new TexPathBlockIcon("blocks/end_stone.png"), 0xffdddfa5, false)
        });
        allTemplates.put("minecraft:dragon_egg", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DRAGON_EGG).build(), new TexPathBlockIcon("blocks/dragon_egg.png"), 0xff0c090f, false)
        });
        allTemplates.put("minecraft:redstone_lamp", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REDSTONE_LAMP).build(), new TexPathBlockIcon("blocks/redstone_lamp.png"), 0xff462b1a, false)
        });
        allTemplates.put("minecraft:lit_redstone_lamp", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:dropper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DROPPER).setProperty("facing_direction", 0).setProperty("triggered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/dropper.png"), 0xff9c7f4e, false)
        });
        allTemplates.put("minecraft:activator_rail", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACTIVATOR_RAIL).setProperty("rail_direction", 0).setProperty("rail_data_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/activator_rail.png"), 0xff9c7f4e, false)
        });
        allTemplates.put("minecraft:cocoa", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:sandstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SANDSTONE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/sandstone_stairs.png"), 0xffdad29e, false)
        });
        allTemplates.put("minecraft:emerald_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.EMERALD_ORE).build(), new TexPathBlockIcon("blocks/emerald_ore.png"), 0xff6d8074, false)
        });
        allTemplates.put("minecraft:ender_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ENDER_CHEST).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/ender_chest_front.png"), 0xc82c3e40, false)
        });
        allTemplates.put("minecraft:tripwire_hook", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TRIPWIRE_HOOK).setProperty("direction", 0).setProperty("attached_bit", (byte) 0).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/tripwire_hook.png"), 0x2d8a8171, false)
        });
        allTemplates.put("minecraft:tripWire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TRIPWIRE).setProperty("attached_bit", (byte) 0).setProperty("disarmed_bit", (byte) 0).setProperty("powered_bit", (byte) 0).setProperty("suspended_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/tripWire.png"), 0x2d818181, false)
        });
        allTemplates.put("minecraft:emerald_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.EMERALD_BLOCK).build(), new TexPathBlockIcon("blocks/emerald_block.png"), 0xff51d975, false)
        });
        allTemplates.put("minecraft:spruce_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/spruce_stairs.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:birch_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/birch_stairs.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:jungle_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/jungle_stairs.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:beacon", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BEACON).build(), new TexPathBlockIcon("blocks/beacon.png"), 0xff74ddd7, false)
        });
        allTemplates.put("minecraft:cobblestone_wall", new BlockTemplate[]{
                new BlockTemplate("normal", new Block.Builder(BlockType.COBBLESTONE_WALL).setProperty("wall_block_type", "cobblestone").build(), new TexPathBlockIcon("blocks/cobblestone_wall_normal.png"), 0xff7a7a7a, false),
                new BlockTemplate("mossy", new Block.Builder(BlockType.COBBLESTONE_WALL).setProperty("wall_block_type", "mossy_cobblestone").build(), new TexPathBlockIcon("blocks/cobblestone_wall_mossy.png"), 0xff506a50, false)
        });
        allTemplates.put("minecraft:flower_pot", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FLOWER_POT).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/flower_pot.png"), 0x31764133, false)
        });
        allTemplates.put("minecraft:carrots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CARROTS).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/carrots.png"), 0x0901ab10, false)
        });
        allTemplates.put("minecraft:potatoes", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.POTATOES).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/potatoes.png"), 0x0901ab10, false)
        });
        allTemplates.put("minecraft:wooden_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.WOODEN_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_button.png"), 0x2878613e, false)
        });
        allTemplates.put("minecraft:skull", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SKULL).setProperty("facing_direction", 0).setProperty("no_drop_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/skull.png"), 0x8c8c8c8c, false)
        });
        allTemplates.put("minecraft:anvil", new BlockTemplate[]{
                new BlockTemplate("intact", new Block.Builder(BlockType.ANVIL).setProperty("direction", 0).setProperty("damage", "undamaged").build(), new TexPathBlockIcon("blocks/anvil_intact.png"), 0x9f403c3c, false),
                new BlockTemplate("slightly_damaged", new Block.Builder(BlockType.ANVIL).setProperty("direction", 0).setProperty("damage", "slightly_damaged").build(), new TexPathBlockIcon("blocks/anvil_slightly_damaged.png"), 0x9f403c3c, false),
                new BlockTemplate("very_damaged", new Block.Builder(BlockType.ANVIL).setProperty("direction", 0).setProperty("damage", "very_damaged").build(), new TexPathBlockIcon("blocks/anvil_very_damaged.png"), 0x9f403c3c, false)
        });
        allTemplates.put("minecraft:trapped_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.TRAPPED_CHEST).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/chest_front.png"), 0xfe6f5739, false)
        });
        allTemplates.put("minecraft:light_weighted_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.LIGHT_WEIGHTED_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/light_weighted_pressure_plate.png"), 0xc8f9ec4e, false)
        });
        allTemplates.put("minecraft:heavy_weighted_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HEAVY_WEIGHTED_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/heavy_weighted_pressure_plate.png"), 0xc8dbdbdb, false)
        });
        allTemplates.put("minecraft:unpowered_comparator", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.UNPOWERED_COMPARATOR).setProperty("direction", 0).setProperty("output_lit_bit", (byte) 0).setProperty("output_subtract_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/unpowered_comparator.png"), 0xff9c9695, false)
        });
        allTemplates.put("minecraft:powered_comparator", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.POWERED_COMPARATOR).setProperty("direction", 0).setProperty("output_lit_bit", (byte) 0).setProperty("output_subtract_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/powered_comparator.png"), 0xffa59594, false)
        });
        allTemplates.put("minecraft:daylight_detector", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DAYLIGHT_DETECTOR).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/daylight_detector.png"), 0xff82745e, false)
        });
        allTemplates.put("minecraft:redstone_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REDSTONE_BLOCK).build(), new TexPathBlockIcon("blocks/redstone_block.png"), 0xffab1b09, false)
        });
        allTemplates.put("minecraft:quartz_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.QUARTZ_ORE).build(), new TexPathBlockIcon("blocks/quartz_ore.png"), 0xffd9d1c8, false)
        });
        allTemplates.put("minecraft:hopper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HOPPER).setProperty("facing_direction", 0).setProperty("toggle_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/hopper.png"), 0xff3e3e3e, false)
        });
        allTemplates.put("minecraft:quartz_block", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.QUARTZ_BLOCK).setProperty("chisel_type", "default").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xffece9e2, false),
                new BlockTemplate("chiseled", new Block.Builder(BlockType.QUARTZ_BLOCK).setProperty("chisel_type", "chiseled").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/quartz_block_chiseled.png"), 0xffe7e4db, false),
                new BlockTemplate("lines", new Block.Builder(BlockType.QUARTZ_BLOCK).setProperty("chisel_type", "lines").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/quartz_block_lines.png"), 0xffe8e5dd, false),
                new BlockTemplate("default", new Block.Builder(BlockType.QUARTZ_BLOCK).setProperty("chisel_type", "smooth").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xffe7e3db, false)
        });
        allTemplates.put("minecraft:quartz_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.QUARTZ_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/quartz_stairs.png"), 0xffece9e2, false)
        });
        allTemplates.put("minecraft:double_wooden_slab", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "oak").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_oak.png"), 0xb4907449, false),
                new BlockTemplate("spruce", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "spruce").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_spruce.png"), 0xff5a3d0d, false),
                new BlockTemplate("birch", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "birch").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_birch.png"), 0xb4dabd8d, false),
                new BlockTemplate("jungle", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "jungle").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_jungle.png"), 0xb4Ba7d5d, false),
                new BlockTemplate("acacia", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "acacia").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_acacia.png"), 0xb4934f39, false),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.DOUBLE_WOODEN_SLAB).setProperty("wood_type", "dark_oak").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/planks_big_oak.png"), 0xb4907449, false)
        });
        allTemplates.put("minecraft:wooden_slab", new BlockTemplate[]{
                new BlockTemplate("oak", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "oak").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_oak.png"), 0xff907449, false),
                new BlockTemplate("spruce", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "spruce").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_spruce.png"), 0xff5a3d0d, false),
                new BlockTemplate("birch", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "birch").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_birch.png"), 0xffdabd8d, false),
                new BlockTemplate("jungle", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "jungle").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_jungle.png"), 0xffBa7d5d, false),
                new BlockTemplate("acacia", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "acacia").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_acacia.png"), 0xff934f39, false),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.WOODEN_SLAB).setProperty("wood_type", "dark_oak").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/wooden_slab_big_oak.png"), 0xff907449, false)
        });
        allTemplates.put("minecraft:stained_hardened_clay", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_white.png"), 0xff836f64, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_orange.png"), 0xff9d5021, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_magenta.png"), 0xff915369, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_light_blue.png"), 0xff706b87, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_yellow.png"), 0xffb5801f, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_lime.png"), 0xff617030, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_pink.png"), 0xff9c4848, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_gray.png"), 0xff392721, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_silver.png"), 0xff81655b, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_cyan.png"), 0xff565959, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_purple.png"), 0xff744555, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_blue.png"), 0xff463857, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_brown.png"), 0xff492e1f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_green.png"), 0xff484f26, false),
                new BlockTemplate("red", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_red.png"), 0xffff382b, false),
                new BlockTemplate("black", new Block.Builder(BlockType.STAINED_HARDENED_CLAY).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/hardened_clay_stained_black.png"), 0xff21120d, false)
        });
        allTemplates.put("minecraft:stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/glass.png"), 0x32141414, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/glass.png"), 0x209d5021, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20915369, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20706b87, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20b5801f, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20617030, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/glass.png"), 0x209c4848, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20392721, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/glass.png"), 0x2081655b, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20565959, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20744555, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20463857, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20492e1f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20484f26, false),
                new BlockTemplate("red", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/glass.png"), 0x20ff382b, false),
                new BlockTemplate("black", new Block.Builder(BlockType.STAINED_GLASS_PANE).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/glass.png"), 0x2021120d, false)
        });
        allTemplates.put("minecraft:leaves2", new BlockTemplate[]{
                new BlockTemplate("acacia", new Block.Builder(BlockType.LEAVES2).setProperty("new_leaf_type", "acacia").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves2_acacia.png"), 0xff2e780c, true),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.LEAVES2).setProperty("new_leaf_type", "dark_oak").setProperty("persistent_bit", (byte) 0).setProperty("update_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/leaves2_big_oak.png"), 0xff878787, true)
        });
        allTemplates.put("minecraft:log2", new BlockTemplate[]{
                new BlockTemplate("acacia", new Block.Builder(BlockType.LOG2).setProperty("new_log_type", "acacia").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log2_acacia.png"), 0xff934f39, false),
                new BlockTemplate("big_oak", new Block.Builder(BlockType.LOG2).setProperty("new_log_type", "dark_oak").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/log2_big_oak.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:acacia_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/acacia_stairs.png"), 0xff934f39, false)
        });
        allTemplates.put("minecraft:dark_oak_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/dark_oak_stairs.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:slime", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SLIME).build(), new TexPathBlockIcon("blocks/slime.png"), 0xc880b672, false)
        });
        allTemplates.put("minecraft:iron_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.IRON_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/iron_trapdoor.png"), 0xb4cccccc, false)
        });
        allTemplates.put("minecraft:prismarine", new BlockTemplate[]{
                new BlockTemplate("rough", new Block.Builder(BlockType.PRISMARINE).setProperty("prismarine_block_type", "default").build(), new TexPathBlockIcon("blocks/prismarine_rough.png"), 0xff79Ad7e, false),
                new BlockTemplate("dark", new Block.Builder(BlockType.PRISMARINE).setProperty("prismarine_block_type", "dark").build(), new TexPathBlockIcon("blocks/prismarine_dark.png"), 0xFF34634e, false),
                new BlockTemplate("bricks", new Block.Builder(BlockType.PRISMARINE).setProperty("prismarine_block_type", "bricks").build(), new TexPathBlockIcon("blocks/prismarine_bricks.png"), 0xff59Ad7e, false)
        });
        allTemplates.put("minecraft:seaLantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SEALANTERN).build(), new TexPathBlockIcon("blocks/seaLantern.png"), 0xffe0eae4, false)
        });
        allTemplates.put("minecraft:hay_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HAY_BLOCK).setProperty("deprecated", 0).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/hay_block.png"), 0xffa3870e, false)
        });
        allTemplates.put("minecraft:carpet", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.CARPET).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/carpet_white.png"), 0xffdddddd, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.CARPET).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/carpet_orange.png"), 0xffdb7d3e, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.CARPET).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/carpet_magenta.png"), 0xffb350bc, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.CARPET).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/carpet_light_blue.png"), 0xff6a8ac9, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.CARPET).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/carpet_yellow.png"), 0xffb1a627, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.CARPET).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/carpet_lime.png"), 0xff41ae38, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.CARPET).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/carpet_pink.png"), 0xffd08499, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.CARPET).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/carpet_gray.png"), 0xff404040, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.CARPET).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/carpet_silver.png"), 0xff9aa1a1, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CARPET).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/carpet_cyan.png"), 0xff2e6e89, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.CARPET).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/carpet_purple.png"), 0xff7e3db5, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.CARPET).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/carpet_blue.png"), 0xff2e388d, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CARPET).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/carpet_brown.png"), 0xff4f321f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.CARPET).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/carpet_green.png"), 0xff35461b, false),
                new BlockTemplate("red", new Block.Builder(BlockType.CARPET).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/carpet_red.png"), 0xff963430, false),
                new BlockTemplate("black", new Block.Builder(BlockType.CARPET).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/carpet_black.png"), 0xff191616, false)
        });
        allTemplates.put("minecraft:hardened_clay", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HARDENED_CLAY).build(), new TexPathBlockIcon("blocks/hardened_clay.png"), 0xff5d3828, false)
        });
        allTemplates.put("minecraft:coal_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.COAL_BLOCK).build(), new TexPathBlockIcon("blocks/coal_block.png"), 0xff111111, false)
        });
        allTemplates.put("minecraft:packed_ice", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PACKED_ICE).build(), new TexPathBlockIcon("blocks/packed_ice.png"), 0xff97b3e4, false)
        });
        allTemplates.put("minecraft:double_plant", new BlockTemplate[]{
                new BlockTemplate("sunflower", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "sunflower").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_sunflower.png"), 0xb4d28219, false),
                new BlockTemplate("syringa", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "syringa").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_syringa.png"), 0xb4dec0e2, false),
                new BlockTemplate("grass", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "grass").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_grass.png"), 0xb4334e2c, false),
                new BlockTemplate("fern", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "fern").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_fern.png"), 0xb43d5d34, false),
                new BlockTemplate("rose", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "rose").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_rose.png"), 0xb4d10609, false),
                new BlockTemplate("paeonia", new Block.Builder(BlockType.DOUBLE_PLANT).setProperty("double_plant_type", "paeonia").setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_plant_paeonia.png"), 0xb4d6c1df, false)
        });
        allTemplates.put("minecraft:banner", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:daylight_detector_inverted", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DAYLIGHT_DETECTOR_INVERTED).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/daylight_detector_inverted.png"), 0xffd8c9b5, false)
        });
        allTemplates.put("minecraft:red_sandstone", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.RED_SANDSTONE).setProperty("sand_stone_type", "default").build(), new TexPathBlockIcon("blocks/red_sandstone_default.png"), 0xffaa561e, false),
                new BlockTemplate("chiseled", new Block.Builder(BlockType.RED_SANDSTONE).setProperty("sand_stone_type", "heiroglyphs").build(), new TexPathBlockIcon("blocks/red_sandstone_chiseled.png"), 0xffa8551e, false),
                new BlockTemplate("smooth", new Block.Builder(BlockType.RED_SANDSTONE).setProperty("sand_stone_type", "cut").build(), new TexPathBlockIcon("blocks/red_sandstone_smooth.png"), 0xffcc5e16, false)
        });
        allTemplates.put("minecraft:red_sandstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.RED_SANDSTONE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/red_sandstone_stairs.png"), 0xffaa561e, false)
        });
        allTemplates.put("minecraft:double_stone_slab2", new BlockTemplate[]{
                new BlockTemplate("red_sandstone", new Block.Builder(BlockType.DOUBLE_STONE_SLAB2).setProperty("stone_slab_type_2", "red_sandstone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab2_red_sandstone.png"), 0xffaa561e, false),
                new BlockTemplate("purpur", new Block.Builder(BlockType.DOUBLE_STONE_SLAB2).setProperty("stone_slab_type_2", "purpur").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/double_stone_slab2_purpur.png"), 0xffa072a0, false)
        });
        allTemplates.put("minecraft:stone_slab2", new BlockTemplate[]{
                new BlockTemplate("red_sandstone", new Block.Builder(BlockType.STONE_SLAB2).setProperty("stone_slab_type_2", "red_sandstone").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab2_red_sandstone.png"), 0xffaa561e, false),
                new BlockTemplate("purpur", new Block.Builder(BlockType.STONE_SLAB2).setProperty("stone_slab_type_2", "purpur").setProperty("top_slot_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/stone_slab2_purpur.png"), 0xffa072a0, false)
        });
        allTemplates.put("minecraft:spruce_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/spruce_fence_gate.png"), 0x8f5a3d0d, false)
        });
        allTemplates.put("minecraft:birch_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/birch_fence_gate.png"), 0x8fdabd8d, false)
        });
        allTemplates.put("minecraft:jungle_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/jungle_fence_gate.png"), 0x8fBa7d5d, false)
        });
        allTemplates.put("minecraft:dark_oak_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/dark_oak_fence_gate.png"), 0x8f2d2213, false)
        });
        allTemplates.put("minecraft:acacia_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_FENCE_GATE).setProperty("direction", 0).setProperty("in_wall_bit", (byte) 0).setProperty("open_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/acacia_fence_gate.png"), 0x8f934f39, false)
        });
        allTemplates.put("minecraft:repeating_command_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 1).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 2).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 3).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 4).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 5).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 1).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 2).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 3).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 4).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 5).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.REPEATING_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false)
        });
        allTemplates.put("minecraft:chain_command_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 1).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 2).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 3).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 4).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 5).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 1).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 2).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 3).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 4).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 5).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CHAIN_COMMAND_BLOCK).setProperty("facing_direction", 0).setProperty("conditional_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/command_block.png"), 0x00000000, false)
        });
        allTemplates.put("minecraft:hard_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_GLASS_PANE).build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false)
        });
        allTemplates.put("minecraft:hard_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false),
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_STAINED_GLASS_PANE).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/glass_pane_top.png"), 0x00000000, false)
        });
        allTemplates.put("minecraft:chemical_heat", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CHEMICAL_HEAT).build(), new TexPathBlockIcon("blocks/fire_0.png"), 0x00000000, false)
        });
        allTemplates.put("minecraft:spruce_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/spruce_door.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:birch_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/birch_door.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:jungle_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/jungle_door.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:acacia_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/acacia_door.png"), 0xff934f39, false)
        });
        allTemplates.put("minecraft:dark_oak_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_DOOR).setProperty("direction", 0).setProperty("door_hinge_bit", (byte) 0).setProperty("open_bit", (byte) 0).setProperty("upper_block_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/dark_oak_door.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:grass_path", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GRASS_PATH).build(), new TexPathBlockIcon("blocks/grass_path.png"), 0x46a0a0a0, false)
        });
        allTemplates.put("minecraft:frame", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.FRAME).setProperty("facing_direction", 5).setProperty("item_frame_map_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/frame.png"), 0xa04f3e4f, false)
        });
        allTemplates.put("minecraft:chorus_flower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CHORUS_FLOWER).setProperty("age", 0).build(), new TexPathBlockIcon("blocks/chorus_flower.png"), 0xa0c3b6c8, false)
        });
        allTemplates.put("minecraft:purpur_block", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.PURPUR_BLOCK).setProperty("chisel_type", "default").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/purpur_block_default.png"), 0xc095c0ff, false),
                new BlockTemplate("chiseled", new Block.Builder(BlockType.PURPUR_BLOCK).setProperty("chisel_type", "chiseled").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/purpur_block_chiseled.png"), 0xc095c0ff, false),
                new BlockTemplate("lines", new Block.Builder(BlockType.PURPUR_BLOCK).setProperty("chisel_type", "lines").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/purpur_block_lines.png"), 0xc095c0ff, false),
                new BlockTemplate("default", new Block.Builder(BlockType.PURPUR_BLOCK).setProperty("chisel_type", "smooth").setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/purpur_block_default.png"), 0xc095c0ff, false)
        });
        allTemplates.put("minecraft:purpur_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PURPUR_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/purpur_stairs.png"), 0xc095c0ff, false)
        });
        allTemplates.put("minecraft:shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("white", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffd030, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffef007f, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5588ff, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff40, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0db60e, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff6076, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff565656, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa6a6a6, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d5656, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff560d56, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d0e56, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff804530, false),
                new BlockTemplate("green", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d560e, false),
                new BlockTemplate("red", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff2020, false),
                new BlockTemplate("black", new Block.Builder(BlockType.SHULKER_BOX).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff000000, false)
        });
        allTemplates.put("minecraft:end_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_BRICKS).build(), new TexPathBlockIcon("blocks/end_bricks.png"), 0xffe7f2af, false)
        });
        allTemplates.put("minecraft:end_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_ROD).setProperty("facing_direction", 0).build(), new TexPathBlockIcon("blocks/end_rod.png"), 0xff6e6e6e, true)
        });
        allTemplates.put("minecraft:end_gateway", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.END_GATEWAY).build(), new TexPathBlockIcon("blocks/end_gateway.png"), 0xff171c27, false)
        });
        allTemplates.put("minecraft:210", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:211", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:212", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:magma", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.MAGMA).build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xffc45a12, false)
        });
        allTemplates.put("minecraft:nether_wart_block", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.NETHER_WART_BLOCK).build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xffbf2030, false)
        });
        allTemplates.put("minecraft:red_nether_brick", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.RED_NETHER_BRICK).build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xff7f1020, false)
        });
        allTemplates.put("minecraft:bone_block", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.BONE_BLOCK).setProperty("deprecated", 0).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/quartz_block_default.png"), 0xffefe5d2, false)
        });
        allTemplates.put("minecraft:purple_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("purple", new Block.Builder(BlockType.PURPLE_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff762d76, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.PURPLE_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff762d76, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.PURPLE_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff762d76, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.PURPLE_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff762d76, false)
        });
        allTemplates.put("minecraft:white_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.WHITE_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("white", new Block.Builder(BlockType.WHITE_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("white", new Block.Builder(BlockType.WHITE_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("white", new Block.Builder(BlockType.WHITE_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false)
        });
        allTemplates.put("minecraft:orange_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("orange", new Block.Builder(BlockType.ORANGE_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8030, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.ORANGE_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8030, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.ORANGE_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8030, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.ORANGE_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8030, false)
        });
        allTemplates.put("minecraft:magenta_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("magenta", new Block.Builder(BlockType.MAGENTA_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff108f, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.MAGENTA_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff108f, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.MAGENTA_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff108f, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.MAGENTA_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff108f, false)
        });
        allTemplates.put("minecraft:light_blue_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("light_blue", new Block.Builder(BlockType.LIGHT_BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff75a8ff, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.LIGHT_BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff75a8ff, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.LIGHT_BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff75a8ff, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.LIGHT_BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff75a8ff, false)
        });
        allTemplates.put("minecraft:yellow_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("yellow", new Block.Builder(BlockType.YELLOW_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff60, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.YELLOW_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff60, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.YELLOW_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff60, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.YELLOW_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff60, false)
        });
        allTemplates.put("minecraft:lime_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("lime", new Block.Builder(BlockType.LIME_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2dd62e, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.LIME_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2dd62e, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.LIME_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2dd62e, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.LIME_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2dd62e, false)
        });
        allTemplates.put("minecraft:pink_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("pink", new Block.Builder(BlockType.PINK_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8096, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.PINK_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8096, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.PINK_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8096, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.PINK_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff8096, false)
        });
        allTemplates.put("minecraft:gray_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("gray", new Block.Builder(BlockType.GRAY_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff767676, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.GRAY_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff767676, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.GRAY_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff767676, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.GRAY_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff767676, false)
        });
        allTemplates.put("minecraft:silver_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("silver", new Block.Builder(BlockType.SILVER_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc6c6c6, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.SILVER_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc6c6c6, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.SILVER_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc6c6c6, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.SILVER_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc6c6c6, false)
        });
        allTemplates.put("minecraft:cyan_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("cyan", new Block.Builder(BlockType.CYAN_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d7676, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CYAN_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d7676, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CYAN_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d7676, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CYAN_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d7676, false)
        });
        allTemplates.put("minecraft:230", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:blue_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("blue", new Block.Builder(BlockType.BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2e76, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2e76, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2e76, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.BLUE_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2e76, false)
        });
        allTemplates.put("minecraft:brown_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("brown", new Block.Builder(BlockType.BROWN_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa06550, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.BROWN_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa06550, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.BROWN_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa06550, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.BROWN_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa06550, false)
        });
        allTemplates.put("minecraft:green_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("green", new Block.Builder(BlockType.GREEN_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d762e, false),
                new BlockTemplate("green", new Block.Builder(BlockType.GREEN_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d762e, false),
                new BlockTemplate("green", new Block.Builder(BlockType.GREEN_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d762e, false),
                new BlockTemplate("green", new Block.Builder(BlockType.GREEN_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d762e, false)
        });
        allTemplates.put("minecraft:red_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("red", new Block.Builder(BlockType.RED_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff3030, false),
                new BlockTemplate("red", new Block.Builder(BlockType.RED_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff3030, false),
                new BlockTemplate("red", new Block.Builder(BlockType.RED_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff3030, false),
                new BlockTemplate("red", new Block.Builder(BlockType.RED_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff3030, false)
        });
        allTemplates.put("minecraft:black_glazed_terracotta", new BlockTemplate[]{
                new BlockTemplate("black", new Block.Builder(BlockType.BLACK_GLAZED_TERRACOTTA).setProperty("facing_direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff050505, false),
                new BlockTemplate("black", new Block.Builder(BlockType.BLACK_GLAZED_TERRACOTTA).setProperty("facing_direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff050505, false),
                new BlockTemplate("black", new Block.Builder(BlockType.BLACK_GLAZED_TERRACOTTA).setProperty("facing_direction", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff050505, false),
                new BlockTemplate("black", new Block.Builder(BlockType.BLACK_GLAZED_TERRACOTTA).setProperty("facing_direction", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff050505, false)
        });
        allTemplates.put("minecraft:concrete", new BlockTemplate[]{
                new BlockTemplate("orange", new Block.Builder(BlockType.CONCRETE).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.CONCRETE).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffd030, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.CONCRETE).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffef007f, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.CONCRETE).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5588ff, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.CONCRETE).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff40, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.CONCRETE).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0db60e, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.CONCRETE).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff6076, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.CONCRETE).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff565656, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.CONCRETE).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa6a6a6, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CONCRETE).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d5656, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.CONCRETE).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff560d56, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.CONCRETE).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d0e56, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CONCRETE).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff804530, false),
                new BlockTemplate("green", new Block.Builder(BlockType.CONCRETE).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d560e, false),
                new BlockTemplate("red", new Block.Builder(BlockType.CONCRETE).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff2020, false),
                new BlockTemplate("black", new Block.Builder(BlockType.CONCRETE).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff000000, false)
        });
        allTemplates.put("minecraft:concretePowder", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffd030, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffef007f, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5588ff, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff40, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0db60e, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff6076, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff565656, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa6a6a6, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d5656, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff560d56, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d0e56, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff804530, false),
                new BlockTemplate("green", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d560e, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff2020, false),
                new BlockTemplate("black", new Block.Builder(BlockType.CONCRETEPOWDER).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff000000, false)
        });
        allTemplates.put("minecraft:chemistry_table", new BlockTemplate[]{
                new BlockTemplate("orange", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "compound_creator").setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "compound_creator").setProperty("direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffd030, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "compound_creator").setProperty("direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffef007f, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "compound_creator").setProperty("direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5588ff, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "material_reducer").setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff40, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "material_reducer").setProperty("direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0db60e, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "material_reducer").setProperty("direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff6076, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "material_reducer").setProperty("direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff565656, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "element_constructor").setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffa6a6a6, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "element_constructor").setProperty("direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d5656, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "element_constructor").setProperty("direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff560d56, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "element_constructor").setProperty("direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d0e56, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "lab_table").setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff804530, false),
                new BlockTemplate("green", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "lab_table").setProperty("direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0d560e, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "lab_table").setProperty("direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff2020, false),
                new BlockTemplate("black", new Block.Builder(BlockType.CHEMISTRY_TABLE).setProperty("chemistry_table_type", "lab_table").setProperty("direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff000000, false)
        });
        allTemplates.put("minecraft:underwater_torch", new BlockTemplate[]{
                new BlockTemplate("orange", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "unknown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffffff, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "west").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffd030, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "east").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffef007f, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "north").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5588ff, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "south").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffffff40, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "top").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff0db60e, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "unknown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffff6076, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.UNDERWATER_TORCH).setProperty("torch_facing_direction", "unknown").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff565656, false)
        });
        allTemplates.put("minecraft:chorus_plant", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CHORUS_PLANT).build(), new TexPathBlockIcon("blocks/chorus_plant.png"), 0xaa3d6e86, false)
        });
        allTemplates.put("minecraft:stained_glass", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/stained_glass_white.png"), 0x50836f64, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/stained_glass_orange.png"), 0x509d5021, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/stained_glass_magenta.png"), 0x50915369, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/stained_glass_light_blue.png"), 0x50706b87, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/stained_glass_yellow.png"), 0x50b5801f, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/stained_glass_lime.png"), 0x50617030, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/stained_glass_pink.png"), 0x509c4848, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/stained_glass_gray.png"), 0x50392721, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/stained_glass_silver.png"), 0x5081655b, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/stained_glass_cyan.png"), 0x50565959, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/stained_glass_purple.png"), 0x50744555, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/stained_glass_blue.png"), 0x50463857, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/stained_glass_brown.png"), 0x50492e1f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/stained_glass_green.png"), 0x50484f26, false),
                new BlockTemplate("red", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/stained_glass_red.png"), 0x50ff382b, false),
                new BlockTemplate("black", new Block.Builder(BlockType.STAINED_GLASS).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/stained_glass_black.png"), 0x5021120d, false)
        });
        allTemplates.put("minecraft:242", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:podzol", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PODZOL).build(), new TexPathBlockIcon("blocks/podzol.png"), 0xff533a1b, true)
        });
        allTemplates.put("minecraft:beetroot", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BEETROOT).setProperty("growth", 0).build(), new TexPathBlockIcon("blocks/beetroot.png"), 0x0901ab10, false)
        });
        allTemplates.put("minecraft:stonecutter", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STONECUTTER).build(), new TexPathBlockIcon("blocks/stonecutter.png"), 0xff515151, false)
        });
        allTemplates.put("minecraft:glowingobsidian", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GLOWINGOBSIDIAN).build(), new TexPathBlockIcon("blocks/glowingobsidian.png"), 0xff17060a, false)
        });
        allTemplates.put("minecraft:netherreactor", new BlockTemplate[]{
                new BlockTemplate("default", new Block.Builder(BlockType.NETHERREACTOR).build(), new TexPathBlockIcon("blocks/netherreactor_default.png"), 0xffd2d200, false),
                new BlockTemplate("active", new Block.Builder(BlockType.NETHERREACTOR).build(), new TexPathBlockIcon("blocks/netherreactor_active.png"), 0xff3d6e86, false),
                new BlockTemplate("cooled", new Block.Builder(BlockType.NETHERREACTOR).build(), new TexPathBlockIcon("blocks/netherreactor_cooled.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:info_update", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.INFO_UPDATE).build(), new TexPathBlockIcon("blocks/info_update.png"), 0xff2f3218, false)
        });
        allTemplates.put("minecraft:info_update2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.INFO_UPDATE2).build(), new TexPathBlockIcon("blocks/info_update2.png"), 0xff2f3218, false)
        });
        allTemplates.put("minecraft:movingBlock", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.MOVINGBLOCK).build(), new TexPathBlockIcon("blocks/movingBlock.png"), 0, false)
        });
        allTemplates.put("minecraft:observer", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 1).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 2).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 3).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 4).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 5).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 1).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 2).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 3).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 4).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 5).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.OBSERVER).setProperty("facing_direction", 0).setProperty("powered_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:structure_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "data").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "save").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "load").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "corner").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "invalid").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "export").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "data").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRUCTURE_BLOCK).setProperty("structure_block_type", "data").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:hard_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.HARD_GLASS).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:hard_stained_glass", new BlockTemplate[]{
                new BlockTemplate("white", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "white").build(), new TexPathBlockIcon("blocks/stained_glass_white.png"), 0x50836f64, false),
                new BlockTemplate("orange", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "orange").build(), new TexPathBlockIcon("blocks/stained_glass_orange.png"), 0x509d5021, false),
                new BlockTemplate("magenta", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "magenta").build(), new TexPathBlockIcon("blocks/stained_glass_magenta.png"), 0x50915369, false),
                new BlockTemplate("light_blue", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "light_blue").build(), new TexPathBlockIcon("blocks/stained_glass_light_blue.png"), 0x50706b87, false),
                new BlockTemplate("yellow", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "yellow").build(), new TexPathBlockIcon("blocks/stained_glass_yellow.png"), 0x50b5801f, false),
                new BlockTemplate("lime", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "lime").build(), new TexPathBlockIcon("blocks/stained_glass_lime.png"), 0x50617030, false),
                new BlockTemplate("pink", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "pink").build(), new TexPathBlockIcon("blocks/stained_glass_pink.png"), 0x509c4848, false),
                new BlockTemplate("gray", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "gray").build(), new TexPathBlockIcon("blocks/stained_glass_gray.png"), 0x50392721, false),
                new BlockTemplate("silver", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "silver").build(), new TexPathBlockIcon("blocks/stained_glass_silver.png"), 0x5081655b, false),
                new BlockTemplate("cyan", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "cyan").build(), new TexPathBlockIcon("blocks/stained_glass_cyan.png"), 0x50565959, false),
                new BlockTemplate("purple", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "purple").build(), new TexPathBlockIcon("blocks/stained_glass_purple.png"), 0x50744555, false),
                new BlockTemplate("blue", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "blue").build(), new TexPathBlockIcon("blocks/stained_glass_blue.png"), 0x50463857, false),
                new BlockTemplate("brown", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "brown").build(), new TexPathBlockIcon("blocks/stained_glass_brown.png"), 0x50492e1f, false),
                new BlockTemplate("green", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "green").build(), new TexPathBlockIcon("blocks/stained_glass_green.png"), 0x50484f26, false),
                new BlockTemplate("red", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "red").build(), new TexPathBlockIcon("blocks/stained_glass_red.png"), 0x50ff382b, false),
                new BlockTemplate("black", new Block.Builder(BlockType.HARD_STAINED_GLASS).setProperty("color", "black").build(), new TexPathBlockIcon("blocks/stained_glass_black.png"), 0x5021120d, false)
        });
        allTemplates.put("minecraft:reserved6", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.RESERVED6).build(), new TexPathBlockIcon("blocks/reserved6.png"), 0xff19171a, false)
        });
        allTemplates.put("minecraft:256", new BlockTemplate[]{

        });
        allTemplates.put("minecraft:prismarine_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xA9498d6e, false)
        });
        allTemplates.put("minecraft:dark_prismarine_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_PRISMARINE_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04635e, false)
        });
        allTemplates.put("minecraft:prismarine_bricks_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 2).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.PRISMARINE_BRICKS_STAIRS).setProperty("weirdo_direction", 3).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff097d6e, false)
        });
        allTemplates.put("minecraft:stripped_spruce_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_SPRUCE_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_SPRUCE_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_SPRUCE_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_SPRUCE_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:stripped_birch_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_BIRCH_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_BIRCH_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_BIRCH_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_BIRCH_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:stripped_jungle_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_JUNGLE_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_JUNGLE_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_JUNGLE_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_JUNGLE_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:stripped_acacia_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_ACACIA_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_ACACIA_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_ACACIA_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_ACACIA_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false)
        });
        allTemplates.put("minecraft:stripped_dark_oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_DARK_OAK_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_DARK_OAK_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_DARK_OAK_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_DARK_OAK_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:stripped_oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_OAK_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff9a7d4d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_OAK_LOG).setProperty("pillar_axis", "x").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff9a7d4d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_OAK_LOG).setProperty("pillar_axis", "z").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff9a7d4d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.STRIPPED_OAK_LOG).setProperty("pillar_axis", "y").build(), new TexPathBlockIcon("blocks/observer.png"), 0xff9a7d4d, false)
        });
        allTemplates.put("minecraft:blue_ice", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BLUE_ICE).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff7dbeF6, false)
        });
        allTemplates.put("minecraft:seagrass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SEAGRASS).setProperty("sea_grass_type", "default").build(), new TexPathBlockIcon("blocks/observer.png"), 0x4e787878, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEAGRASS).setProperty("sea_grass_type", "double_top").build(), new TexPathBlockIcon("blocks/observer.png"), 0x4e787878, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEAGRASS).setProperty("sea_grass_type", "double_bot").build(), new TexPathBlockIcon("blocks/observer.png"), 0x4e787878, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEAGRASS).setProperty("sea_grass_type", "default").build(), new TexPathBlockIcon("blocks/observer.png"), 0x4e787878, false)
        });
        allTemplates.put("minecraft:coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "pink").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "purple").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "red").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "yellow").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "pink").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "purple").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "red").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "yellow").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "pink").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "purple").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "red").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "yellow").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "pink").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "purple").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "red").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "yellow").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_BLOCK).setProperty("coral_color", "blue").setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "pink").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "yellow").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "pink").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "purple").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "red").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "yellow").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:coral_fan_dead", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "pink").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "purple").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "red").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "yellow").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "pink").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "purple").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "red").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "yellow").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_DEAD).setProperty("coral_color", "blue").setProperty("coral_fan_direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xFFC8C8C8, false)
        });
        allTemplates.put("minecraft:coral_fan_hang", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:coral_fan_hang2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG2).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:coral_fan_hang3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 0).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CORAL_FAN_HANG3).setProperty("coral_hang_type_bit", (byte) 1).setProperty("coral_direction", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff3d6e86, false)
        });
        allTemplates.put("minecraft:kelp", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.KELP).setProperty("kelp_age", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff04833e, false)
        });
        allTemplates.put("minecraft:dried_kelp_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DRIED_KELP_BLOCK).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff044b4b, false)
        });
        allTemplates.put("minecraft:acacia_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0x5f934f39, false)
        });
        allTemplates.put("minecraft:birch_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:dark_oak_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:jungle_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:spruce_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 1).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 2).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 3).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 4).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 5).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_BUTTON).setProperty("facing_direction", 0).setProperty("button_pressed_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:acacia_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false)
        });
        allTemplates.put("minecraft:birch_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:dark_oak_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:jungle_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:spruce_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 0).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 0).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 1).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 2).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_TRAPDOOR).setProperty("direction", 3).setProperty("open_bit", (byte) 1).setProperty("upside_down_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:acacia_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false),
                new BlockTemplate(null, new Block.Builder(BlockType.ACACIA_PRESSURE_PLATE).setProperty("redstone_signal", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff934f39, false)
        });
        allTemplates.put("minecraft:birch_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.BIRCH_PRESSURE_PLATE).setProperty("redstone_signal", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffdabd8d, false)
        });
        allTemplates.put("minecraft:dark_oak_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false),
                new BlockTemplate(null, new Block.Builder(BlockType.DARK_OAK_PRESSURE_PLATE).setProperty("redstone_signal", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff2d2213, false)
        });
        allTemplates.put("minecraft:jungle_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.JUNGLE_PRESSURE_PLATE).setProperty("redstone_signal", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffBa7d5d, false)
        });
        allTemplates.put("minecraft:spruce_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 4).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 5).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 6).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 7).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 8).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 9).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 10).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 11).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 12).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 13).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 14).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SPRUCE_PRESSURE_PLATE).setProperty("redstone_signal", 15).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff5a3d0d, false)
        });
        allTemplates.put("minecraft:carved_pumpkin", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.CARVED_PUMPKIN).setProperty("direction", 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc07615, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CARVED_PUMPKIN).setProperty("direction", 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc07615, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CARVED_PUMPKIN).setProperty("direction", 2).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc07615, false),
                new BlockTemplate(null, new Block.Builder(BlockType.CARVED_PUMPKIN).setProperty("direction", 3).build(), new TexPathBlockIcon("blocks/observer.png"), 0xffc07615, false)
        });
        allTemplates.put("minecraft:sea_pickle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 0).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 1).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 2).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 3).setProperty("dead_bit", (byte) 0).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 0).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 1).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 2).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false),
                new BlockTemplate(null, new Block.Builder(BlockType.SEA_PICKLE).setProperty("cluster_count", 3).setProperty("dead_bit", (byte) 1).build(), new TexPathBlockIcon("blocks/observer.png"), 0xff10C38e, false)
        });
    }

    // BEGIN GENERATED BLOCK TEMPLATES
    private static void initGenerated0() {
        allTemplates.put("minecraft:acacia_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_FENCE).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_LEAVES).build(), new TexPathBlockIcon("blocks/acacia_leaves.png"), 0xff959494, true)
        });
        allTemplates.put("minecraft:acacia_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_LOG).build(), new TexPathBlockIcon("blocks/acacia_log.png"), 0xff676056, false)
        });
        allTemplates.put("minecraft:acacia_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_PLANKS).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_SAPLING).build(), new TexPathBlockIcon("blocks/acacia_sapling.png"), 0xff767517, false)
        });
        allTemplates.put("minecraft:acacia_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_SHELF).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_SLAB).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_WALL_SIGN).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:acacia_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ACACIA_WOOD).build(), new TexPathBlockIcon("blocks/acacia_planks.png"), 0xffa85a32, false)
        });
        allTemplates.put("minecraft:allium", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ALLIUM).build(), new TexPathBlockIcon("blocks/allium.png"), 0xff9e89b7, false)
        });
        allTemplates.put("minecraft:allow", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ALLOW).build(), new TexPathBlockIcon("blocks/allow.png"), 0xff44c444, false)
        });
        allTemplates.put("minecraft:amethyst_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AMETHYST_BLOCK).build(), new TexPathBlockIcon("blocks/amethyst_block.png"), 0xff8561bf, false)
        });
        allTemplates.put("minecraft:amethyst_cluster", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AMETHYST_CLUSTER).build(), new TexPathBlockIcon("blocks/amethyst_cluster.png"), 0xffa37ecf, false)
        });
        allTemplates.put("minecraft:ancient_debris", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANCIENT_DEBRIS).build(), new TexPathBlockIcon("blocks/ancient_debris_top.png"), 0xff5e423a, false)
        });
        allTemplates.put("minecraft:andesite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANDESITE).build(), new TexPathBlockIcon("blocks/andesite.png"), 0xff888888, false)
        });
        allTemplates.put("minecraft:andesite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANDESITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/andesite.png"), 0xff888888, false)
        });
        allTemplates.put("minecraft:andesite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANDESITE_SLAB).build(), new TexPathBlockIcon("blocks/andesite.png"), 0xff888888, false)
        });
        allTemplates.put("minecraft:andesite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANDESITE_STAIRS).build(), new TexPathBlockIcon("blocks/andesite.png"), 0xff888888, false)
        });
        allTemplates.put("minecraft:andesite_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ANDESITE_WALL).build(), new TexPathBlockIcon("blocks/andesite.png"), 0xff888888, false)
        });
        allTemplates.put("minecraft:azalea", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AZALEA).build(), new TexPathBlockIcon("blocks/azalea_top.png"), 0xff657c2f, false)
        });
        allTemplates.put("minecraft:azalea_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AZALEA_LEAVES).build(), new TexPathBlockIcon("blocks/azalea_leaves.png"), 0xff5a722c, true)
        });
        allTemplates.put("minecraft:azalea_leaves_flowered", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AZALEA_LEAVES_FLOWERED).build(), new TexPathBlockIcon("blocks/flowering_azalea_leaves.png"), 0xff636f3c, true)
        });
        allTemplates.put("minecraft:azure_bluet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_AZURE_BLUET).build(), new TexPathBlockIcon("blocks/azure_bluet.png"), 0xffa9cc7f, false)
        });
        allTemplates.put("minecraft:bamboo", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_BLOCK).build(), new TexPathBlockIcon("blocks/bamboo_block.png"), 0xff7f9039, false)
        });
        allTemplates.put("minecraft:bamboo_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_BUTTON).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_DOOR).build(), new TexPathBlockIcon("blocks/bamboo_door_top.png"), 0xffbfab51, false)
        });
        allTemplates.put("minecraft:bamboo_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_FENCE).build(), new TexPathBlockIcon("blocks/bamboo_fence.png"), 0xffceba59, false)
        });
        allTemplates.put("minecraft:bamboo_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_FENCE_GATE).build(), new TexPathBlockIcon("blocks/bamboo_fence_gate.png"), 0xffceb956, false)
        });
        allTemplates.put("minecraft:bamboo_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_mosaic", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_MOSAIC).build(), new TexPathBlockIcon("blocks/bamboo_mosaic.png"), 0xffbeaa4e, false)
        });
        allTemplates.put("minecraft:bamboo_mosaic_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_MOSAIC_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/bamboo_mosaic.png"), 0xffbeaa4e, false)
        });
        allTemplates.put("minecraft:bamboo_mosaic_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_MOSAIC_SLAB).build(), new TexPathBlockIcon("blocks/bamboo_mosaic.png"), 0xffbeaa4e, false)
        });
        allTemplates.put("minecraft:bamboo_mosaic_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_MOSAIC_STAIRS).build(), new TexPathBlockIcon("blocks/bamboo_mosaic.png"), 0xffbeaa4e, false)
        });
        allTemplates.put("minecraft:bamboo_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_PLANKS).build(), new TexPathBlockIcon("blocks/bamboo_planks.png"), 0xffc1ad50, false)
        });
        allTemplates.put("minecraft:bamboo_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_SAPLING).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_SHELF).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_SLAB).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_STAIRS).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:bamboo_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_TRAPDOOR).build(), new TexPathBlockIcon("blocks/bamboo_trapdoor.png"), 0xffc6b355, false)
        });
        allTemplates.put("minecraft:bamboo_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BAMBOO_WALL_SIGN).build(), new TexPathBlockIcon("blocks/bamboo_stage0.png"), 0xff5c5923, false)
        });
        allTemplates.put("minecraft:barrel", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BARREL).build(), new TexPathBlockIcon("blocks/barrel_top.png"), 0xff86643a, false)
        });
        allTemplates.put("minecraft:barrier", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BARRIER).build(), new TexPathBlockIcon("blocks/barrier.png"), 0xffe03434, false)
        });
        allTemplates.put("minecraft:basalt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BASALT).build(), new TexPathBlockIcon("blocks/basalt_top.png"), 0xff505156, false)
        });
        allTemplates.put("minecraft:bee_nest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BEE_NEST).build(), new TexPathBlockIcon("blocks/bee_nest_top.png"), 0xffcaa04a, false)
        });
        allTemplates.put("minecraft:beehive", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BEEHIVE).build(), new TexPathBlockIcon("blocks/beehive_side.png"), 0xff9d7e4b, false)
        });
        allTemplates.put("minecraft:bell", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BELL).build(), new TexPathBlockIcon("blocks/bell_top.png"), 0xfffdeb6e, false)
        });
        allTemplates.put("minecraft:big_dripleaf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIG_DRIPLEAF).build(), new TexPathBlockIcon("blocks/big_dripleaf_top.png"), 0xff6f8d33, false)
        });
        allTemplates.put("minecraft:birch_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_FENCE).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_LEAVES).build(), new TexPathBlockIcon("blocks/birch_leaves.png"), 0xff828182, true)
        });
        allTemplates.put("minecraft:birch_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_LOG).build(), new TexPathBlockIcon("blocks/birch_log.png"), 0xffd8d7d2, false)
        });
        allTemplates.put("minecraft:birch_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_PLANKS).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_SAPLING).build(), new TexPathBlockIcon("blocks/birch_sapling.png"), 0xff7fa04f, false)
        });
        allTemplates.put("minecraft:birch_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_SHELF).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_SLAB).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_WALL_SIGN).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:birch_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BIRCH_WOOD).build(), new TexPathBlockIcon("blocks/birch_planks.png"), 0xffc0af79, false)
        });
        allTemplates.put("minecraft:black_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_CANDLE).build(), new TexPathBlockIcon("blocks/black_candle.png"), 0xff262439, false)
        });
        allTemplates.put("minecraft:black_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/black_candle.png"), 0xff262439, false)
        });
        allTemplates.put("minecraft:black_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_CARPET).build(), new TexPathBlockIcon("blocks/black_wool.png"), 0xff141519, false)
        });
        allTemplates.put("minecraft:black_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_CONCRETE).build(), new TexPathBlockIcon("blocks/black_concrete.png"), 0xff080a0f, false)
        });
        allTemplates.put("minecraft:black_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/black_concrete_powder.png"), 0xff191a1f, false)
        });
        allTemplates.put("minecraft:black_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/black_shulker_box.png"), 0xff19191d, false)
        });
        allTemplates.put("minecraft:black_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/black_stained_glass.png"), 0x60191919, false)
        });
        allTemplates.put("minecraft:black_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/black_stained_glass_pane_top.png"), 0x60181818, false)
        });
        allTemplates.put("minecraft:black_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_TERRACOTTA).build(), new TexPathBlockIcon("blocks/black_terracotta.png"), 0xff251610, false)
        });
        allTemplates.put("minecraft:black_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACK_WOOL).build(), new TexPathBlockIcon("blocks/black_wool.png"), 0xff141519, false)
        });
        allTemplates.put("minecraft:blackstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACKSTONE).build(), new TexPathBlockIcon("blocks/blackstone.png"), 0xff2a2328, false)
        });
        allTemplates.put("minecraft:blackstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACKSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/blackstone.png"), 0xff2a2328, false)
        });
        allTemplates.put("minecraft:blackstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACKSTONE_SLAB).build(), new TexPathBlockIcon("blocks/blackstone.png"), 0xff2a2328, false)
        });
        allTemplates.put("minecraft:blackstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACKSTONE_STAIRS).build(), new TexPathBlockIcon("blocks/blackstone.png"), 0xff2a2328, false)
        });
        allTemplates.put("minecraft:blackstone_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLACKSTONE_WALL).build(), new TexPathBlockIcon("blocks/blackstone.png"), 0xff2a2328, false)
        });
        allTemplates.put("minecraft:blast_furnace", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLAST_FURNACE).build(), new TexPathBlockIcon("blocks/blast_furnace_top.png"), 0xff505051, false)
        });
        allTemplates.put("minecraft:blue_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_CANDLE).build(), new TexPathBlockIcon("blocks/blue_candle.png"), 0xff394ca1, false)
        });
        allTemplates.put("minecraft:blue_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/blue_candle.png"), 0xff394ca1, false)
        });
        allTemplates.put("minecraft:blue_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_CARPET).build(), new TexPathBlockIcon("blocks/blue_wool.png"), 0xff35399d, false)
        });
        allTemplates.put("minecraft:blue_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_CONCRETE).build(), new TexPathBlockIcon("blocks/blue_concrete.png"), 0xff2c2e8f, false)
        });
        allTemplates.put("minecraft:blue_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/blue_concrete_powder.png"), 0xff4649a6, false)
        });
        allTemplates.put("minecraft:blue_orchid", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_ORCHID).build(), new TexPathBlockIcon("blocks/blue_orchid.png"), 0xff2fa2a8, false)
        });
        allTemplates.put("minecraft:blue_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/blue_shulker_box.png"), 0xff2b2d8c, false)
        });
        allTemplates.put("minecraft:blue_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/blue_stained_glass.png"), 0x60334cb2, false)
        });
        allTemplates.put("minecraft:blue_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/blue_stained_glass_pane_top.png"), 0x603049ab, false)
        });
        allTemplates.put("minecraft:blue_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_TERRACOTTA).build(), new TexPathBlockIcon("blocks/blue_terracotta.png"), 0xff4a3b5b, false)
        });
        allTemplates.put("minecraft:blue_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BLUE_WOOL).build(), new TexPathBlockIcon("blocks/blue_wool.png"), 0xff35399d, false)
        });
        allTemplates.put("minecraft:border_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BORDER_BLOCK).build(), new TexPathBlockIcon("blocks/border.png"), 0xffb5392f, false)
        });
        allTemplates.put("minecraft:brain_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRAIN_CORAL).build(), new TexPathBlockIcon("blocks/brain_coral.png"), 0xffc55498, false)
        });
        allTemplates.put("minecraft:brain_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRAIN_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/brain_coral_block.png"), 0xffcf5b9f, false)
        });
        allTemplates.put("minecraft:brain_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRAIN_CORAL_FAN).build(), new TexPathBlockIcon("blocks/brain_coral_fan.png"), 0xffca5499, false)
        });
        allTemplates.put("minecraft:brain_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRAIN_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/brain_coral_fan.png"), 0xffca5499, false)
        });
        allTemplates.put("minecraft:brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/brick.png"), 0xff926356, false)
        });
        allTemplates.put("minecraft:brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/brick.png"), 0xff926356, false)
        });
        allTemplates.put("minecraft:brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BRICK_WALL).build(), new TexPathBlockIcon("blocks/brick.png"), 0xff926356, false)
        });
        allTemplates.put("minecraft:brown_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_CANDLE).build(), new TexPathBlockIcon("blocks/brown_candle.png"), 0xff6f4629, false)
        });
        allTemplates.put("minecraft:brown_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/brown_candle.png"), 0xff6f4629, false)
        });
        allTemplates.put("minecraft:brown_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_CARPET).build(), new TexPathBlockIcon("blocks/brown_wool.png"), 0xff724728, false)
        });
        allTemplates.put("minecraft:brown_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_CONCRETE).build(), new TexPathBlockIcon("blocks/brown_concrete.png"), 0xff603b1f, false)
        });
        allTemplates.put("minecraft:brown_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/brown_concrete_powder.png"), 0xff7d5435, false)
        });
        allTemplates.put("minecraft:brown_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/brown_shulker_box.png"), 0xff6a4223, false)
        });
        allTemplates.put("minecraft:brown_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/brown_stained_glass.png"), 0x60664c33, false)
        });
        allTemplates.put("minecraft:brown_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/brown_stained_glass_pane_top.png"), 0x60614930, false)
        });
        allTemplates.put("minecraft:brown_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_TERRACOTTA).build(), new TexPathBlockIcon("blocks/brown_terracotta.png"), 0xff4d3323, false)
        });
        allTemplates.put("minecraft:brown_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BROWN_WOOL).build(), new TexPathBlockIcon("blocks/brown_wool.png"), 0xff724728, false)
        });
        allTemplates.put("minecraft:bubble_column", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUBBLE_COLUMN).build(), new TexPathBlockIcon("blocks/water_still.png"), 0xff7287fd, false)
        });
        allTemplates.put("minecraft:bubble_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUBBLE_CORAL).build(), new TexPathBlockIcon("blocks/bubble_coral.png"), 0xffa1179f, false)
        });
        allTemplates.put("minecraft:bubble_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUBBLE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/bubble_coral_block.png"), 0xffa51aa2, false)
        });
        allTemplates.put("minecraft:bubble_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUBBLE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/bubble_coral_fan.png"), 0xffa0209f, false)
        });
        allTemplates.put("minecraft:bubble_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUBBLE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/bubble_coral_fan.png"), 0xffa0209f, false)
        });
        allTemplates.put("minecraft:budding_amethyst", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUDDING_AMETHYST).build(), new TexPathBlockIcon("blocks/budding_amethyst.png"), 0xff8460ba, false)
        });
        allTemplates.put("minecraft:bush", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_BUSH).build(), new TexPathBlockIcon("blocks/bush.png"), 0xff777877, false)
        });
        allTemplates.put("minecraft:cactus_flower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CACTUS_FLOWER).build(), new TexPathBlockIcon("blocks/cactus_flower.png"), 0xffd17887, false)
        });
        allTemplates.put("minecraft:calcite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CALCITE).build(), new TexPathBlockIcon("blocks/calcite.png"), 0xffdfe0dc, false)
        });
        allTemplates.put("minecraft:calibrated_sculk_sensor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CALIBRATED_SCULK_SENSOR).build(), new TexPathBlockIcon("blocks/calibrated_sculk_sensor_top.png"), 0xff1b4f64, false)
        });
        allTemplates.put("minecraft:camera", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CAMERA).build(), new TexPathBlockIcon("blocks/camera_top.png"), 0xff363636, false)
        });
        allTemplates.put("minecraft:campfire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CAMPFIRE).build(), new TexPathBlockIcon("blocks/campfire_log.png"), 0xff4f4a43, false)
        });
        allTemplates.put("minecraft:candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CANDLE).build(), new TexPathBlockIcon("blocks/candle.png"), 0xffe8c899, false)
        });
        allTemplates.put("minecraft:candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/candle.png"), 0xffe8c899, false)
        });
        allTemplates.put("minecraft:cartography_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CARTOGRAPHY_TABLE).build(), new TexPathBlockIcon("blocks/cartography_table_top.png"), 0xff675743, false)
        });
        allTemplates.put("minecraft:cave_vines", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CAVE_VINES).build(), new TexPathBlockIcon("blocks/cave_vines.png"), 0xff5a6d28, false)
        });
        allTemplates.put("minecraft:cave_vines_body_with_berries", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CAVE_VINES_BODY_WITH_BERRIES).build(), new TexPathBlockIcon("blocks/cave_vines_lit.png"), 0xff697029, false)
        });
        allTemplates.put("minecraft:cave_vines_head_with_berries", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CAVE_VINES_HEAD_WITH_BERRIES).build(), new TexPathBlockIcon("blocks/cave_vines_lit.png"), 0xff697029, false)
        });
        allTemplates.put("minecraft:chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHAIN).build(), new TexPathBlockIcon("blocks/chain.png"), 0xff33394a, false)
        });
        allTemplates.put("minecraft:chalkboard", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHALKBOARD).build(), new TexPathBlockIcon("blocks/black_concrete.png"), 0xff080a0f, false)
        });
        allTemplates.put("minecraft:cherry_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_BUTTON).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_DOOR).build(), new TexPathBlockIcon("blocks/cherry_door_top.png"), 0xffdfaaa4, false)
        });
        allTemplates.put("minecraft:cherry_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_FENCE).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_FENCE_GATE).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_LEAVES).build(), new TexPathBlockIcon("blocks/cherry_leaves.png"), 0xffe5acc2, true)
        });
        allTemplates.put("minecraft:cherry_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_LOG).build(), new TexPathBlockIcon("blocks/cherry_log.png"), 0xff36212c, false)
        });
        allTemplates.put("minecraft:cherry_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_PLANKS).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_SAPLING).build(), new TexPathBlockIcon("blocks/cherry_sapling.png"), 0xffa4758f, false)
        });
        allTemplates.put("minecraft:cherry_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_SHELF).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_SLAB).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_STAIRS).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_TRAPDOOR).build(), new TexPathBlockIcon("blocks/cherry_trapdoor.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_WALL_SIGN).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:cherry_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHERRY_WOOD).build(), new TexPathBlockIcon("blocks/cherry_planks.png"), 0xffe2b2ac, false)
        });
        allTemplates.put("minecraft:chipped_anvil", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHIPPED_ANVIL).build(), new TexPathBlockIcon("blocks/chipped_anvil_top.png"), 0xff484848, false)
        });
    }
    private static void initGenerated1() {
        allTemplates.put("minecraft:chiseled_bookshelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_BOOKSHELF).build(), new TexPathBlockIcon("blocks/chiseled_bookshelf_top.png"), 0xffb29058, false)
        });
        allTemplates.put("minecraft:chiseled_cinnabar", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_CINNABAR).build(), new TexPathBlockIcon("blocks/chiseled_cinnabar.png"), 0xff711d1d, false)
        });
        allTemplates.put("minecraft:chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/chiseled_copper.png"), 0xffb86449, false)
        });
        allTemplates.put("minecraft:chiseled_deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_DEEPSLATE).build(), new TexPathBlockIcon("blocks/chiseled_deepslate.png"), 0xff363636, false)
        });
        allTemplates.put("minecraft:chiseled_nether_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_NETHER_BRICKS).build(), new TexPathBlockIcon("blocks/chiseled_nether_bricks.png"), 0xff2f171c, false)
        });
        allTemplates.put("minecraft:chiseled_polished_blackstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_POLISHED_BLACKSTONE).build(), new TexPathBlockIcon("blocks/chiseled_polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:chiseled_quartz_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_QUARTZ_BLOCK).build(), new TexPathBlockIcon("blocks/chiseled_quartz_block.png"), 0xffe7e2da, false)
        });
        allTemplates.put("minecraft:chiseled_red_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_RED_SANDSTONE).build(), new TexPathBlockIcon("blocks/chiseled_red_sandstone.png"), 0xffb7601b, false)
        });
        allTemplates.put("minecraft:chiseled_resin_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_RESIN_BRICKS).build(), new TexPathBlockIcon("blocks/chiseled_resin_bricks.png"), 0xffc85418, false)
        });
        allTemplates.put("minecraft:chiseled_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_SANDSTONE).build(), new TexPathBlockIcon("blocks/chiseled_sandstone.png"), 0xffd8ca9b, false)
        });
        allTemplates.put("minecraft:chiseled_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/chiseled_stone_bricks.png"), 0xff777677, false)
        });
        allTemplates.put("minecraft:chiseled_sulfur", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_SULFUR).build(), new TexPathBlockIcon("blocks/chiseled_sulfur.png"), 0xffb9a53c, false)
        });
        allTemplates.put("minecraft:chiseled_tuff", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_TUFF).build(), new TexPathBlockIcon("blocks/chiseled_tuff.png"), 0xff595e56, false)
        });
        allTemplates.put("minecraft:chiseled_tuff_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CHISELED_TUFF_BRICKS).build(), new TexPathBlockIcon("blocks/chiseled_tuff_bricks.png"), 0xff62675f, false)
        });
        allTemplates.put("minecraft:cinnabar", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR).build(), new TexPathBlockIcon("blocks/cinnabar.png"), 0xff9b2f2f, false)
        });
        allTemplates.put("minecraft:cinnabar_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cinnabar_bricks.png"), 0xff7c1b1b, false)
        });
        allTemplates.put("minecraft:cinnabar_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/cinnabar_bricks.png"), 0xff7c1b1b, false)
        });
        allTemplates.put("minecraft:cinnabar_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/cinnabar_bricks.png"), 0xff7c1b1b, false)
        });
        allTemplates.put("minecraft:cinnabar_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_BRICK_WALL).build(), new TexPathBlockIcon("blocks/cinnabar_bricks.png"), 0xff7c1b1b, false)
        });
        allTemplates.put("minecraft:cinnabar_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_BRICKS).build(), new TexPathBlockIcon("blocks/cinnabar_bricks.png"), 0xff7c1b1b, false)
        });
        allTemplates.put("minecraft:cinnabar_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cinnabar.png"), 0xff9b2f2f, false)
        });
        allTemplates.put("minecraft:cinnabar_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_SLAB).build(), new TexPathBlockIcon("blocks/cinnabar.png"), 0xff9b2f2f, false)
        });
        allTemplates.put("minecraft:cinnabar_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_STAIRS).build(), new TexPathBlockIcon("blocks/cinnabar.png"), 0xff9b2f2f, false)
        });
        allTemplates.put("minecraft:cinnabar_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CINNABAR_WALL).build(), new TexPathBlockIcon("blocks/cinnabar.png"), 0xff9b2f2f, false)
        });
        allTemplates.put("minecraft:client_request_placeholder_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CLIENT_REQUEST_PLACEHOLDER_BLOCK).build(), new TexPathBlockIcon("blocks/client_request_placeholder_block.png"), 0xff9050c0, false)
        });
        allTemplates.put("minecraft:closed_eyeblossom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CLOSED_EYEBLOSSOM).build(), new TexPathBlockIcon("blocks/closed_eyeblossom.png"), 0xff6c6265, false)
        });
        allTemplates.put("minecraft:coarse_dirt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COARSE_DIRT).build(), new TexPathBlockIcon("blocks/coarse_dirt.png"), 0xff77553b, false)
        });
        allTemplates.put("minecraft:cobbled_deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLED_DEEPSLATE).build(), new TexPathBlockIcon("blocks/cobbled_deepslate.png"), 0xff4d4d50, false)
        });
        allTemplates.put("minecraft:cobbled_deepslate_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLED_DEEPSLATE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cobbled_deepslate.png"), 0xff4d4d50, false)
        });
        allTemplates.put("minecraft:cobbled_deepslate_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLED_DEEPSLATE_SLAB).build(), new TexPathBlockIcon("blocks/cobbled_deepslate.png"), 0xff4d4d50, false)
        });
        allTemplates.put("minecraft:cobbled_deepslate_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLED_DEEPSLATE_STAIRS).build(), new TexPathBlockIcon("blocks/cobbled_deepslate.png"), 0xff4d4d50, false)
        });
        allTemplates.put("minecraft:cobbled_deepslate_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLED_DEEPSLATE_WALL).build(), new TexPathBlockIcon("blocks/cobbled_deepslate.png"), 0xff4d4d50, false)
        });
        allTemplates.put("minecraft:cobblestone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLESTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cobblestone.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:cobblestone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COBBLESTONE_SLAB).build(), new TexPathBlockIcon("blocks/cobblestone.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:colored_torch_blue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COLORED_TORCH_BLUE).build(), new TexPathBlockIcon("blocks/soul_torch.png"), 0xff6d7359, false)
        });
        allTemplates.put("minecraft:colored_torch_green", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COLORED_TORCH_GREEN).build(), new TexPathBlockIcon("blocks/torch.png"), 0xff8a713f, false)
        });
        allTemplates.put("minecraft:colored_torch_purple", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COLORED_TORCH_PURPLE).build(), new TexPathBlockIcon("blocks/torch.png"), 0xff8a713f, false)
        });
        allTemplates.put("minecraft:colored_torch_red", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COLORED_TORCH_RED).build(), new TexPathBlockIcon("blocks/redstone_torch.png"), 0xffab4f2c, false)
        });
        allTemplates.put("minecraft:command_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COMMAND_BLOCK).build(), new TexPathBlockIcon("blocks/command_block.png"), 0xffb2896f, false)
        });
        allTemplates.put("minecraft:composter", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COMPOSTER).build(), new TexPathBlockIcon("blocks/composter_top.png"), 0xff986233, false)
        });
        allTemplates.put("minecraft:compound_creator", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COMPOUND_CREATOR).build(), new TexPathBlockIcon("blocks/brewing_stand.png"), 0xff7c6751, false)
        });
        allTemplates.put("minecraft:concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/white_concrete_powder.png"), 0xffe1e3e3, false)
        });
        allTemplates.put("minecraft:conduit", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CONDUIT).build(), new TexPathBlockIcon("blocks/conduit.png"), 0xff9f8b71, false)
        });
        allTemplates.put("minecraft:copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_BARS).build(), new TexPathBlockIcon("blocks/copper_bars.png"), 0xff9b5037, false)
        });
        allTemplates.put("minecraft:copper_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_BLOCK).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_BULB).build(), new TexPathBlockIcon("blocks/copper_bulb.png"), 0xff9c5639, false)
        });
        allTemplates.put("minecraft:copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/copper_chain.png"), 0xff974f36, false)
        });
        allTemplates.put("minecraft:copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/copper_door_top.png"), 0xffc06d52, false)
        });
        allTemplates.put("minecraft:copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/copper_grate.png"), 0xffbf6b4f, false)
        });
        allTemplates.put("minecraft:copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/copper_lantern.png"), 0xff9e6c4b, false)
        });
        allTemplates.put("minecraft:copper_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_ORE).build(), new TexPathBlockIcon("blocks/copper_ore.png"), 0xff7c7d78, false)
        });
        allTemplates.put("minecraft:copper_torch", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_TORCH).build(), new TexPathBlockIcon("blocks/copper_torch.png"), 0xff756d49, false)
        });
        allTemplates.put("minecraft:copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/copper_trapdoor.png"), 0xffbe6a4f, false)
        });
        allTemplates.put("minecraft:cornflower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CORNFLOWER).build(), new TexPathBlockIcon("blocks/cornflower.png"), 0xff4f7992, false)
        });
        allTemplates.put("minecraft:cracked_deepslate_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRACKED_DEEPSLATE_BRICKS).build(), new TexPathBlockIcon("blocks/cracked_deepslate_bricks.png"), 0xff404041, false)
        });
        allTemplates.put("minecraft:cracked_deepslate_tiles", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRACKED_DEEPSLATE_TILES).build(), new TexPathBlockIcon("blocks/cracked_deepslate_tiles.png"), 0xff343434, false)
        });
        allTemplates.put("minecraft:cracked_nether_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRACKED_NETHER_BRICKS).build(), new TexPathBlockIcon("blocks/cracked_nether_bricks.png"), 0xff281417, false)
        });
        allTemplates.put("minecraft:cracked_polished_blackstone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRACKED_POLISHED_BLACKSTONE_BRICKS).build(), new TexPathBlockIcon("blocks/cracked_polished_blackstone_bricks.png"), 0xff2c252b, false)
        });
        allTemplates.put("minecraft:cracked_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRACKED_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/cracked_stone_bricks.png"), 0xff767576, false)
        });
        allTemplates.put("minecraft:crafter", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRAFTER).build(), new TexPathBlockIcon("blocks/crafter_top.png"), 0xff706263, false)
        });
        allTemplates.put("minecraft:creaking_heart", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CREAKING_HEART).build(), new TexPathBlockIcon("blocks/creaking_heart.png"), 0xff52443f, false)
        });
        allTemplates.put("minecraft:creeper_head", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CREEPER_HEAD).build(), new TexPathBlockIcon("blocks/creeper_head.png"), 0xff4a9036, false)
        });
        allTemplates.put("minecraft:crimson_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_BUTTON).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_DOOR).build(), new TexPathBlockIcon("blocks/crimson_door_top.png"), 0xff72364f, false)
        });
        allTemplates.put("minecraft:crimson_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_FENCE).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_FENCE_GATE).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_fungus", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_FUNGUS).build(), new TexPathBlockIcon("blocks/crimson_fungus.png"), 0xff8d2c1d, false)
        });
        allTemplates.put("minecraft:crimson_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_hyphae", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_HYPHAE).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_nylium", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_NYLIUM).build(), new TexPathBlockIcon("blocks/crimson_nylium.png"), 0xff821f1f, false)
        });
        allTemplates.put("minecraft:crimson_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_PLANKS).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_ROOTS).build(), new TexPathBlockIcon("blocks/crimson_roots.png"), 0xff7e0829, false)
        });
        allTemplates.put("minecraft:crimson_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_SHELF).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_SLAB).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_STAIRS).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crimson_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_STEM).build(), new TexPathBlockIcon("blocks/crimson_stem.png"), 0xff5c191d, false)
        });
        allTemplates.put("minecraft:crimson_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_TRAPDOOR).build(), new TexPathBlockIcon("blocks/crimson_trapdoor.png"), 0xff673248, false)
        });
        allTemplates.put("minecraft:crimson_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRIMSON_WALL_SIGN).build(), new TexPathBlockIcon("blocks/crimson_planks.png"), 0xff653046, false)
        });
        allTemplates.put("minecraft:crying_obsidian", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CRYING_OBSIDIAN).build(), new TexPathBlockIcon("blocks/crying_obsidian.png"), 0xff200a3c, false)
        });
        allTemplates.put("minecraft:cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_COPPER).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:cut_red_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_RED_SANDSTONE).build(), new TexPathBlockIcon("blocks/cut_red_sandstone.png"), 0xffbd651f, false)
        });
        allTemplates.put("minecraft:cut_red_sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_RED_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cut_red_sandstone.png"), 0xffbd651f, false)
        });
        allTemplates.put("minecraft:cut_red_sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_RED_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/cut_red_sandstone.png"), 0xffbd651f, false)
        });
        allTemplates.put("minecraft:cut_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_SANDSTONE).build(), new TexPathBlockIcon("blocks/cut_sandstone.png"), 0xffd9ce9f, false)
        });
        allTemplates.put("minecraft:cut_sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/cut_sandstone.png"), 0xffd9ce9f, false)
        });
        allTemplates.put("minecraft:cut_sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CUT_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/cut_sandstone.png"), 0xffd9ce9f, false)
        });
        allTemplates.put("minecraft:cyan_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_CANDLE).build(), new TexPathBlockIcon("blocks/cyan_candle.png"), 0xff117b7b, false)
        });
        allTemplates.put("minecraft:cyan_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/cyan_candle.png"), 0xff117b7b, false)
        });
        allTemplates.put("minecraft:cyan_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_CARPET).build(), new TexPathBlockIcon("blocks/cyan_wool.png"), 0xff158991, false)
        });
        allTemplates.put("minecraft:cyan_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_CONCRETE).build(), new TexPathBlockIcon("blocks/cyan_concrete.png"), 0xff157788, false)
        });
        allTemplates.put("minecraft:cyan_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/cyan_concrete_powder.png"), 0xff24939d, false)
        });
        allTemplates.put("minecraft:cyan_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/cyan_shulker_box.png"), 0xff147987, false)
        });
        allTemplates.put("minecraft:cyan_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/cyan_stained_glass.png"), 0x604c7f99, false)
        });
        allTemplates.put("minecraft:cyan_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/cyan_stained_glass_pane_top.png"), 0x60497a93, false)
        });
        allTemplates.put("minecraft:cyan_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_TERRACOTTA).build(), new TexPathBlockIcon("blocks/cyan_terracotta.png"), 0xff565b5b, false)
        });
        allTemplates.put("minecraft:cyan_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_CYAN_WOOL).build(), new TexPathBlockIcon("blocks/cyan_wool.png"), 0xff158991, false)
        });
        allTemplates.put("minecraft:damaged_anvil", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DAMAGED_ANVIL).build(), new TexPathBlockIcon("blocks/damaged_anvil_top.png"), 0xff484848, false)
        });
        allTemplates.put("minecraft:dandelion", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DANDELION).build(), new TexPathBlockIcon("blocks/dandelion.png"), 0xff93ac2b, false)
        });
        allTemplates.put("minecraft:dark_oak_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_FENCE).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_LEAVES).build(), new TexPathBlockIcon("blocks/dark_oak_leaves.png"), 0xff969696, true)
        });
        allTemplates.put("minecraft:dark_oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_LOG).build(), new TexPathBlockIcon("blocks/dark_oak_log.png"), 0xff3c2e1a, false)
        });
        allTemplates.put("minecraft:dark_oak_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_PLANKS).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_SAPLING).build(), new TexPathBlockIcon("blocks/dark_oak_sapling.png"), 0xff3d5a1e, false)
        });
        allTemplates.put("minecraft:dark_oak_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_SHELF).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_SLAB).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_OAK_WOOD).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dark_prismarine", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_PRISMARINE).build(), new TexPathBlockIcon("blocks/dark_prismarine.png"), 0xff335b4b, false)
        });
        allTemplates.put("minecraft:dark_prismarine_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_PRISMARINE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/dark_prismarine.png"), 0xff335b4b, false)
        });
        allTemplates.put("minecraft:dark_prismarine_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARK_PRISMARINE_SLAB).build(), new TexPathBlockIcon("blocks/dark_prismarine.png"), 0xff335b4b, false)
        });
        allTemplates.put("minecraft:darkoak_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARKOAK_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:darkoak_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DARKOAK_WALL_SIGN).build(), new TexPathBlockIcon("blocks/dark_oak_planks.png"), 0xff422b14, false)
        });
        allTemplates.put("minecraft:dead_brain_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BRAIN_CORAL).build(), new TexPathBlockIcon("blocks/dead_brain_coral.png"), 0xff857d78, false)
        });
        allTemplates.put("minecraft:dead_brain_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BRAIN_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/dead_brain_coral_block.png"), 0xff7c7572, false)
        });
        allTemplates.put("minecraft:dead_brain_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BRAIN_CORAL_FAN).build(), new TexPathBlockIcon("blocks/dead_brain_coral_fan.png"), 0xff847d79, false)
        });
        allTemplates.put("minecraft:dead_brain_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BRAIN_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/dead_brain_coral_fan.png"), 0xff847d79, false)
        });
        allTemplates.put("minecraft:dead_bubble_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BUBBLE_CORAL).build(), new TexPathBlockIcon("blocks/dead_bubble_coral.png"), 0xff847c78, false)
        });
        allTemplates.put("minecraft:dead_bubble_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BUBBLE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/dead_bubble_coral_block.png"), 0xff837b77, false)
        });
        allTemplates.put("minecraft:dead_bubble_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BUBBLE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/dead_bubble_coral_fan.png"), 0xff8c8682, false)
        });
        allTemplates.put("minecraft:dead_bubble_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_BUBBLE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/dead_bubble_coral_fan.png"), 0xff8c8682, false)
        });
        allTemplates.put("minecraft:dead_fire_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_FIRE_CORAL).build(), new TexPathBlockIcon("blocks/dead_fire_coral.png"), 0xff88807c, false)
        });
        allTemplates.put("minecraft:dead_fire_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_FIRE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/dead_fire_coral_block.png"), 0xff837b77, false)
        });
        allTemplates.put("minecraft:dead_fire_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_FIRE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/dead_fire_coral_fan.png"), 0xff7c7672, false)
        });
        allTemplates.put("minecraft:dead_fire_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_FIRE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/dead_fire_coral_fan.png"), 0xff7c7672, false)
        });
        allTemplates.put("minecraft:dead_horn_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_HORN_CORAL).build(), new TexPathBlockIcon("blocks/dead_horn_coral.png"), 0xff8e8781, false)
        });
        allTemplates.put("minecraft:dead_horn_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_HORN_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/dead_horn_coral_block.png"), 0xff857e7a, false)
        });
        allTemplates.put("minecraft:dead_horn_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_HORN_CORAL_FAN).build(), new TexPathBlockIcon("blocks/dead_horn_coral_fan.png"), 0xff867d79, false)
        });
        allTemplates.put("minecraft:dead_horn_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_HORN_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/dead_horn_coral_fan.png"), 0xff867d79, false)
        });
        allTemplates.put("minecraft:dead_tube_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_TUBE_CORAL).build(), new TexPathBlockIcon("blocks/dead_tube_coral.png"), 0xff766f6b, false)
        });
        allTemplates.put("minecraft:dead_tube_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_TUBE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/dead_tube_coral_block.png"), 0xff827b77, false)
        });
        allTemplates.put("minecraft:dead_tube_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_TUBE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/dead_tube_coral_fan.png"), 0xff807a76, false)
        });
        allTemplates.put("minecraft:dead_tube_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEAD_TUBE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/dead_tube_coral_fan.png"), 0xff807a76, false)
        });
        allTemplates.put("minecraft:decorated_pot", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DECORATED_POT).build(), new TexPathBlockIcon("blocks/flower_pot.png"), 0xff764133, false)
        });
        allTemplates.put("minecraft:deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE).build(), new TexPathBlockIcon("blocks/deepslate.png"), 0xff505052, false)
        });
        allTemplates.put("minecraft:deepslate_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/deepslate_bricks.png"), 0xff464647, false)
        });
        allTemplates.put("minecraft:deepslate_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/deepslate_bricks.png"), 0xff464647, false)
        });
        allTemplates.put("minecraft:deepslate_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/deepslate_bricks.png"), 0xff464647, false)
        });
        allTemplates.put("minecraft:deepslate_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_BRICK_WALL).build(), new TexPathBlockIcon("blocks/deepslate_bricks.png"), 0xff464647, false)
        });
        allTemplates.put("minecraft:deepslate_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_BRICKS).build(), new TexPathBlockIcon("blocks/deepslate_bricks.png"), 0xff464647, false)
        });
        allTemplates.put("minecraft:deepslate_coal_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_COAL_ORE).build(), new TexPathBlockIcon("blocks/deepslate_coal_ore.png"), 0xff4a4a4c, false)
        });
        allTemplates.put("minecraft:deepslate_copper_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_COPPER_ORE).build(), new TexPathBlockIcon("blocks/deepslate_copper_ore.png"), 0xff5c5d59, false)
        });
        allTemplates.put("minecraft:deepslate_diamond_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_DIAMOND_ORE).build(), new TexPathBlockIcon("blocks/deepslate_diamond_ore.png"), 0xff536a6a, false)
        });
    }
    private static void initGenerated2() {
        allTemplates.put("minecraft:deepslate_emerald_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_EMERALD_ORE).build(), new TexPathBlockIcon("blocks/deepslate_emerald_ore.png"), 0xff4e6857, false)
        });
        allTemplates.put("minecraft:deepslate_gold_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_GOLD_ORE).build(), new TexPathBlockIcon("blocks/deepslate_gold_ore.png"), 0xff73664e, false)
        });
        allTemplates.put("minecraft:deepslate_iron_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_IRON_ORE).build(), new TexPathBlockIcon("blocks/deepslate_iron_ore.png"), 0xff6a635e, false)
        });
        allTemplates.put("minecraft:deepslate_lapis_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_LAPIS_ORE).build(), new TexPathBlockIcon("blocks/deepslate_lapis_ore.png"), 0xff4f5a73, false)
        });
        allTemplates.put("minecraft:deepslate_redstone_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_REDSTONE_ORE).build(), new TexPathBlockIcon("blocks/deepslate_redstone_ore.png"), 0xff68494a, false)
        });
        allTemplates.put("minecraft:deepslate_tile_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_TILE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/deepslate_tiles.png"), 0xff363637, false)
        });
        allTemplates.put("minecraft:deepslate_tile_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_TILE_SLAB).build(), new TexPathBlockIcon("blocks/deepslate_tiles.png"), 0xff363637, false)
        });
        allTemplates.put("minecraft:deepslate_tile_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_TILE_STAIRS).build(), new TexPathBlockIcon("blocks/deepslate_tiles.png"), 0xff363637, false)
        });
        allTemplates.put("minecraft:deepslate_tile_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_TILE_WALL).build(), new TexPathBlockIcon("blocks/deepslate_tiles.png"), 0xff363637, false)
        });
        allTemplates.put("minecraft:deepslate_tiles", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEEPSLATE_TILES).build(), new TexPathBlockIcon("blocks/deepslate_tiles.png"), 0xff363637, false)
        });
        allTemplates.put("minecraft:deny", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DENY).build(), new TexPathBlockIcon("blocks/deny.png"), 0xffe04444, false)
        });
        allTemplates.put("minecraft:deprecated_anvil", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEPRECATED_ANVIL).build(), new TexPathBlockIcon("blocks/anvil.png"), 0xff444444, false)
        });
        allTemplates.put("minecraft:deprecated_purpur_block_1", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEPRECATED_PURPUR_BLOCK_1).build(), new TexPathBlockIcon("blocks/purpur_block.png"), 0xffa679a6, false)
        });
        allTemplates.put("minecraft:deprecated_purpur_block_2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DEPRECATED_PURPUR_BLOCK_2).build(), new TexPathBlockIcon("blocks/purpur_block.png"), 0xffa679a6, false)
        });
        allTemplates.put("minecraft:diorite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIORITE).build(), new TexPathBlockIcon("blocks/diorite.png"), 0xffbcbcbc, false)
        });
        allTemplates.put("minecraft:diorite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIORITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/diorite.png"), 0xffbcbcbc, false)
        });
        allTemplates.put("minecraft:diorite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIORITE_SLAB).build(), new TexPathBlockIcon("blocks/diorite.png"), 0xffbcbcbc, false)
        });
        allTemplates.put("minecraft:diorite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIORITE_STAIRS).build(), new TexPathBlockIcon("blocks/diorite.png"), 0xffbcbcbc, false)
        });
        allTemplates.put("minecraft:diorite_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIORITE_WALL).build(), new TexPathBlockIcon("blocks/diorite.png"), 0xffbcbcbc, false)
        });
        allTemplates.put("minecraft:dirt_with_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DIRT_WITH_ROOTS).build(), new TexPathBlockIcon("blocks/rooted_dirt.png"), 0xff90674c, false)
        });
        allTemplates.put("minecraft:double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:double_stone_block_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_STONE_BLOCK_SLAB).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:double_stone_block_slab2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_STONE_BLOCK_SLAB2).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:double_stone_block_slab3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_STONE_BLOCK_SLAB3).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:double_stone_block_slab4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_STONE_BLOCK_SLAB4).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:double_stone_slab4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DOUBLE_STONE_SLAB4).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:dragon_head", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DRAGON_HEAD).build(), new TexPathBlockIcon("blocks/dragon_head.png"), 0xff271736, false)
        });
        allTemplates.put("minecraft:dried_ghast", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DRIED_GHAST).build(), new TexPathBlockIcon("blocks/dried_ghast_hydration_0_top.png"), 0xff9f9191, false)
        });
        allTemplates.put("minecraft:dripstone_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_DRIPSTONE_BLOCK).build(), new TexPathBlockIcon("blocks/dripstone_block.png"), 0xff866b5c, false)
        });
        allTemplates.put("minecraft:element_1", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_1).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_10", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_10).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_100", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_100).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_101", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_101).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_102", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_102).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_103", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_103).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_104", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_104).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_105", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_105).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_106", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_106).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_107", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_107).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_108", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_108).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_109", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_109).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_11", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_11).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_110", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_110).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_111", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_111).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_112", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_112).build(), new TexPathBlockIcon("blocks/element_unknown.png"), 0xff999999, false)
        });
        allTemplates.put("minecraft:element_113", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_113).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_114", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_114).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_115", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_115).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_116", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_116).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_117", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_117).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_118", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_118).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_12", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_12).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_13", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_13).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_14", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_14).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_15", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_15).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_16", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_16).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_17", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_17).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_18", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_18).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_19", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_19).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_2).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_20", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_20).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_21", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_21).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_22", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_22).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_23", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_23).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_24", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_24).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_25", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_25).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_26", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_26).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_27", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_27).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_28", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_28).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_29", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_29).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_3).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_30", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_30).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_31", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_31).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_32", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_32).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_33", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_33).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_34", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_34).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_35", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_35).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_36", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_36).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_37", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_37).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_38", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_38).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_39", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_39).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_4).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_40", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_40).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_41", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_41).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_42", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_42).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_43", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_43).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_44", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_44).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_45", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_45).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_46", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_46).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_47", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_47).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_48", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_48).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_49", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_49).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_5", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_5).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_50", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_50).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_51", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_51).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_52", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_52).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_53", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_53).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_54", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_54).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_55", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_55).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_56", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_56).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_57", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_57).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_58", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_58).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_59", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_59).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_6", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_6).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_60", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_60).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_61", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_61).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_62", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_62).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_63", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_63).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_64", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_64).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_65", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_65).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_66", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_66).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_67", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_67).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_68", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_68).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_69", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_69).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_7", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_7).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_70", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_70).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_71", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_71).build(), new TexPathBlockIcon("blocks/element_lanthanide.png"), 0xffd94fb5, false)
        });
        allTemplates.put("minecraft:element_72", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_72).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_73", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_73).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_74", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_74).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_75", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_75).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_76", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_76).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_77", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_77).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_78", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_78).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_79", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_79).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_8", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_8).build(), new TexPathBlockIcon("blocks/element_nonmetal.png"), 0xff4f9ad9, false)
        });
        allTemplates.put("minecraft:element_80", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_80).build(), new TexPathBlockIcon("blocks/element_transition.png"), 0xffd9c04f, false)
        });
        allTemplates.put("minecraft:element_81", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_81).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_82", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_82).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_83", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_83).build(), new TexPathBlockIcon("blocks/element_post_transition.png"), 0xff8fb56a, false)
        });
        allTemplates.put("minecraft:element_84", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_84).build(), new TexPathBlockIcon("blocks/element_metalloid.png"), 0xff4fb59a, false)
        });
        allTemplates.put("minecraft:element_85", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_85).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_86", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_86).build(), new TexPathBlockIcon("blocks/element_noble.png"), 0xffb54fd9, false)
        });
        allTemplates.put("minecraft:element_87", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_87).build(), new TexPathBlockIcon("blocks/element_alkali.png"), 0xffd94f4f, false)
        });
        allTemplates.put("minecraft:element_88", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_88).build(), new TexPathBlockIcon("blocks/element_alkaline.png"), 0xffd98a4f, false)
        });
        allTemplates.put("minecraft:element_89", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_89).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_9", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_9).build(), new TexPathBlockIcon("blocks/element_halogen.png"), 0xff7a6ad9, false)
        });
        allTemplates.put("minecraft:element_90", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_90).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_91", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_91).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_92", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_92).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_93", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_93).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_94", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_94).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_95", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_95).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_96", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_96).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_97", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_97).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_98", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_98).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_99", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_99).build(), new TexPathBlockIcon("blocks/element_actinide.png"), 0xffb54f8f, false)
        });
        allTemplates.put("minecraft:element_constructor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ELEMENT_CONSTRUCTOR).build(), new TexPathBlockIcon("blocks/brewing_stand.png"), 0xff7c6751, false)
        });
        allTemplates.put("minecraft:end_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_END_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/end_bricks.png"), 0xffe1e6aa, false)
        });
        allTemplates.put("minecraft:end_stone_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_END_STONE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/end_stone_bricks.png"), 0xffdae0a2, false)
        });
    }
    private static void initGenerated3() {
        allTemplates.put("minecraft:end_stone_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_END_STONE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/end_stone_bricks.png"), 0xffdae0a2, false)
        });
        allTemplates.put("minecraft:end_stone_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_END_STONE_BRICK_WALL).build(), new TexPathBlockIcon("blocks/end_stone_bricks.png"), 0xffdae0a2, false)
        });
        allTemplates.put("minecraft:exposed_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/exposed_chiseled_copper.png"), 0xff9a7764, false)
        });
        allTemplates.put("minecraft:exposed_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:exposed_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/exposed_copper_bars.png"), 0xff866b59, false)
        });
        allTemplates.put("minecraft:exposed_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/exposed_copper_bulb.png"), 0xff876b59, false)
        });
        allTemplates.put("minecraft:exposed_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/exposed_copper_chain.png"), 0xff7e6553, false)
        });
        allTemplates.put("minecraft:exposed_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:exposed_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/exposed_copper_door_top.png"), 0xffa47b6a, false)
        });
        allTemplates.put("minecraft:exposed_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:exposed_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/exposed_copper_grate.png"), 0xffa17d68, false)
        });
        allTemplates.put("minecraft:exposed_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/exposed_copper_lantern.png"), 0xff948368, false)
        });
        allTemplates.put("minecraft:exposed_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/exposed_copper_trapdoor.png"), 0xffa17d68, false)
        });
        allTemplates.put("minecraft:exposed_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:exposed_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:exposed_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:exposed_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:exposed_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_EXPOSED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/exposed_lightning_rod.png"), 0xff9f7867, false)
        });
        allTemplates.put("minecraft:fern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FERN).build(), new TexPathBlockIcon("blocks/fern.png"), 0xff7c7c7c, false)
        });
        allTemplates.put("minecraft:fire_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FIRE_CORAL).build(), new TexPathBlockIcon("blocks/fire_coral.png"), 0xffa6252e, false)
        });
        allTemplates.put("minecraft:fire_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FIRE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/fire_coral_block.png"), 0xffa3232e, false)
        });
        allTemplates.put("minecraft:fire_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FIRE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/fire_coral_fan.png"), 0xff9e222d, false)
        });
        allTemplates.put("minecraft:fire_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FIRE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/fire_0.png"), 0xffd18732, false)
        });
        allTemplates.put("minecraft:firefly_bush", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FIREFLY_BUSH).build(), new TexPathBlockIcon("blocks/firefly_bush.png"), 0xff57532b, false)
        });
        allTemplates.put("minecraft:fletching_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FLETCHING_TABLE).build(), new TexPathBlockIcon("blocks/fletching_table_top.png"), 0xffc5b485, false)
        });
        allTemplates.put("minecraft:flowering_azalea", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FLOWERING_AZALEA).build(), new TexPathBlockIcon("blocks/flowering_azalea_top.png"), 0xff707940, false)
        });
        allTemplates.put("minecraft:frog_spawn", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FROG_SPAWN).build(), new TexPathBlockIcon("blocks/frogspawn.png"), 0xff6e5f56, false)
        });
        allTemplates.put("minecraft:frosted_ice", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_FROSTED_ICE).build(), new TexPathBlockIcon("blocks/frosted_ice_0.png"), 0x9f8cb5fc, false)
        });
        allTemplates.put("minecraft:gilded_blackstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GILDED_BLACKSTONE).build(), new TexPathBlockIcon("blocks/gilded_blackstone.png"), 0xff372a26, false)
        });
        allTemplates.put("minecraft:glow_frame", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GLOW_FRAME).build(), new TexPathBlockIcon("blocks/glow_item_frame.png"), 0xff946740, false)
        });
        allTemplates.put("minecraft:glow_lichen", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GLOW_LICHEN).build(), new TexPathBlockIcon("blocks/glow_lichen.png"), 0xff708279, false)
        });
        allTemplates.put("minecraft:golden_dandelion", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GOLDEN_DANDELION).build(), new TexPathBlockIcon("blocks/golden_dandelion.png"), 0xff9f6625, false)
        });
        allTemplates.put("minecraft:granite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRANITE).build(), new TexPathBlockIcon("blocks/granite.png"), 0xff956755, false)
        });
        allTemplates.put("minecraft:granite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRANITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/granite.png"), 0xff956755, false)
        });
        allTemplates.put("minecraft:granite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRANITE_SLAB).build(), new TexPathBlockIcon("blocks/granite.png"), 0xff956755, false)
        });
        allTemplates.put("minecraft:granite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRANITE_STAIRS).build(), new TexPathBlockIcon("blocks/granite.png"), 0xff956755, false)
        });
        allTemplates.put("minecraft:granite_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRANITE_WALL).build(), new TexPathBlockIcon("blocks/granite.png"), 0xff956755, false)
        });
        allTemplates.put("minecraft:grass_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRASS_BLOCK).build(), new TexPathBlockIcon("blocks/grass_block_top.png"), 0xff939393, true)
        });
        allTemplates.put("minecraft:gray_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_CANDLE).build(), new TexPathBlockIcon("blocks/gray_candle.png"), 0xff505e60, false)
        });
        allTemplates.put("minecraft:gray_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/gray_candle.png"), 0xff505e60, false)
        });
        allTemplates.put("minecraft:gray_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_CARPET).build(), new TexPathBlockIcon("blocks/gray_wool.png"), 0xff3e4447, false)
        });
        allTemplates.put("minecraft:gray_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_CONCRETE).build(), new TexPathBlockIcon("blocks/gray_concrete.png"), 0xff36393d, false)
        });
        allTemplates.put("minecraft:gray_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/gray_concrete_powder.png"), 0xff4c5154, false)
        });
        allTemplates.put("minecraft:gray_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/gray_shulker_box.png"), 0xff373a3e, false)
        });
        allTemplates.put("minecraft:gray_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/gray_stained_glass.png"), 0x604c4c4c, false)
        });
        allTemplates.put("minecraft:gray_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/gray_stained_glass_pane_top.png"), 0x60494949, false)
        });
        allTemplates.put("minecraft:gray_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_TERRACOTTA).build(), new TexPathBlockIcon("blocks/gray_terracotta.png"), 0xff392a23, false)
        });
        allTemplates.put("minecraft:gray_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRAY_WOOL).build(), new TexPathBlockIcon("blocks/gray_wool.png"), 0xff3e4447, false)
        });
        allTemplates.put("minecraft:green_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_CANDLE).build(), new TexPathBlockIcon("blocks/green_candle.png"), 0xff486014, false)
        });
        allTemplates.put("minecraft:green_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/green_candle.png"), 0xff486014, false)
        });
        allTemplates.put("minecraft:green_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_CARPET).build(), new TexPathBlockIcon("blocks/green_wool.png"), 0xff546d1b, false)
        });
        allTemplates.put("minecraft:green_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_CONCRETE).build(), new TexPathBlockIcon("blocks/green_concrete.png"), 0xff495b24, false)
        });
        allTemplates.put("minecraft:green_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/green_concrete_powder.png"), 0xff61772c, false)
        });
        allTemplates.put("minecraft:green_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/green_shulker_box.png"), 0xff4f641f, false)
        });
        allTemplates.put("minecraft:green_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/green_stained_glass.png"), 0x60667f33, false)
        });
        allTemplates.put("minecraft:green_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/green_stained_glass_pane_top.png"), 0x60617a30, false)
        });
        allTemplates.put("minecraft:green_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_TERRACOTTA).build(), new TexPathBlockIcon("blocks/green_terracotta.png"), 0xff4c532a, false)
        });
        allTemplates.put("minecraft:green_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GREEN_WOOL).build(), new TexPathBlockIcon("blocks/green_wool.png"), 0xff546d1b, false)
        });
        allTemplates.put("minecraft:grindstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_GRINDSTONE).build(), new TexPathBlockIcon("blocks/grindstone_side.png"), 0xff8b8b8b, false)
        });
        allTemplates.put("minecraft:hanging_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HANGING_ROOTS).build(), new TexPathBlockIcon("blocks/hanging_roots.png"), 0xffa1735b, false)
        });
        allTemplates.put("minecraft:hard_black_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BLACK_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/black_stained_glass.png"), 0x60191919, false)
        });
        allTemplates.put("minecraft:hard_black_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BLACK_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/black_stained_glass_pane_top.png"), 0x60181818, false)
        });
        allTemplates.put("minecraft:hard_blue_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BLUE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/blue_stained_glass.png"), 0x60334cb2, false)
        });
        allTemplates.put("minecraft:hard_blue_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BLUE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/blue_stained_glass_pane_top.png"), 0x603049ab, false)
        });
        allTemplates.put("minecraft:hard_brown_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BROWN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/brown_stained_glass.png"), 0x60664c33, false)
        });
        allTemplates.put("minecraft:hard_brown_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_BROWN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/brown_stained_glass_pane_top.png"), 0x60614930, false)
        });
        allTemplates.put("minecraft:hard_cyan_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_CYAN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/cyan_stained_glass.png"), 0x604c7f99, false)
        });
        allTemplates.put("minecraft:hard_cyan_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_CYAN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/cyan_stained_glass_pane_top.png"), 0x60497a93, false)
        });
        allTemplates.put("minecraft:hard_gray_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_GRAY_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/gray_stained_glass.png"), 0x604c4c4c, false)
        });
        allTemplates.put("minecraft:hard_gray_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_GRAY_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/gray_stained_glass_pane_top.png"), 0x60494949, false)
        });
        allTemplates.put("minecraft:hard_green_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_GREEN_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/green_stained_glass.png"), 0x60667f33, false)
        });
        allTemplates.put("minecraft:hard_green_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_GREEN_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/green_stained_glass_pane_top.png"), 0x60617a30, false)
        });
        allTemplates.put("minecraft:hard_light_blue_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIGHT_BLUE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/light_blue_stained_glass.png"), 0x606699d8, false)
        });
        allTemplates.put("minecraft:hard_light_blue_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIGHT_BLUE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/light_blue_stained_glass_pane_top.png"), 0x606193d0, false)
        });
        allTemplates.put("minecraft:hard_light_gray_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIGHT_GRAY_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/light_gray_stained_glass.png"), 0x60999999, false)
        });
        allTemplates.put("minecraft:hard_light_gray_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIGHT_GRAY_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/light_gray_stained_glass_pane_top.png"), 0x60939393, false)
        });
        allTemplates.put("minecraft:hard_lime_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIME_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/lime_stained_glass.png"), 0x607fcc19, false)
        });
        allTemplates.put("minecraft:hard_lime_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_LIME_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/lime_stained_glass_pane_top.png"), 0x607ac418, false)
        });
        allTemplates.put("minecraft:hard_magenta_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_MAGENTA_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/magenta_stained_glass.png"), 0x60b24cd8, false)
        });
        allTemplates.put("minecraft:hard_magenta_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_MAGENTA_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/magenta_stained_glass_pane_top.png"), 0x60ab49d0, false)
        });
        allTemplates.put("minecraft:hard_orange_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_ORANGE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/orange_stained_glass.png"), 0x60d87f33, false)
        });
        allTemplates.put("minecraft:hard_orange_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_ORANGE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/orange_stained_glass_pane_top.png"), 0x60d07a30, false)
        });
        allTemplates.put("minecraft:hard_pink_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_PINK_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/pink_stained_glass.png"), 0x60f27fa5, false)
        });
        allTemplates.put("minecraft:hard_pink_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_PINK_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/pink_stained_glass_pane_top.png"), 0x60e97a9f, false)
        });
        allTemplates.put("minecraft:hard_purple_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_PURPLE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/purple_stained_glass.png"), 0x607f3fb2, false)
        });
        allTemplates.put("minecraft:hard_purple_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_PURPLE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/purple_stained_glass_pane_top.png"), 0x607a3dab, false)
        });
        allTemplates.put("minecraft:hard_red_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_RED_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/red_stained_glass.png"), 0x60993333, false)
        });
        allTemplates.put("minecraft:hard_red_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_RED_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/red_stained_glass_pane_top.png"), 0x60933030, false)
        });
        allTemplates.put("minecraft:hard_white_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_WHITE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/white_stained_glass.png"), 0x60ffffff, false)
        });
        allTemplates.put("minecraft:hard_white_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_WHITE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/white_stained_glass_pane_top.png"), 0x60f6f6f6, false)
        });
        allTemplates.put("minecraft:hard_yellow_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_YELLOW_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/yellow_stained_glass.png"), 0x60e5e533, false)
        });
        allTemplates.put("minecraft:hard_yellow_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HARD_YELLOW_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/yellow_stained_glass_pane_top.png"), 0x60dddd30, false)
        });
        allTemplates.put("minecraft:heavy_core", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HEAVY_CORE).build(), new TexPathBlockIcon("blocks/heavy_core.png"), 0xff52565e, false)
        });
        allTemplates.put("minecraft:honey_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HONEY_BLOCK).build(), new TexPathBlockIcon("blocks/honey_block_top.png"), 0xfffbb934, false)
        });
        allTemplates.put("minecraft:honeycomb_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HONEYCOMB_BLOCK).build(), new TexPathBlockIcon("blocks/honeycomb_block.png"), 0xffe5941d, false)
        });
        allTemplates.put("minecraft:horn_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HORN_CORAL).build(), new TexPathBlockIcon("blocks/horn_coral.png"), 0xffd1ba3e, false)
        });
        allTemplates.put("minecraft:horn_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HORN_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/horn_coral_block.png"), 0xffd8c742, false)
        });
        allTemplates.put("minecraft:horn_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HORN_CORAL_FAN).build(), new TexPathBlockIcon("blocks/horn_coral_fan.png"), 0xffcdb73d, false)
        });
        allTemplates.put("minecraft:horn_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_HORN_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/horn_coral_fan.png"), 0xffcdb73d, false)
        });
        allTemplates.put("minecraft:infested_chiseled_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_CHISELED_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/chiseled_stone_bricks.png"), 0xff777677, false)
        });
        allTemplates.put("minecraft:infested_cobblestone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_COBBLESTONE).build(), new TexPathBlockIcon("blocks/cobblestone.png"), 0xff7a7a7a, false)
        });
        allTemplates.put("minecraft:infested_cracked_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_CRACKED_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/cracked_stone_bricks.png"), 0xff767576, false)
        });
        allTemplates.put("minecraft:infested_deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_DEEPSLATE).build(), new TexPathBlockIcon("blocks/deepslate.png"), 0xff505052, false)
        });
        allTemplates.put("minecraft:infested_mossy_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_MOSSY_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:infested_stone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_STONE).build(), new TexPathBlockIcon("blocks/stone.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:infested_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INFESTED_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/stone_bricks.png"), 0xff7a797a, false)
        });
        allTemplates.put("minecraft:invisible_bedrock", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_INVISIBLE_BEDROCK).build(), new TexPathBlockIcon("blocks/bedrock.png"), 0xff535353, false)
        });
        allTemplates.put("minecraft:iron_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_IRON_CHAIN).build(), new TexPathBlockIcon("blocks/iron_chain.png"), 0xff33394a, false)
        });
        allTemplates.put("minecraft:jigsaw", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JIGSAW).build(), new TexPathBlockIcon("blocks/jigsaw_top.png"), 0xff504551, false)
        });
        allTemplates.put("minecraft:jungle_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_FENCE).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_LEAVES).build(), new TexPathBlockIcon("blocks/jungle_leaves.png"), 0xff9c9a8f, true)
        });
        allTemplates.put("minecraft:jungle_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_LOG).build(), new TexPathBlockIcon("blocks/jungle_log.png"), 0xff554319, false)
        });
        allTemplates.put("minecraft:jungle_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_PLANKS).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_SAPLING).build(), new TexPathBlockIcon("blocks/jungle_sapling.png"), 0xff2f5110, false)
        });
        allTemplates.put("minecraft:jungle_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_SHELF).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_SLAB).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_WALL_SIGN).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:jungle_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_JUNGLE_WOOD).build(), new TexPathBlockIcon("blocks/jungle_planks.png"), 0xffa07350, false)
        });
        allTemplates.put("minecraft:lab_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LAB_TABLE).build(), new TexPathBlockIcon("blocks/crafting_table_front.png"), 0xff735f3f, false)
        });
        allTemplates.put("minecraft:lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LANTERN).build(), new TexPathBlockIcon("blocks/lantern.png"), 0xff6a5b53, false)
        });
        allTemplates.put("minecraft:large_amethyst_bud", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LARGE_AMETHYST_BUD).build(), new TexPathBlockIcon("blocks/large_amethyst_bud.png"), 0xffa17eca, false)
        });
        allTemplates.put("minecraft:large_fern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LARGE_FERN).build(), new TexPathBlockIcon("blocks/large_fern_top.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:lava_cauldron", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LAVA_CAULDRON).build(), new TexPathBlockIcon("blocks/lava_still.png"), 0xffd97323, false)
        });
        allTemplates.put("minecraft:leaf_litter", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LEAF_LITTER).build(), new TexPathBlockIcon("blocks/leaf_litter.png"), 0xffaaaaaa, false)
        });
        allTemplates.put("minecraft:lectern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LECTERN).build(), new TexPathBlockIcon("blocks/lectern_top.png"), 0xffad8953, false)
        });
        allTemplates.put("minecraft:light_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_0", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_0).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_1", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_1).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_10", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_10).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_11", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_11).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_12", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_12).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_13", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_13).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_14", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_14).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_15", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_15).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_2).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_3).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_4).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_5", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_5).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_6", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_6).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_7", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_7).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_8", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_8).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_block_9", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLOCK_9).build(), new TexPathBlockIcon("blocks/light_block.png"), 0xfffdf0b0, false)
        });
        allTemplates.put("minecraft:light_blue_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_CANDLE).build(), new TexPathBlockIcon("blocks/light_blue_candle.png"), 0xff2289c4, false)
        });
        allTemplates.put("minecraft:light_blue_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/light_blue_candle.png"), 0xff2289c4, false)
        });
        allTemplates.put("minecraft:light_blue_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_CARPET).build(), new TexPathBlockIcon("blocks/light_blue_wool.png"), 0xff3aafd9, false)
        });
        allTemplates.put("minecraft:light_blue_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_CONCRETE).build(), new TexPathBlockIcon("blocks/light_blue_concrete.png"), 0xff2389c6, false)
        });
        allTemplates.put("minecraft:light_blue_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/light_blue_concrete_powder.png"), 0xff4ab4d5, false)
        });
    }
    private static void initGenerated4() {
        allTemplates.put("minecraft:light_blue_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/light_blue_shulker_box.png"), 0xff31a3d4, false)
        });
        allTemplates.put("minecraft:light_blue_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/light_blue_stained_glass.png"), 0x606699d8, false)
        });
        allTemplates.put("minecraft:light_blue_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/light_blue_stained_glass_pane_top.png"), 0x606193d0, false)
        });
        allTemplates.put("minecraft:light_blue_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_TERRACOTTA).build(), new TexPathBlockIcon("blocks/light_blue_terracotta.png"), 0xff716c89, false)
        });
        allTemplates.put("minecraft:light_blue_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_BLUE_WOOL).build(), new TexPathBlockIcon("blocks/light_blue_wool.png"), 0xff3aafd9, false)
        });
        allTemplates.put("minecraft:light_gray_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_CANDLE).build(), new TexPathBlockIcon("blocks/light_gray_candle.png"), 0xff767870, false)
        });
        allTemplates.put("minecraft:light_gray_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/light_gray_candle.png"), 0xff767870, false)
        });
        allTemplates.put("minecraft:light_gray_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_CARPET).build(), new TexPathBlockIcon("blocks/light_gray_wool.png"), 0xff8e8e86, false)
        });
        allTemplates.put("minecraft:light_gray_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_CONCRETE).build(), new TexPathBlockIcon("blocks/light_gray_concrete.png"), 0xff7d7d73, false)
        });
        allTemplates.put("minecraft:light_gray_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/light_gray_concrete_powder.png"), 0xff9a9a94, false)
        });
        allTemplates.put("minecraft:light_gray_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/light_gray_shulker_box.png"), 0xff7c7c73, false)
        });
        allTemplates.put("minecraft:light_gray_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/light_gray_stained_glass.png"), 0x60999999, false)
        });
        allTemplates.put("minecraft:light_gray_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/light_gray_stained_glass_pane_top.png"), 0x60939393, false)
        });
        allTemplates.put("minecraft:light_gray_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_TERRACOTTA).build(), new TexPathBlockIcon("blocks/light_gray_terracotta.png"), 0xff876a61, false)
        });
        allTemplates.put("minecraft:light_gray_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHT_GRAY_WOOL).build(), new TexPathBlockIcon("blocks/light_gray_wool.png"), 0xff8e8e86, false)
        });
        allTemplates.put("minecraft:lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/lightning_rod.png"), 0xffc46f53, false)
        });
        allTemplates.put("minecraft:lilac", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LILAC).build(), new TexPathBlockIcon("blocks/lilac_top.png"), 0xff9a7d93, false)
        });
        allTemplates.put("minecraft:lily_of_the_valley", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LILY_OF_THE_VALLEY).build(), new TexPathBlockIcon("blocks/lily_of_the_valley.png"), 0xff7bae5f, true)
        });
        allTemplates.put("minecraft:lime_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_CANDLE).build(), new TexPathBlockIcon("blocks/lime_candle.png"), 0xff62ab16, false)
        });
        allTemplates.put("minecraft:lime_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/lime_candle.png"), 0xff62ab16, false)
        });
        allTemplates.put("minecraft:lime_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_CARPET).build(), new TexPathBlockIcon("blocks/lime_wool.png"), 0xff70b919, false)
        });
        allTemplates.put("minecraft:lime_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_CONCRETE).build(), new TexPathBlockIcon("blocks/lime_concrete.png"), 0xff5ea818, false)
        });
        allTemplates.put("minecraft:lime_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/lime_concrete_powder.png"), 0xff7dbd29, false)
        });
        allTemplates.put("minecraft:lime_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/lime_shulker_box.png"), 0xff63ac17, false)
        });
        allTemplates.put("minecraft:lime_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/lime_stained_glass.png"), 0x607fcc19, false)
        });
        allTemplates.put("minecraft:lime_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/lime_stained_glass_pane_top.png"), 0x607ac418, false)
        });
        allTemplates.put("minecraft:lime_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_TERRACOTTA).build(), new TexPathBlockIcon("blocks/lime_terracotta.png"), 0xff677534, false)
        });
        allTemplates.put("minecraft:lime_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIME_WOOL).build(), new TexPathBlockIcon("blocks/lime_wool.png"), 0xff70b919, false)
        });
        allTemplates.put("minecraft:lit_blast_furnace", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIT_BLAST_FURNACE).build(), new TexPathBlockIcon("blocks/blast_furnace_front_on.png"), 0xff736e69, false)
        });
        allTemplates.put("minecraft:lit_deepslate_redstone_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIT_DEEPSLATE_REDSTONE_ORE).build(), new TexPathBlockIcon("blocks/deepslate_redstone_ore.png"), 0xff68494a, false)
        });
        allTemplates.put("minecraft:lit_smoker", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LIT_SMOKER).build(), new TexPathBlockIcon("blocks/smoker_front_on.png"), 0xff766142, false)
        });
        allTemplates.put("minecraft:lodestone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LODESTONE).build(), new TexPathBlockIcon("blocks/lodestone_top.png"), 0xff939598, false)
        });
        allTemplates.put("minecraft:loom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_LOOM).build(), new TexPathBlockIcon("blocks/loom_top.png"), 0xff8e775b, false)
        });
        allTemplates.put("minecraft:magenta_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_CANDLE).build(), new TexPathBlockIcon("blocks/magenta_candle.png"), 0xffa02d99, false)
        });
        allTemplates.put("minecraft:magenta_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/magenta_candle.png"), 0xffa02d99, false)
        });
        allTemplates.put("minecraft:magenta_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_CARPET).build(), new TexPathBlockIcon("blocks/magenta_wool.png"), 0xffbd44b3, false)
        });
        allTemplates.put("minecraft:magenta_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_CONCRETE).build(), new TexPathBlockIcon("blocks/magenta_concrete.png"), 0xffa9309f, false)
        });
        allTemplates.put("minecraft:magenta_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/magenta_concrete_powder.png"), 0xffc053b8, false)
        });
        allTemplates.put("minecraft:magenta_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/magenta_shulker_box.png"), 0xffad36a3, false)
        });
        allTemplates.put("minecraft:magenta_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/magenta_stained_glass.png"), 0x60b24cd8, false)
        });
        allTemplates.put("minecraft:magenta_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/magenta_stained_glass_pane_top.png"), 0x60ab49d0, false)
        });
        allTemplates.put("minecraft:magenta_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_TERRACOTTA).build(), new TexPathBlockIcon("blocks/magenta_terracotta.png"), 0xff95586c, false)
        });
        allTemplates.put("minecraft:magenta_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MAGENTA_WOOL).build(), new TexPathBlockIcon("blocks/magenta_wool.png"), 0xffbd44b3, false)
        });
        allTemplates.put("minecraft:mangrove_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_BUTTON).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_DOOR).build(), new TexPathBlockIcon("blocks/mangrove_door_top.png"), 0xff70302e, false)
        });
        allTemplates.put("minecraft:mangrove_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_FENCE).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_FENCE_GATE).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_LEAVES).build(), new TexPathBlockIcon("blocks/mangrove_leaves.png"), 0xff818080, true)
        });
        allTemplates.put("minecraft:mangrove_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_LOG).build(), new TexPathBlockIcon("blocks/mangrove_log.png"), 0xff534229, false)
        });
        allTemplates.put("minecraft:mangrove_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_PLANKS).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_propagule", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_PROPAGULE).build(), new TexPathBlockIcon("blocks/mangrove_propagule.png"), 0xff60ae53, false)
        });
        allTemplates.put("minecraft:mangrove_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_ROOTS).build(), new TexPathBlockIcon("blocks/mangrove_roots_top.png"), 0xff4a3b26, false)
        });
        allTemplates.put("minecraft:mangrove_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_SHELF).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_SLAB).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_STAIRS).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_TRAPDOOR).build(), new TexPathBlockIcon("blocks/mangrove_trapdoor.png"), 0xff6e2e2a, false)
        });
        allTemplates.put("minecraft:mangrove_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_WALL_SIGN).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:mangrove_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MANGROVE_WOOD).build(), new TexPathBlockIcon("blocks/mangrove_planks.png"), 0xff753630, false)
        });
        allTemplates.put("minecraft:material_reducer", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MATERIAL_REDUCER).build(), new TexPathBlockIcon("blocks/furnace_front.png"), 0xff5b5b5b, false)
        });
        allTemplates.put("minecraft:medium_amethyst_bud", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MEDIUM_AMETHYST_BUD).build(), new TexPathBlockIcon("blocks/medium_amethyst_bud.png"), 0xff9e78c9, false)
        });
        allTemplates.put("minecraft:moss_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSS_BLOCK).build(), new TexPathBlockIcon("blocks/moss_block.png"), 0xff596d2d, true)
        });
        allTemplates.put("minecraft:moss_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSS_CARPET).build(), new TexPathBlockIcon("blocks/moss_block.png"), 0xff596d2d, true)
        });
        allTemplates.put("minecraft:mossy_cobblestone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_COBBLESTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/mossy_cobblestone.png"), 0xff6e765e, false)
        });
        allTemplates.put("minecraft:mossy_cobblestone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_COBBLESTONE_SLAB).build(), new TexPathBlockIcon("blocks/mossy_cobblestone.png"), 0xff6e765e, false)
        });
        allTemplates.put("minecraft:mossy_cobblestone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_COBBLESTONE_STAIRS).build(), new TexPathBlockIcon("blocks/mossy_cobblestone.png"), 0xff6e765e, false)
        });
        allTemplates.put("minecraft:mossy_cobblestone_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_COBBLESTONE_WALL).build(), new TexPathBlockIcon("blocks/mossy_cobblestone.png"), 0xff6e765e, false)
        });
        allTemplates.put("minecraft:mossy_stone_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_STONE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:mossy_stone_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_STONE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:mossy_stone_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_STONE_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:mossy_stone_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_STONE_BRICK_WALL).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:mossy_stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOSSY_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/mossy_stone_bricks.png"), 0xff737969, false)
        });
        allTemplates.put("minecraft:moving_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MOVING_BLOCK).build(), new TexPathBlockIcon("blocks/piston_top.png"), 0xff997f55, false)
        });
        allTemplates.put("minecraft:mud", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD).build(), new TexPathBlockIcon("blocks/mud.png"), 0xff3c393c, false)
        });
        allTemplates.put("minecraft:mud_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/mud_bricks.png"), 0xff89674f, false)
        });
        allTemplates.put("minecraft:mud_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/mud_bricks.png"), 0xff89674f, false)
        });
        allTemplates.put("minecraft:mud_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/mud_bricks.png"), 0xff89674f, false)
        });
        allTemplates.put("minecraft:mud_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD_BRICK_WALL).build(), new TexPathBlockIcon("blocks/mud_bricks.png"), 0xff89674f, false)
        });
        allTemplates.put("minecraft:mud_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUD_BRICKS).build(), new TexPathBlockIcon("blocks/mud_bricks.png"), 0xff89674f, false)
        });
        allTemplates.put("minecraft:muddy_mangrove_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUDDY_MANGROVE_ROOTS).build(), new TexPathBlockIcon("blocks/muddy_mangrove_roots_top.png"), 0xff463a2d, false)
        });
        allTemplates.put("minecraft:mushroom_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_MUSHROOM_STEM).build(), new TexPathBlockIcon("blocks/mushroom_stem.png"), 0xffcbc4b9, false)
        });
        allTemplates.put("minecraft:nether_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHER_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/nether_brick.png"), 0xff562a33, false)
        });
        allTemplates.put("minecraft:nether_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHER_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/nether_brick.png"), 0xff562a33, false)
        });
        allTemplates.put("minecraft:nether_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHER_BRICK_WALL).build(), new TexPathBlockIcon("blocks/nether_brick.png"), 0xff562a33, false)
        });
        allTemplates.put("minecraft:nether_gold_ore", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHER_GOLD_ORE).build(), new TexPathBlockIcon("blocks/nether_gold_ore.png"), 0xff73362a, false)
        });
        allTemplates.put("minecraft:nether_sprouts", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHER_SPROUTS).build(), new TexPathBlockIcon("blocks/nether_sprouts.png"), 0xff139785, false)
        });
        allTemplates.put("minecraft:netherite_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NETHERITE_BLOCK).build(), new TexPathBlockIcon("blocks/netherite_block.png"), 0xff423d3f, false)
        });
        allTemplates.put("minecraft:normal_stone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NORMAL_STONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/stone.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:normal_stone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NORMAL_STONE_SLAB).build(), new TexPathBlockIcon("blocks/stone.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:normal_stone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NORMAL_STONE_STAIRS).build(), new TexPathBlockIcon("blocks/stone.png"), 0xff7d7d7d, false)
        });
        allTemplates.put("minecraft:null", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_NULL).build(), new TexPathBlockIcon("blocks/unknown.png"), 0xff808080, false)
        });
        allTemplates.put("minecraft:oak_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_FENCE).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_LEAVES).build(), new TexPathBlockIcon("blocks/oak_leaves.png"), 0xff909090, true)
        });
        allTemplates.put("minecraft:oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_LOG).build(), new TexPathBlockIcon("blocks/oak_log.png"), 0xff6d5532, false)
        });
        allTemplates.put("minecraft:oak_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_PLANKS).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_SAPLING).build(), new TexPathBlockIcon("blocks/oak_sapling.png"), 0xff4d6a28, false)
        });
        allTemplates.put("minecraft:oak_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_SHELF).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_SLAB).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OAK_WOOD).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:ochre_froglight", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OCHRE_FROGLIGHT).build(), new TexPathBlockIcon("blocks/ochre_froglight_top.png"), 0xfffaf5ce, false)
        });
        allTemplates.put("minecraft:open_eyeblossom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OPEN_EYEBLOSSOM).build(), new TexPathBlockIcon("blocks/open_eyeblossom.png"), 0xff857c7f, false)
        });
        allTemplates.put("minecraft:orange_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_CANDLE).build(), new TexPathBlockIcon("blocks/orange_candle.png"), 0xffdb6409, false)
        });
        allTemplates.put("minecraft:orange_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/orange_candle.png"), 0xffdb6409, false)
        });
        allTemplates.put("minecraft:orange_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_CARPET).build(), new TexPathBlockIcon("blocks/orange_wool.png"), 0xfff07613, false)
        });
        allTemplates.put("minecraft:orange_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_CONCRETE).build(), new TexPathBlockIcon("blocks/orange_concrete.png"), 0xffe06100, false)
        });
        allTemplates.put("minecraft:orange_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/orange_concrete_powder.png"), 0xffe3831f, false)
        });
        allTemplates.put("minecraft:orange_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/orange_shulker_box.png"), 0xffea6a08, false)
        });
        allTemplates.put("minecraft:orange_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/orange_stained_glass.png"), 0x60d87f33, false)
        });
        allTemplates.put("minecraft:orange_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/orange_stained_glass_pane_top.png"), 0x60d07a30, false)
        });
        allTemplates.put("minecraft:orange_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_TERRACOTTA).build(), new TexPathBlockIcon("blocks/orange_terracotta.png"), 0xffa15325, false)
        });
        allTemplates.put("minecraft:orange_tulip", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_TULIP).build(), new TexPathBlockIcon("blocks/orange_tulip.png"), 0xff5d8e1e, false)
        });
        allTemplates.put("minecraft:orange_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ORANGE_WOOL).build(), new TexPathBlockIcon("blocks/orange_wool.png"), 0xfff07613, false)
        });
        allTemplates.put("minecraft:oxeye_daisy", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXEYE_DAISY).build(), new TexPathBlockIcon("blocks/oxeye_daisy.png"), 0xffb3ca8f, false)
        });
        allTemplates.put("minecraft:oxidized_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_chiseled_copper.png"), 0xff53a184, false)
        });
        allTemplates.put("minecraft:oxidized_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:oxidized_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/oxidized_copper_bars.png"), 0xff407a64, false)
        });
        allTemplates.put("minecraft:oxidized_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/oxidized_copper_bulb.png"), 0xff46846d, false)
        });
        allTemplates.put("minecraft:oxidized_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/oxidized_copper_chain.png"), 0xff3d7663, false)
        });
        allTemplates.put("minecraft:oxidized_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:oxidized_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/oxidized_copper_door_top.png"), 0xff52a084, false)
        });
        allTemplates.put("minecraft:oxidized_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:oxidized_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/oxidized_copper_grate.png"), 0xff52a183, false)
        });
        allTemplates.put("minecraft:oxidized_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/oxidized_copper_lantern.png"), 0xff4e8a6f, false)
        });
        allTemplates.put("minecraft:oxidized_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/oxidized_copper_trapdoor.png"), 0xff53a184, false)
        });
        allTemplates.put("minecraft:oxidized_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:oxidized_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:oxidized_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:oxidized_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:oxidized_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_OXIDIZED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/oxidized_lightning_rod.png"), 0xff4f9a7f, false)
        });
        allTemplates.put("minecraft:packed_mud", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PACKED_MUD).build(), new TexPathBlockIcon("blocks/packed_mud.png"), 0xff8e6a4f, false)
        });
        allTemplates.put("minecraft:pale_hanging_moss", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_HANGING_MOSS).build(), new TexPathBlockIcon("blocks/pale_hanging_moss.png"), 0xff626761, false)
        });
        allTemplates.put("minecraft:pale_moss_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_MOSS_BLOCK).build(), new TexPathBlockIcon("blocks/pale_moss_block.png"), 0xff6a7068, false)
        });
        allTemplates.put("minecraft:pale_moss_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_MOSS_CARPET).build(), new TexPathBlockIcon("blocks/pale_moss_carpet.png"), 0xff6a7068, false)
        });
        allTemplates.put("minecraft:pale_oak_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_BUTTON).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_DOOR).build(), new TexPathBlockIcon("blocks/pale_oak_door_top.png"), 0xffd8d0ce, false)
        });
        allTemplates.put("minecraft:pale_oak_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_FENCE).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_FENCE_GATE).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_LEAVES).build(), new TexPathBlockIcon("blocks/pale_oak_leaves.png"), 0xff747972, true)
        });
        allTemplates.put("minecraft:pale_oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_LOG).build(), new TexPathBlockIcon("blocks/pale_oak_log.png"), 0xff574d4b, false)
        });
        allTemplates.put("minecraft:pale_oak_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_PLANKS).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_SAPLING).build(), new TexPathBlockIcon("blocks/pale_oak_sapling.png"), 0xff6d6963, false)
        });
        allTemplates.put("minecraft:pale_oak_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_SHELF).build(), new TexPathBlockIcon("blocks/pale_oak_shelf.png"), 0xffe3d9d8, false)
        });
    }
    private static void initGenerated5() {
        allTemplates.put("minecraft:pale_oak_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_SLAB).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_STAIRS).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_TRAPDOOR).build(), new TexPathBlockIcon("blocks/pale_oak_trapdoor.png"), 0xffe5dcda, false)
        });
        allTemplates.put("minecraft:pale_oak_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_WALL_SIGN).build(), new TexPathBlockIcon("blocks/pale_oak_planks.png"), 0xffe3d9d8, false)
        });
        allTemplates.put("minecraft:pale_oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PALE_OAK_WOOD).build(), new TexPathBlockIcon("blocks/pale_oak_log.png"), 0xff574d4b, false)
        });
        allTemplates.put("minecraft:pearlescent_froglight", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PEARLESCENT_FROGLIGHT).build(), new TexPathBlockIcon("blocks/pearlescent_froglight_top.png"), 0xfff5f0ef, false)
        });
        allTemplates.put("minecraft:peony", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PEONY).build(), new TexPathBlockIcon("blocks/peony_top.png"), 0xff817e8b, false)
        });
        allTemplates.put("minecraft:petrified_oak_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PETRIFIED_OAK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:petrified_oak_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PETRIFIED_OAK_SLAB).build(), new TexPathBlockIcon("blocks/oak_planks.png"), 0xffa2824e, false)
        });
        allTemplates.put("minecraft:piglin_head", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PIGLIN_HEAD).build(), new TexPathBlockIcon("blocks/piglin_head.png"), 0xffd39081, false)
        });
        allTemplates.put("minecraft:pink_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_CANDLE).build(), new TexPathBlockIcon("blocks/pink_candle.png"), 0xffd0658e, false)
        });
        allTemplates.put("minecraft:pink_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/pink_candle.png"), 0xffd0658e, false)
        });
        allTemplates.put("minecraft:pink_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_CARPET).build(), new TexPathBlockIcon("blocks/pink_wool.png"), 0xffed8dac, false)
        });
        allTemplates.put("minecraft:pink_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_CONCRETE).build(), new TexPathBlockIcon("blocks/pink_concrete.png"), 0xffd5658e, false)
        });
        allTemplates.put("minecraft:pink_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/pink_concrete_powder.png"), 0xffe499b5, false)
        });
        allTemplates.put("minecraft:pink_petals", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_PETALS).build(), new TexPathBlockIcon("blocks/pink_petals.png"), 0xfff6b4da, false)
        });
        allTemplates.put("minecraft:pink_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/pink_shulker_box.png"), 0xffe6799d, false)
        });
        allTemplates.put("minecraft:pink_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/pink_stained_glass.png"), 0x60f27fa5, false)
        });
        allTemplates.put("minecraft:pink_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/pink_stained_glass_pane_top.png"), 0x60e97a9f, false)
        });
        allTemplates.put("minecraft:pink_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_TERRACOTTA).build(), new TexPathBlockIcon("blocks/pink_terracotta.png"), 0xffa14e4e, false)
        });
        allTemplates.put("minecraft:pink_tulip", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_TULIP).build(), new TexPathBlockIcon("blocks/pink_tulip.png"), 0xff639d4e, false)
        });
        allTemplates.put("minecraft:pink_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PINK_WOOL).build(), new TexPathBlockIcon("blocks/pink_wool.png"), 0xffed8dac, false)
        });
        allTemplates.put("minecraft:piston_arm_collision", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PISTON_ARM_COLLISION).build(), new TexPathBlockIcon("blocks/piston_side.png"), 0xff6a665f, false)
        });
        allTemplates.put("minecraft:pitcher_crop", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PITCHER_CROP).build(), new TexPathBlockIcon("blocks/pitcher_crop_top.png"), 0xffc1a567, false)
        });
        allTemplates.put("minecraft:pitcher_plant", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PITCHER_PLANT).build(), new TexPathBlockIcon("blocks/pitcher_crop_top.png"), 0xffc1a567, false)
        });
        allTemplates.put("minecraft:player_head", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PLAYER_HEAD).build(), new TexPathBlockIcon("blocks/player_head.png"), 0xffbd9067, false)
        });
        allTemplates.put("minecraft:pointed_dripstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POINTED_DRIPSTONE).build(), new TexPathBlockIcon("blocks/pointed_dripstone_up_base.png"), 0xff816659, false)
        });
        allTemplates.put("minecraft:polished_andesite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_ANDESITE).build(), new TexPathBlockIcon("blocks/polished_andesite.png"), 0xff848685, false)
        });
        allTemplates.put("minecraft:polished_andesite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_ANDESITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_andesite.png"), 0xff848685, false)
        });
        allTemplates.put("minecraft:polished_andesite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_ANDESITE_SLAB).build(), new TexPathBlockIcon("blocks/polished_andesite.png"), 0xff848685, false)
        });
        allTemplates.put("minecraft:polished_andesite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_ANDESITE_STAIRS).build(), new TexPathBlockIcon("blocks/polished_andesite.png"), 0xff848685, false)
        });
        allTemplates.put("minecraft:polished_basalt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BASALT).build(), new TexPathBlockIcon("blocks/polished_basalt_top.png"), 0xff636264, false)
        });
        allTemplates.put("minecraft:polished_blackstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_blackstone_bricks.png"), 0xff302a31, false)
        });
        allTemplates.put("minecraft:polished_blackstone_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/polished_blackstone_bricks.png"), 0xff302a31, false)
        });
        allTemplates.put("minecraft:polished_blackstone_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/polished_blackstone_bricks.png"), 0xff302a31, false)
        });
        allTemplates.put("minecraft:polished_blackstone_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BRICK_WALL).build(), new TexPathBlockIcon("blocks/polished_blackstone_bricks.png"), 0xff302a31, false)
        });
        allTemplates.put("minecraft:polished_blackstone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BRICKS).build(), new TexPathBlockIcon("blocks/polished_blackstone_bricks.png"), 0xff302a31, false)
        });
        allTemplates.put("minecraft:polished_blackstone_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_BUTTON).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_SLAB).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_STAIRS).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_blackstone_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_BLACKSTONE_WALL).build(), new TexPathBlockIcon("blocks/polished_blackstone.png"), 0xff353038, false)
        });
        allTemplates.put("minecraft:polished_cinnabar", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_CINNABAR).build(), new TexPathBlockIcon("blocks/polished_cinnabar.png"), 0xffa63a3a, false)
        });
        allTemplates.put("minecraft:polished_cinnabar_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_CINNABAR_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_cinnabar.png"), 0xffa63a3a, false)
        });
        allTemplates.put("minecraft:polished_cinnabar_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_CINNABAR_SLAB).build(), new TexPathBlockIcon("blocks/polished_cinnabar.png"), 0xffa63a3a, false)
        });
        allTemplates.put("minecraft:polished_cinnabar_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_CINNABAR_STAIRS).build(), new TexPathBlockIcon("blocks/polished_cinnabar.png"), 0xffa63a3a, false)
        });
        allTemplates.put("minecraft:polished_cinnabar_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_CINNABAR_WALL).build(), new TexPathBlockIcon("blocks/polished_cinnabar.png"), 0xffa63a3a, false)
        });
        allTemplates.put("minecraft:polished_deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DEEPSLATE).build(), new TexPathBlockIcon("blocks/polished_deepslate.png"), 0xff484849, false)
        });
        allTemplates.put("minecraft:polished_deepslate_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DEEPSLATE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_deepslate.png"), 0xff484849, false)
        });
        allTemplates.put("minecraft:polished_deepslate_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DEEPSLATE_SLAB).build(), new TexPathBlockIcon("blocks/polished_deepslate.png"), 0xff484849, false)
        });
        allTemplates.put("minecraft:polished_deepslate_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DEEPSLATE_STAIRS).build(), new TexPathBlockIcon("blocks/polished_deepslate.png"), 0xff484849, false)
        });
        allTemplates.put("minecraft:polished_deepslate_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DEEPSLATE_WALL).build(), new TexPathBlockIcon("blocks/polished_deepslate.png"), 0xff484849, false)
        });
        allTemplates.put("minecraft:polished_diorite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DIORITE).build(), new TexPathBlockIcon("blocks/polished_diorite.png"), 0xffc0c1c2, false)
        });
        allTemplates.put("minecraft:polished_diorite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DIORITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_diorite.png"), 0xffc0c1c2, false)
        });
        allTemplates.put("minecraft:polished_diorite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DIORITE_SLAB).build(), new TexPathBlockIcon("blocks/polished_diorite.png"), 0xffc0c1c2, false)
        });
        allTemplates.put("minecraft:polished_diorite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_DIORITE_STAIRS).build(), new TexPathBlockIcon("blocks/polished_diorite.png"), 0xffc0c1c2, false)
        });
        allTemplates.put("minecraft:polished_granite", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_GRANITE).build(), new TexPathBlockIcon("blocks/polished_granite.png"), 0xff9a6a59, false)
        });
        allTemplates.put("minecraft:polished_granite_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_GRANITE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_granite.png"), 0xff9a6a59, false)
        });
        allTemplates.put("minecraft:polished_granite_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_GRANITE_SLAB).build(), new TexPathBlockIcon("blocks/polished_granite.png"), 0xff9a6a59, false)
        });
        allTemplates.put("minecraft:polished_granite_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_GRANITE_STAIRS).build(), new TexPathBlockIcon("blocks/polished_granite.png"), 0xff9a6a59, false)
        });
        allTemplates.put("minecraft:polished_sulfur", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_SULFUR).build(), new TexPathBlockIcon("blocks/polished_sulfur.png"), 0xffe0d06a, false)
        });
        allTemplates.put("minecraft:polished_sulfur_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_SULFUR_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_sulfur.png"), 0xffe0d06a, false)
        });
        allTemplates.put("minecraft:polished_sulfur_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_SULFUR_SLAB).build(), new TexPathBlockIcon("blocks/polished_sulfur.png"), 0xffe0d06a, false)
        });
        allTemplates.put("minecraft:polished_sulfur_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_SULFUR_STAIRS).build(), new TexPathBlockIcon("blocks/polished_sulfur.png"), 0xffe0d06a, false)
        });
        allTemplates.put("minecraft:polished_sulfur_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_SULFUR_WALL).build(), new TexPathBlockIcon("blocks/polished_sulfur.png"), 0xffe0d06a, false)
        });
        allTemplates.put("minecraft:polished_tuff", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_TUFF).build(), new TexPathBlockIcon("blocks/polished_tuff.png"), 0xff616863, false)
        });
        allTemplates.put("minecraft:polished_tuff_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_TUFF_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/polished_tuff.png"), 0xff616863, false)
        });
        allTemplates.put("minecraft:polished_tuff_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_TUFF_SLAB).build(), new TexPathBlockIcon("blocks/polished_tuff.png"), 0xff616863, false)
        });
        allTemplates.put("minecraft:polished_tuff_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_TUFF_STAIRS).build(), new TexPathBlockIcon("blocks/polished_tuff.png"), 0xff616863, false)
        });
        allTemplates.put("minecraft:polished_tuff_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POLISHED_TUFF_WALL).build(), new TexPathBlockIcon("blocks/polished_tuff.png"), 0xff616863, false)
        });
        allTemplates.put("minecraft:poppy", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POPPY).build(), new TexPathBlockIcon("blocks/poppy.png"), 0xff804025, false)
        });
        allTemplates.put("minecraft:potent_sulfur", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POTENT_SULFUR).build(), new TexPathBlockIcon("blocks/potent_sulfur.png"), 0xffbfe04a, false)
        });
        allTemplates.put("minecraft:powder_snow", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_POWDER_SNOW).build(), new TexPathBlockIcon("blocks/powder_snow.png"), 0xfff8fdfd, false)
        });
        allTemplates.put("minecraft:prismarine_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/prismarine_bricks.png"), 0xff63a08f, false)
        });
        allTemplates.put("minecraft:prismarine_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/prismarine_bricks.png"), 0xff63a08f, false)
        });
        allTemplates.put("minecraft:prismarine_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_BRICKS).build(), new TexPathBlockIcon("blocks/prismarine_bricks.png"), 0xff63a08f, false)
        });
        allTemplates.put("minecraft:prismarine_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/prismarine.png"), 0xff639c97, false)
        });
        allTemplates.put("minecraft:prismarine_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_SLAB).build(), new TexPathBlockIcon("blocks/prismarine.png"), 0xff639c97, false)
        });
        allTemplates.put("minecraft:prismarine_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PRISMARINE_WALL).build(), new TexPathBlockIcon("blocks/prismarine.png"), 0xff639c97, false)
        });
        allTemplates.put("minecraft:purple_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_CANDLE).build(), new TexPathBlockIcon("blocks/purple_candle.png"), 0xff69229f, false)
        });
        allTemplates.put("minecraft:purple_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/purple_candle.png"), 0xff69229f, false)
        });
        allTemplates.put("minecraft:purple_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_CARPET).build(), new TexPathBlockIcon("blocks/purple_wool.png"), 0xff792aac, false)
        });
        allTemplates.put("minecraft:purple_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_CONCRETE).build(), new TexPathBlockIcon("blocks/purple_concrete.png"), 0xff641f9c, false)
        });
        allTemplates.put("minecraft:purple_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/purple_concrete_powder.png"), 0xff8337b1, false)
        });
        allTemplates.put("minecraft:purple_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/purple_shulker_box.png"), 0xff67209c, false)
        });
        allTemplates.put("minecraft:purple_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/purple_stained_glass.png"), 0x607f3fb2, false)
        });
        allTemplates.put("minecraft:purple_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/purple_stained_glass_pane_top.png"), 0x607a3dab, false)
        });
        allTemplates.put("minecraft:purple_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_TERRACOTTA).build(), new TexPathBlockIcon("blocks/purple_terracotta.png"), 0xff764656, false)
        });
        allTemplates.put("minecraft:purple_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPLE_WOOL).build(), new TexPathBlockIcon("blocks/purple_wool.png"), 0xff792aac, false)
        });
        allTemplates.put("minecraft:purpur_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPUR_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/purpur_block.png"), 0xffa679a6, false)
        });
        allTemplates.put("minecraft:purpur_pillar", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPUR_PILLAR).build(), new TexPathBlockIcon("blocks/purpur_pillar.png"), 0xffaa7eaa, false)
        });
        allTemplates.put("minecraft:purpur_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_PURPUR_SLAB).build(), new TexPathBlockIcon("blocks/purpur_block.png"), 0xffa679a6, false)
        });
        allTemplates.put("minecraft:quartz_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_QUARTZ_BRICKS).build(), new TexPathBlockIcon("blocks/quartz_bricks.png"), 0xffeae5dd, false)
        });
        allTemplates.put("minecraft:quartz_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_QUARTZ_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/quartz_block_top.png"), 0xffece9e2, false)
        });
        allTemplates.put("minecraft:quartz_pillar", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_QUARTZ_PILLAR).build(), new TexPathBlockIcon("blocks/quartz_pillar.png"), 0xffebe6e0, false)
        });
        allTemplates.put("minecraft:quartz_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_QUARTZ_SLAB).build(), new TexPathBlockIcon("blocks/quartz_block_top.png"), 0xffece9e2, false)
        });
        allTemplates.put("minecraft:raw_copper_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RAW_COPPER_BLOCK).build(), new TexPathBlockIcon("blocks/raw_copper_block.png"), 0xff9a694f, false)
        });
        allTemplates.put("minecraft:raw_gold_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RAW_GOLD_BLOCK).build(), new TexPathBlockIcon("blocks/raw_gold_block.png"), 0xffdda92e, false)
        });
        allTemplates.put("minecraft:raw_iron_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RAW_IRON_BLOCK).build(), new TexPathBlockIcon("blocks/raw_iron_block.png"), 0xffa6876b, false)
        });
        allTemplates.put("minecraft:red_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_CANDLE).build(), new TexPathBlockIcon("blocks/red_candle.png"), 0xff992624, false)
        });
        allTemplates.put("minecraft:red_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/red_candle.png"), 0xff992624, false)
        });
        allTemplates.put("minecraft:red_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_CARPET).build(), new TexPathBlockIcon("blocks/red_wool.png"), 0xffa02722, false)
        });
        allTemplates.put("minecraft:red_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_CONCRETE).build(), new TexPathBlockIcon("blocks/red_concrete.png"), 0xff8e2020, false)
        });
        allTemplates.put("minecraft:red_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/red_concrete_powder.png"), 0xffa83632, false)
        });
        allTemplates.put("minecraft:red_nether_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_NETHER_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/red_nether_bricks.png"), 0xff450709, false)
        });
        allTemplates.put("minecraft:red_nether_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_NETHER_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/red_nether_bricks.png"), 0xff450709, false)
        });
        allTemplates.put("minecraft:red_nether_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_NETHER_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/red_nether_bricks.png"), 0xff450709, false)
        });
        allTemplates.put("minecraft:red_nether_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_NETHER_BRICK_WALL).build(), new TexPathBlockIcon("blocks/red_nether_bricks.png"), 0xff450709, false)
        });
        allTemplates.put("minecraft:red_sand", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_SAND).build(), new TexPathBlockIcon("blocks/red_sand.png"), 0xffa95821, false)
        });
        allTemplates.put("minecraft:red_sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/red_sandstone.png"), 0xffba631d, false)
        });
        allTemplates.put("minecraft:red_sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/red_sandstone.png"), 0xffba631d, false)
        });
        allTemplates.put("minecraft:red_sandstone_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_SANDSTONE_WALL).build(), new TexPathBlockIcon("blocks/red_sandstone.png"), 0xffba631d, false)
        });
        allTemplates.put("minecraft:red_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/red_shulker_box.png"), 0xff8c1f1e, false)
        });
        allTemplates.put("minecraft:red_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/red_stained_glass.png"), 0x60993333, false)
        });
        allTemplates.put("minecraft:red_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/red_stained_glass_pane_top.png"), 0x60933030, false)
        });
        allTemplates.put("minecraft:red_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_TERRACOTTA).build(), new TexPathBlockIcon("blocks/red_terracotta.png"), 0xff8f3d2e, false)
        });
        allTemplates.put("minecraft:red_tulip", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_TULIP).build(), new TexPathBlockIcon("blocks/red_tulip.png"), 0xff598020, false)
        });
        allTemplates.put("minecraft:red_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RED_WOOL).build(), new TexPathBlockIcon("blocks/red_wool.png"), 0xffa02722, false)
        });
        allTemplates.put("minecraft:reinforced_deepslate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_REINFORCED_DEEPSLATE).build(), new TexPathBlockIcon("blocks/reinforced_deepslate_top.png"), 0xff50524e, false)
        });
        allTemplates.put("minecraft:resin_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BLOCK).build(), new TexPathBlockIcon("blocks/resin_block.png"), 0xffd96319, false)
        });
        allTemplates.put("minecraft:resin_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/resin_bricks.png"), 0xffcd5818, false)
        });
        allTemplates.put("minecraft:resin_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/resin_bricks.png"), 0xffcd5818, false)
        });
        allTemplates.put("minecraft:resin_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/resin_bricks.png"), 0xffcd5818, false)
        });
        allTemplates.put("minecraft:resin_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BRICK_WALL).build(), new TexPathBlockIcon("blocks/resin_bricks.png"), 0xffcd5818, false)
        });
        allTemplates.put("minecraft:resin_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_BRICKS).build(), new TexPathBlockIcon("blocks/resin_bricks.png"), 0xffcd5818, false)
        });
        allTemplates.put("minecraft:resin_clump", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESIN_CLUMP).build(), new TexPathBlockIcon("blocks/resin_clump.png"), 0xffdf6f1b, false)
        });
        allTemplates.put("minecraft:respawn_anchor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_RESPAWN_ANCHOR).build(), new TexPathBlockIcon("blocks/respawn_anchor_top.png"), 0xff4b1992, false)
        });
        allTemplates.put("minecraft:rose_bush", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ROSE_BUSH).build(), new TexPathBlockIcon("blocks/rose_bush_top.png"), 0xff834225, false)
        });
        allTemplates.put("minecraft:sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/sandstone.png"), 0xffd8cb9b, false)
        });
        allTemplates.put("minecraft:sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/sandstone.png"), 0xffd8cb9b, false)
        });
        allTemplates.put("minecraft:sandstone_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SANDSTONE_WALL).build(), new TexPathBlockIcon("blocks/sandstone.png"), 0xffd8cb9b, false)
        });
        allTemplates.put("minecraft:scaffolding", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCAFFOLDING).build(), new TexPathBlockIcon("blocks/scaffolding_top.png"), 0xffaa8349, false)
        });
        allTemplates.put("minecraft:sculk", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCULK).build(), new TexPathBlockIcon("blocks/sculk.png"), 0xff0c1d24, false)
        });
        allTemplates.put("minecraft:sculk_catalyst", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCULK_CATALYST).build(), new TexPathBlockIcon("blocks/sculk_catalyst_top.png"), 0xff0f1f26, false)
        });
        allTemplates.put("minecraft:sculk_sensor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCULK_SENSOR).build(), new TexPathBlockIcon("blocks/sculk_sensor_top.png"), 0xff074654, false)
        });
        allTemplates.put("minecraft:sculk_shrieker", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCULK_SHRIEKER).build(), new TexPathBlockIcon("blocks/sculk_shrieker_top.png"), 0xffc6cda9, false)
        });
        allTemplates.put("minecraft:sculk_vein", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SCULK_VEIN).build(), new TexPathBlockIcon("blocks/sculk_vein.png"), 0xff073039, false)
        });
        allTemplates.put("minecraft:sea_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SEA_LANTERN).build(), new TexPathBlockIcon("blocks/sea_lantern.png"), 0xffacc7be, false)
        });
        allTemplates.put("minecraft:short_dry_grass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SHORT_DRY_GRASS).build(), new TexPathBlockIcon("blocks/short_dry_grass.png"), 0xffbb9e6c, false)
        });
        allTemplates.put("minecraft:short_grass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SHORT_GRASS).build(), new TexPathBlockIcon("blocks/short_grass.png"), 0xff919191, false)
        });
        allTemplates.put("minecraft:shroomlight", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SHROOMLIGHT).build(), new TexPathBlockIcon("blocks/shroomlight.png"), 0xfff09246, false)
        });
        allTemplates.put("minecraft:skeleton_skull", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SKELETON_SKULL).build(), new TexPathBlockIcon("blocks/skeleton_skull.png"), 0xffcbcbbc, false)
        });
        allTemplates.put("minecraft:small_amethyst_bud", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMALL_AMETHYST_BUD).build(), new TexPathBlockIcon("blocks/small_amethyst_bud.png"), 0xff8363c0, false)
        });
        allTemplates.put("minecraft:small_dripleaf_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMALL_DRIPLEAF_BLOCK).build(), new TexPathBlockIcon("blocks/small_dripleaf_top.png"), 0xff5e772d, false)
        });
        allTemplates.put("minecraft:smithing_table", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMITHING_TABLE).build(), new TexPathBlockIcon("blocks/smithing_table_top.png"), 0xff393a46, false)
        });
        allTemplates.put("minecraft:smoker", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOKER).build(), new TexPathBlockIcon("blocks/smoker_top.png"), 0xff555351, false)
        });
        allTemplates.put("minecraft:smooth_basalt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_BASALT).build(), new TexPathBlockIcon("blocks/smooth_basalt.png"), 0xff48484e, false)
        });
    }
    private static void initGenerated6() {
        allTemplates.put("minecraft:smooth_quartz", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_QUARTZ).build(), new TexPathBlockIcon("blocks/quartz_block_bottom.png"), 0xffe7e4db, false)
        });
        allTemplates.put("minecraft:smooth_quartz_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_QUARTZ_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/quartz_block_bottom.png"), 0xffe7e4db, false)
        });
        allTemplates.put("minecraft:smooth_quartz_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_QUARTZ_SLAB).build(), new TexPathBlockIcon("blocks/quartz_block_bottom.png"), 0xffe7e4db, false)
        });
        allTemplates.put("minecraft:smooth_quartz_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_QUARTZ_STAIRS).build(), new TexPathBlockIcon("blocks/quartz_block_bottom.png"), 0xffe7e4db, false)
        });
        allTemplates.put("minecraft:smooth_red_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_RED_SANDSTONE).build(), new TexPathBlockIcon("blocks/red_sandstone_top.png"), 0xffa6551d, false)
        });
        allTemplates.put("minecraft:smooth_red_sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_RED_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/red_sandstone_top.png"), 0xffa6551d, false)
        });
        allTemplates.put("minecraft:smooth_red_sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_RED_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/red_sandstone_top.png"), 0xffa6551d, false)
        });
        allTemplates.put("minecraft:smooth_red_sandstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_RED_SANDSTONE_STAIRS).build(), new TexPathBlockIcon("blocks/red_sandstone_top.png"), 0xffa6551d, false)
        });
        allTemplates.put("minecraft:smooth_sandstone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_SANDSTONE).build(), new TexPathBlockIcon("blocks/sandstone_top.png"), 0xffdad29e, false)
        });
        allTemplates.put("minecraft:smooth_sandstone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_SANDSTONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/sandstone_top.png"), 0xffdad29e, false)
        });
        allTemplates.put("minecraft:smooth_sandstone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_SANDSTONE_SLAB).build(), new TexPathBlockIcon("blocks/sandstone_top.png"), 0xffdad29e, false)
        });
        allTemplates.put("minecraft:smooth_sandstone_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_SANDSTONE_STAIRS).build(), new TexPathBlockIcon("blocks/sandstone_top.png"), 0xffdad29e, false)
        });
        allTemplates.put("minecraft:smooth_stone", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_STONE).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:smooth_stone_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_STONE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:smooth_stone_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SMOOTH_STONE_SLAB).build(), new TexPathBlockIcon("blocks/smooth_stone_slab_side.png"), 0xffa7a7a7, false)
        });
        allTemplates.put("minecraft:sniffer_egg", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SNIFFER_EGG).build(), new TexPathBlockIcon("blocks/sniffer_egg_not_cracked_top.png"), 0xff876943, false)
        });
        allTemplates.put("minecraft:soul_campfire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SOUL_CAMPFIRE).build(), new TexPathBlockIcon("blocks/soul_campfire_fire.png"), 0xff4cc9cc, false)
        });
        allTemplates.put("minecraft:soul_fire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SOUL_FIRE).build(), new TexPathBlockIcon("blocks/soul_fire_0.png"), 0xff30bdc1, false)
        });
        allTemplates.put("minecraft:soul_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SOUL_LANTERN).build(), new TexPathBlockIcon("blocks/soul_lantern.png"), 0xff476372, false)
        });
        allTemplates.put("minecraft:soul_soil", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SOUL_SOIL).build(), new TexPathBlockIcon("blocks/soul_soil.png"), 0xff4b392e, false)
        });
        allTemplates.put("minecraft:soul_torch", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SOUL_TORCH).build(), new TexPathBlockIcon("blocks/soul_torch.png"), 0xff6d7359, false)
        });
        allTemplates.put("minecraft:spore_blossom", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPORE_BLOSSOM).build(), new TexPathBlockIcon("blocks/spore_blossom.png"), 0xffce609e, false)
        });
        allTemplates.put("minecraft:spruce_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_FENCE).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_leaves", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_LEAVES).build(), new TexPathBlockIcon("blocks/spruce_leaves.png"), 0xff7e7e7e, true)
        });
        allTemplates.put("minecraft:spruce_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_LOG).build(), new TexPathBlockIcon("blocks/spruce_log.png"), 0xff3a2510, false)
        });
        allTemplates.put("minecraft:spruce_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_PLANKS).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_sapling", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_SAPLING).build(), new TexPathBlockIcon("blocks/spruce_sapling.png"), 0xff2c3c24, false)
        });
        allTemplates.put("minecraft:spruce_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_SHELF).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_SLAB).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_WALL_SIGN).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:spruce_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SPRUCE_WOOD).build(), new TexPathBlockIcon("blocks/spruce_planks.png"), 0xff725430, false)
        });
        allTemplates.put("minecraft:standing_banner", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STANDING_BANNER).build(), new TexPathBlockIcon("blocks/white_wool.png"), 0xffe9ecec, false)
        });
        allTemplates.put("minecraft:stickyPistonArmCollision", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STICKYPISTONARMCOLLISION).build(), new TexPathBlockIcon("blocks/piston_side.png"), 0xff6a665f, false)
        });
        allTemplates.put("minecraft:sticky_piston_arm_collision", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STICKY_PISTON_ARM_COLLISION).build(), new TexPathBlockIcon("blocks/piston_side.png"), 0xff6a665f, false)
        });
        allTemplates.put("minecraft:stone_block_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BLOCK_SLAB).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stone_block_slab2", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BLOCK_SLAB2).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stone_block_slab3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BLOCK_SLAB3).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stone_block_slab4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BLOCK_SLAB4).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stone_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/stone_bricks.png"), 0xff7a797a, false)
        });
        allTemplates.put("minecraft:stone_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/stone_bricks.png"), 0xff7a797a, false)
        });
        allTemplates.put("minecraft:stone_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BRICK_WALL).build(), new TexPathBlockIcon("blocks/stone_bricks.png"), 0xff7a797a, false)
        });
        allTemplates.put("minecraft:stone_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_BRICKS).build(), new TexPathBlockIcon("blocks/stone_bricks.png"), 0xff7a797a, false)
        });
        allTemplates.put("minecraft:stone_slab3", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_SLAB3).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stone_slab4", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONE_SLAB4).build(), new TexPathBlockIcon("blocks/smooth_stone.png"), 0xff9e9e9e, false)
        });
        allTemplates.put("minecraft:stonecutter_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STONECUTTER_BLOCK).build(), new TexPathBlockIcon("blocks/stonecutter_top.png"), 0xff727474, false)
        });
        allTemplates.put("minecraft:stripped_acacia_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_ACACIA_WOOD).build(), new TexPathBlockIcon("blocks/stripped_acacia_log.png"), 0xffae5c3b, false)
        });
        allTemplates.put("minecraft:stripped_bamboo_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_BAMBOO_BLOCK).build(), new TexPathBlockIcon("blocks/stripped_bamboo_block.png"), 0xffc1ad50, false)
        });
        allTemplates.put("minecraft:stripped_birch_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_BIRCH_WOOD).build(), new TexPathBlockIcon("blocks/stripped_birch_log.png"), 0xffc4b076, false)
        });
        allTemplates.put("minecraft:stripped_cherry_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_CHERRY_LOG).build(), new TexPathBlockIcon("blocks/stripped_cherry_log.png"), 0xffd79194, false)
        });
        allTemplates.put("minecraft:stripped_cherry_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_CHERRY_WOOD).build(), new TexPathBlockIcon("blocks/stripped_cherry_log.png"), 0xffd79194, false)
        });
        allTemplates.put("minecraft:stripped_crimson_hyphae", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_CRIMSON_HYPHAE).build(), new TexPathBlockIcon("blocks/stripped_crimson_stem.png"), 0xff89395a, false)
        });
        allTemplates.put("minecraft:stripped_crimson_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_CRIMSON_STEM).build(), new TexPathBlockIcon("blocks/stripped_crimson_stem.png"), 0xff89395a, false)
        });
        allTemplates.put("minecraft:stripped_dark_oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_DARK_OAK_WOOD).build(), new TexPathBlockIcon("blocks/stripped_dark_oak_log.png"), 0xff483824, false)
        });
        allTemplates.put("minecraft:stripped_jungle_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_JUNGLE_WOOD).build(), new TexPathBlockIcon("blocks/stripped_jungle_log.png"), 0xffab8454, false)
        });
        allTemplates.put("minecraft:stripped_mangrove_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_MANGROVE_LOG).build(), new TexPathBlockIcon("blocks/stripped_mangrove_log.png"), 0xff77362f, false)
        });
        allTemplates.put("minecraft:stripped_mangrove_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_MANGROVE_WOOD).build(), new TexPathBlockIcon("blocks/stripped_mangrove_log.png"), 0xff77362f, false)
        });
        allTemplates.put("minecraft:stripped_oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_OAK_WOOD).build(), new TexPathBlockIcon("blocks/stripped_oak_log.png"), 0xffb19056, false)
        });
        allTemplates.put("minecraft:stripped_pale_oak_log", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_PALE_OAK_LOG).build(), new TexPathBlockIcon("blocks/stripped_pale_oak_log.png"), 0xfff5eeec, false)
        });
        allTemplates.put("minecraft:stripped_pale_oak_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_PALE_OAK_WOOD).build(), new TexPathBlockIcon("blocks/stripped_pale_oak_log.png"), 0xfff5eeec, false)
        });
        allTemplates.put("minecraft:stripped_spruce_wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_SPRUCE_WOOD).build(), new TexPathBlockIcon("blocks/stripped_spruce_log.png"), 0xff735934, false)
        });
        allTemplates.put("minecraft:stripped_warped_hyphae", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_WARPED_HYPHAE).build(), new TexPathBlockIcon("blocks/stripped_warped_stem.png"), 0xff399693, false)
        });
        allTemplates.put("minecraft:stripped_warped_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRIPPED_WARPED_STEM).build(), new TexPathBlockIcon("blocks/stripped_warped_stem.png"), 0xff399693, false)
        });
        allTemplates.put("minecraft:structure_void", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_STRUCTURE_VOID).build(), new TexPathBlockIcon("blocks/structure_void.png"), 0xff0b0000, false)
        });
        allTemplates.put("minecraft:sulfur", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR).build(), new TexPathBlockIcon("blocks/sulfur.png"), 0xffd9c95c, false)
        });
        allTemplates.put("minecraft:sulfur_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/sulfur_bricks.png"), 0xffb9a83a, false)
        });
        allTemplates.put("minecraft:sulfur_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/sulfur_bricks.png"), 0xffb9a83a, false)
        });
        allTemplates.put("minecraft:sulfur_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/sulfur_bricks.png"), 0xffb9a83a, false)
        });
        allTemplates.put("minecraft:sulfur_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_BRICK_WALL).build(), new TexPathBlockIcon("blocks/sulfur_bricks.png"), 0xffb9a83a, false)
        });
        allTemplates.put("minecraft:sulfur_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_BRICKS).build(), new TexPathBlockIcon("blocks/sulfur_bricks.png"), 0xffb9a83a, false)
        });
        allTemplates.put("minecraft:sulfur_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/sulfur.png"), 0xffd9c95c, false)
        });
        allTemplates.put("minecraft:sulfur_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_SLAB).build(), new TexPathBlockIcon("blocks/sulfur.png"), 0xffd9c95c, false)
        });
        allTemplates.put("minecraft:sulfur_spike", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_SPIKE).build(), new TexPathBlockIcon("blocks/sulfur_spike.png"), 0xffeade70, false)
        });
        allTemplates.put("minecraft:sulfur_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_STAIRS).build(), new TexPathBlockIcon("blocks/sulfur.png"), 0xffd9c95c, false)
        });
        allTemplates.put("minecraft:sulfur_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SULFUR_WALL).build(), new TexPathBlockIcon("blocks/sulfur.png"), 0xffd9c95c, false)
        });
        allTemplates.put("minecraft:sunflower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SUNFLOWER).build(), new TexPathBlockIcon("blocks/sunflower_top.png"), 0xff31811b, false)
        });
        allTemplates.put("minecraft:suspicious_gravel", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SUSPICIOUS_GRAVEL).build(), new TexPathBlockIcon("blocks/suspicious_gravel_0.png"), 0xff817d7c, false)
        });
        allTemplates.put("minecraft:suspicious_sand", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SUSPICIOUS_SAND).build(), new TexPathBlockIcon("blocks/suspicious_sand_0.png"), 0xffd9cc9f, false)
        });
        allTemplates.put("minecraft:sweet_berry_bush", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_SWEET_BERRY_BUSH).build(), new TexPathBlockIcon("blocks/sweet_berry_bush_stage0.png"), 0xff2a5938, false)
        });
        allTemplates.put("minecraft:tall_dry_grass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TALL_DRY_GRASS).build(), new TexPathBlockIcon("blocks/tall_dry_grass.png"), 0xffc4ab7a, false)
        });
        allTemplates.put("minecraft:tall_grass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TALL_GRASS).build(), new TexPathBlockIcon("blocks/tall_grass_top.png"), 0xff979597, false)
        });
        allTemplates.put("minecraft:target", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TARGET).build(), new TexPathBlockIcon("blocks/target_top.png"), 0xffe2aa9d, false)
        });
        allTemplates.put("minecraft:tinted_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TINTED_GLASS).build(), new TexPathBlockIcon("blocks/tinted_glass.png"), 0x602b262d, false)
        });
        allTemplates.put("minecraft:torchflower", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TORCHFLOWER).build(), new TexPathBlockIcon("blocks/torchflower.png"), 0xff64654d, false)
        });
        allTemplates.put("minecraft:torchflower_crop", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TORCHFLOWER_CROP).build(), new TexPathBlockIcon("blocks/torchflower_crop_stage0.png"), 0xff1c6143, false)
        });
        allTemplates.put("minecraft:trial_spawner", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TRIAL_SPAWNER).build(), new TexPathBlockIcon("blocks/trial_spawner_bottom.png"), 0xff293b4c, false)
        });
        allTemplates.put("minecraft:trip_wire", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TRIP_WIRE).build(), new TexPathBlockIcon("blocks/trip_wire.png"), 0xff919191, false)
        });
        allTemplates.put("minecraft:tube_coral", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUBE_CORAL).build(), new TexPathBlockIcon("blocks/tube_coral.png"), 0xff2f53c5, false)
        });
        allTemplates.put("minecraft:tube_coral_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUBE_CORAL_BLOCK).build(), new TexPathBlockIcon("blocks/tube_coral_block.png"), 0xff3157ce, false)
        });
        allTemplates.put("minecraft:tube_coral_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUBE_CORAL_FAN).build(), new TexPathBlockIcon("blocks/tube_coral_fan.png"), 0xff325bd0, false)
        });
        allTemplates.put("minecraft:tube_coral_wall_fan", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUBE_CORAL_WALL_FAN).build(), new TexPathBlockIcon("blocks/tube_coral_fan.png"), 0xff325bd0, false)
        });
        allTemplates.put("minecraft:tuff", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF).build(), new TexPathBlockIcon("blocks/tuff.png"), 0xff6c6d66, false)
        });
        allTemplates.put("minecraft:tuff_brick_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_BRICK_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/tuff_bricks.png"), 0xff62665f, false)
        });
        allTemplates.put("minecraft:tuff_brick_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_BRICK_SLAB).build(), new TexPathBlockIcon("blocks/tuff_bricks.png"), 0xff62665f, false)
        });
        allTemplates.put("minecraft:tuff_brick_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_BRICK_STAIRS).build(), new TexPathBlockIcon("blocks/tuff_bricks.png"), 0xff62665f, false)
        });
        allTemplates.put("minecraft:tuff_brick_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_BRICK_WALL).build(), new TexPathBlockIcon("blocks/tuff_bricks.png"), 0xff62665f, false)
        });
        allTemplates.put("minecraft:tuff_bricks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_BRICKS).build(), new TexPathBlockIcon("blocks/tuff_bricks.png"), 0xff62665f, false)
        });
        allTemplates.put("minecraft:tuff_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/tuff.png"), 0xff6c6d66, false)
        });
        allTemplates.put("minecraft:tuff_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_SLAB).build(), new TexPathBlockIcon("blocks/tuff.png"), 0xff6c6d66, false)
        });
        allTemplates.put("minecraft:tuff_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_STAIRS).build(), new TexPathBlockIcon("blocks/tuff.png"), 0xff6c6d66, false)
        });
        allTemplates.put("minecraft:tuff_wall", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TUFF_WALL).build(), new TexPathBlockIcon("blocks/tuff.png"), 0xff6c6d66, false)
        });
        allTemplates.put("minecraft:turtle_egg", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TURTLE_EGG).build(), new TexPathBlockIcon("blocks/turtle_egg.png"), 0xffe4e2bf, false)
        });
        allTemplates.put("minecraft:twisting_vines", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_TWISTING_VINES).build(), new TexPathBlockIcon("blocks/twisting_vines.png"), 0xff148f7c, false)
        });
        allTemplates.put("minecraft:underwater_tnt", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_UNDERWATER_TNT).build(), new TexPathBlockIcon("blocks/tnt_side.png"), 0x80a95c47, false)
        });
        allTemplates.put("minecraft:undyed_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_UNDYED_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/shulker_box.png"), 0xff8b608b, false)
        });
        allTemplates.put("minecraft:unknown", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_UNKNOWN).build(), new TexPathBlockIcon("blocks/unknown.png"), 0xff808080, false)
        });
        allTemplates.put("minecraft:vault", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_VAULT).build(), new TexPathBlockIcon("blocks/vault_top.png"), 0xff36454f, false)
        });
        allTemplates.put("minecraft:verdant_froglight", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_VERDANT_FROGLIGHT).build(), new TexPathBlockIcon("blocks/verdant_froglight_top.png"), 0xffe5f4e4, false)
        });
        allTemplates.put("minecraft:wall_banner", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WALL_BANNER).build(), new TexPathBlockIcon("blocks/white_wool.png"), 0xffe9ecec, false)
        });
        allTemplates.put("minecraft:warped_button", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_BUTTON).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_DOOR).build(), new TexPathBlockIcon("blocks/warped_door_top.png"), 0xff2c7e78, false)
        });
        allTemplates.put("minecraft:warped_double_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_DOUBLE_SLAB).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_fence", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_FENCE).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_fence_gate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_FENCE_GATE).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_fungus", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_FUNGUS).build(), new TexPathBlockIcon("blocks/warped_fungus.png"), 0xff4a6d57, false)
        });
        allTemplates.put("minecraft:warped_hanging_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_HANGING_SIGN).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_hyphae", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_HYPHAE).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_nylium", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_NYLIUM).build(), new TexPathBlockIcon("blocks/warped_nylium.png"), 0xff2b7265, false)
        });
        allTemplates.put("minecraft:warped_planks", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_PLANKS).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_pressure_plate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_PRESSURE_PLATE).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_roots", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_ROOTS).build(), new TexPathBlockIcon("blocks/warped_roots.png"), 0xff148a7c, false)
        });
        allTemplates.put("minecraft:warped_shelf", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_SHELF).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_SLAB).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_STAIRS).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_standing_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_STANDING_SIGN).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_stem", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_STEM).build(), new TexPathBlockIcon("blocks/warped_stem.png"), 0xff3a3a4d, false)
        });
        allTemplates.put("minecraft:warped_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_TRAPDOOR).build(), new TexPathBlockIcon("blocks/warped_trapdoor.png"), 0xff2f776f, false)
        });
        allTemplates.put("minecraft:warped_wall_sign", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_WALL_SIGN).build(), new TexPathBlockIcon("blocks/warped_planks.png"), 0xff2b6863, false)
        });
        allTemplates.put("minecraft:warped_wart_block", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WARPED_WART_BLOCK).build(), new TexPathBlockIcon("blocks/warped_wart_block.png"), 0xff167779, false)
        });
        allTemplates.put("minecraft:waxed_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/chiseled_copper.png"), 0xffb86449, false)
        });
        allTemplates.put("minecraft:waxed_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:waxed_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/copper_bars.png"), 0xff9b5037, false)
        });
        allTemplates.put("minecraft:waxed_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/copper_bulb.png"), 0xff9c5639, false)
        });
        allTemplates.put("minecraft:waxed_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/copper_chain.png"), 0xff974f36, false)
        });
        allTemplates.put("minecraft:waxed_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:waxed_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/copper_door_top.png"), 0xffc06d52, false)
        });
        allTemplates.put("minecraft:waxed_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/copper_block.png"), 0xffc06b4f, false)
        });
        allTemplates.put("minecraft:waxed_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/copper_grate.png"), 0xffbf6b4f, false)
        });
        allTemplates.put("minecraft:waxed_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/copper_lantern.png"), 0xff9e6c4b, false)
        });
        allTemplates.put("minecraft:waxed_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/copper_trapdoor.png"), 0xffbe6a4f, false)
        });
        allTemplates.put("minecraft:waxed_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:waxed_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:waxed_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:waxed_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/cut_copper.png"), 0xffbf6a50, false)
        });
        allTemplates.put("minecraft:waxed_exposed_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/exposed_chiseled_copper.png"), 0xff9a7764, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/exposed_copper_bars.png"), 0xff866b59, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/exposed_copper_bulb.png"), 0xff876b59, false)
        });
    }
    private static void initGenerated7() {
        allTemplates.put("minecraft:waxed_exposed_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/exposed_copper_chain.png"), 0xff7e6553, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/exposed_copper_door_top.png"), 0xffa47b6a, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/exposed_copper.png"), 0xffa17d67, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/exposed_copper_grate.png"), 0xffa17d68, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/exposed_copper_lantern.png"), 0xff948368, false)
        });
        allTemplates.put("minecraft:waxed_exposed_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/exposed_copper_trapdoor.png"), 0xffa17d68, false)
        });
        allTemplates.put("minecraft:waxed_exposed_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:waxed_exposed_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:waxed_exposed_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:waxed_exposed_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/exposed_cut_copper.png"), 0xff9a7965, false)
        });
        allTemplates.put("minecraft:waxed_exposed_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_EXPOSED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/exposed_lightning_rod.png"), 0xff9f7867, false)
        });
        allTemplates.put("minecraft:waxed_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/lightning_rod.png"), 0xffc46f53, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_chiseled_copper.png"), 0xff53a184, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/oxidized_copper_bars.png"), 0xff407a64, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/oxidized_copper_bulb.png"), 0xff46846d, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/oxidized_copper_chain.png"), 0xff3d7663, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/oxidized_copper_door_top.png"), 0xff52a084, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/oxidized_copper.png"), 0xff52a284, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/oxidized_copper_grate.png"), 0xff52a183, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/oxidized_copper_lantern.png"), 0xff4e8a6f, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/oxidized_copper_trapdoor.png"), 0xff53a184, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/oxidized_cut_copper.png"), 0xff4f997e, false)
        });
        allTemplates.put("minecraft:waxed_oxidized_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_OXIDIZED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/oxidized_lightning_rod.png"), 0xff4f9a7f, false)
        });
        allTemplates.put("minecraft:waxed_weathered_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/weathered_chiseled_copper.png"), 0xff68966f, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/weathered_copper_bars.png"), 0xff547b5e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/weathered_copper_bulb.png"), 0xff5c7e63, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/weathered_copper_chain.png"), 0xff486c5b, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/weathered_copper_door_top.png"), 0xff6e966d, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/weathered_copper_grate.png"), 0xff6a986e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/weathered_copper_lantern.png"), 0xff5f8563, false)
        });
        allTemplates.put("minecraft:waxed_weathered_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/weathered_copper_trapdoor.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:waxed_weathered_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:waxed_weathered_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:waxed_weathered_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:waxed_weathered_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:waxed_weathered_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WAXED_WEATHERED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/weathered_lightning_rod.png"), 0xff618e69, false)
        });
        allTemplates.put("minecraft:weathered_chiseled_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_CHISELED_COPPER).build(), new TexPathBlockIcon("blocks/weathered_chiseled_copper.png"), 0xff68966f, false)
        });
        allTemplates.put("minecraft:weathered_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:weathered_copper_bars", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_BARS).build(), new TexPathBlockIcon("blocks/weathered_copper_bars.png"), 0xff547b5e, false)
        });
        allTemplates.put("minecraft:weathered_copper_bulb", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_BULB).build(), new TexPathBlockIcon("blocks/weathered_copper_bulb.png"), 0xff5c7e63, false)
        });
        allTemplates.put("minecraft:weathered_copper_chain", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_CHAIN).build(), new TexPathBlockIcon("blocks/weathered_copper_chain.png"), 0xff486c5b, false)
        });
        allTemplates.put("minecraft:weathered_copper_chest", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_CHEST).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:weathered_copper_door", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_DOOR).build(), new TexPathBlockIcon("blocks/weathered_copper_door_top.png"), 0xff6e966d, false)
        });
        allTemplates.put("minecraft:weathered_copper_golem_statue", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_GOLEM_STATUE).build(), new TexPathBlockIcon("blocks/weathered_copper.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:weathered_copper_grate", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_GRATE).build(), new TexPathBlockIcon("blocks/weathered_copper_grate.png"), 0xff6a986e, false)
        });
        allTemplates.put("minecraft:weathered_copper_lantern", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_LANTERN).build(), new TexPathBlockIcon("blocks/weathered_copper_lantern.png"), 0xff5f8563, false)
        });
        allTemplates.put("minecraft:weathered_copper_trapdoor", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_COPPER_TRAPDOOR).build(), new TexPathBlockIcon("blocks/weathered_copper_trapdoor.png"), 0xff6c996e, false)
        });
        allTemplates.put("minecraft:weathered_cut_copper", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_CUT_COPPER).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:weathered_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:weathered_cut_copper_stairs", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_CUT_COPPER_STAIRS).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:weathered_double_cut_copper_slab", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_DOUBLE_CUT_COPPER_SLAB).build(), new TexPathBlockIcon("blocks/weathered_cut_copper.png"), 0xff6d916b, false)
        });
        allTemplates.put("minecraft:weathered_lightning_rod", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEATHERED_LIGHTNING_ROD).build(), new TexPathBlockIcon("blocks/weathered_lightning_rod.png"), 0xff618e69, false)
        });
        allTemplates.put("minecraft:weeping_vines", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WEEPING_VINES).build(), new TexPathBlockIcon("blocks/weeping_vines.png"), 0xff680100, false)
        });
        allTemplates.put("minecraft:wet_sponge", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WET_SPONGE).build(), new TexPathBlockIcon("blocks/wet_sponge.png"), 0xffabb546, false)
        });
        allTemplates.put("minecraft:white_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_CANDLE).build(), new TexPathBlockIcon("blocks/white_candle.png"), 0xffd2d8d9, false)
        });
        allTemplates.put("minecraft:white_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/white_candle.png"), 0xffd2d8d9, false)
        });
        allTemplates.put("minecraft:white_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_CARPET).build(), new TexPathBlockIcon("blocks/white_wool.png"), 0xffe9ecec, false)
        });
        allTemplates.put("minecraft:white_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_CONCRETE).build(), new TexPathBlockIcon("blocks/white_concrete.png"), 0xffcfd5d6, false)
        });
        allTemplates.put("minecraft:white_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/white_concrete_powder.png"), 0xffe1e3e3, false)
        });
        allTemplates.put("minecraft:white_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/white_shulker_box.png"), 0xffd7dcdd, false)
        });
        allTemplates.put("minecraft:white_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/white_stained_glass.png"), 0x60ffffff, false)
        });
        allTemplates.put("minecraft:white_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/white_stained_glass_pane_top.png"), 0x60f6f6f6, false)
        });
        allTemplates.put("minecraft:white_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_TERRACOTTA).build(), new TexPathBlockIcon("blocks/white_terracotta.png"), 0xffd1b2a1, false)
        });
        allTemplates.put("minecraft:white_tulip", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_TULIP).build(), new TexPathBlockIcon("blocks/white_tulip.png"), 0xff5da447, false)
        });
        allTemplates.put("minecraft:white_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WHITE_WOOL).build(), new TexPathBlockIcon("blocks/white_wool.png"), 0xffe9ecec, false)
        });
        allTemplates.put("minecraft:wildflowers", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WILDFLOWERS).build(), new TexPathBlockIcon("blocks/wildflowers.png"), 0xffedd575, false)
        });
        allTemplates.put("minecraft:wither_rose", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WITHER_ROSE).build(), new TexPathBlockIcon("blocks/wither_rose.png"), 0xff292c17, false)
        });
        allTemplates.put("minecraft:wither_skeleton_skull", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WITHER_SKELETON_SKULL).build(), new TexPathBlockIcon("blocks/wither_skeleton_skull.png"), 0xff2f2f2f, false)
        });
        allTemplates.put("minecraft:wood", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_WOOD).build(), new TexPathBlockIcon("blocks/oak_log.png"), 0xff6d5532, false)
        });
        allTemplates.put("minecraft:yellow_candle", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_CANDLE).build(), new TexPathBlockIcon("blocks/yellow_candle.png"), 0xffd1a432, false)
        });
        allTemplates.put("minecraft:yellow_candle_cake", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_CANDLE_CAKE).build(), new TexPathBlockIcon("blocks/yellow_candle.png"), 0xffd1a432, false)
        });
        allTemplates.put("minecraft:yellow_carpet", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_CARPET).build(), new TexPathBlockIcon("blocks/yellow_wool.png"), 0xfff8c527, false)
        });
        allTemplates.put("minecraft:yellow_concrete", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_CONCRETE).build(), new TexPathBlockIcon("blocks/yellow_concrete.png"), 0xfff0af15, false)
        });
        allTemplates.put("minecraft:yellow_concrete_powder", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_CONCRETE_POWDER).build(), new TexPathBlockIcon("blocks/yellow_concrete_powder.png"), 0xffe8c736, false)
        });
        allTemplates.put("minecraft:yellow_shulker_box", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_SHULKER_BOX).build(), new TexPathBlockIcon("blocks/yellow_shulker_box.png"), 0xfff8bc1d, false)
        });
        allTemplates.put("minecraft:yellow_stained_glass", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_STAINED_GLASS).build(), new TexPathBlockIcon("blocks/yellow_stained_glass.png"), 0x60e5e533, false)
        });
        allTemplates.put("minecraft:yellow_stained_glass_pane", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_STAINED_GLASS_PANE).build(), new TexPathBlockIcon("blocks/yellow_stained_glass_pane_top.png"), 0x60dddd30, false)
        });
        allTemplates.put("minecraft:yellow_terracotta", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_TERRACOTTA).build(), new TexPathBlockIcon("blocks/yellow_terracotta.png"), 0xffba8523, false)
        });
        allTemplates.put("minecraft:yellow_wool", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_YELLOW_WOOL).build(), new TexPathBlockIcon("blocks/yellow_wool.png"), 0xfff8c527, false)
        });
        allTemplates.put("minecraft:zombie_head", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.GEN_ZOMBIE_HEAD).build(), new TexPathBlockIcon("blocks/zombie_head.png"), 0xff548136, false)
        });
    }

    private static void initGenerated() {
        initGenerated0();
        initGenerated1();
        initGenerated2();
        initGenerated3();
        initGenerated4();
        initGenerated5();
        initGenerated6();
        initGenerated7();
    }
    // END GENERATED BLOCK TEMPLATES
    public static BlockTemplate[] getOfType(@NonNull String name) {
        if (!name.contains(":")) name = "minecraft:" + name;
        return allTemplates.get(name);
    }

    @NonNull
    public static BlockTemplate getBest(@NonNull Block block) {
        var type = block.getType();
        if (type == null || type == BlockType.UNKNOWN) return getUnknownBlockTemplate();
        BlockTemplate[] ofType = getOfType(type.getName());
        if (ofType == null || ofType.length == 0) return getUnknownBlockTemplate();
        List<BlockTemplate> candidates = Arrays.asList(ofType);
        for (int i = 0, limit = block.getType().getKnownProperties().length; i < limit; i++) {
            List<BlockTemplate> newCandidates = new ArrayList<>();
            for (var template : candidates) {
                if (Objects.equals(template.getBlock().getKnownProperties()[i], block.getKnownProperties()[i]))
                    newCandidates.add(template);
            }
            switch (newCandidates.size()) {
                case 0:                    // give up filtering based on this property
                    continue;
                case 1:                    // no longer an option
                    return newCandidates.get(0);
                default:                    // less candidates
                    candidates = newCandidates;
            }
        }
        return candidates.size() > 0 ? candidates.get(0) : getUnknownBlockTemplate();
    }

    public static Stream<BlockTemplate> getAll() {
        var stream = Arrays.stream(new BlockTemplate[0]);
        for (var templates : allTemplates.values())
            stream = Streams.concat(stream, Arrays.stream(templates));
        return stream;
    }

    @NonNull
    public static BlockTemplate getAirTemplate() {
        return getOfType("minecraft:air")[0];
    }

    @NonNull
    public static BlockTemplate getUnknownBlockTemplate() {
        return unknownBlockTemplate;
    }
}
