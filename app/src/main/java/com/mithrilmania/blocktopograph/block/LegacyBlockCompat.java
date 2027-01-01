package com.mithrilmania.blocktopograph.block;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.mithrilmania.blocktopograph.block.blockproperty.BlockProperty;
import com.mithrilmania.blocktopograph.block.icon.BlockIcon;
import com.mithrilmania.blocktopograph.block.icon.NoBlockIcon;
import com.mithrilmania.blocktopograph.block.icon.TexPathBlockIcon;
import com.mithrilmania.blocktopograph.nbt.convert.NBTConstants;
import com.mithrilmania.blocktopograph.nbt.tags.ByteTag;
import com.mithrilmania.blocktopograph.nbt.tags.CompoundTag;
import com.mithrilmania.blocktopograph.nbt.tags.DoubleTag;
import com.mithrilmania.blocktopograph.nbt.tags.FloatTag;
import com.mithrilmania.blocktopograph.nbt.tags.IntTag;
import com.mithrilmania.blocktopograph.nbt.tags.LongTag;
import com.mithrilmania.blocktopograph.nbt.tags.ShortTag;
import com.mithrilmania.blocktopograph.nbt.tags.StringTag;
import com.mithrilmania.blocktopograph.nbt.tags.Tag;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Bridges legacy numeric block representations (KnownBlockRepr / ListingBlock) and the
 * modern Block/BlockTemplate API, so that old world formats (v0.9 ~ v1.1) and legacy
 * palette entries ("val") can be read and edited.
 */
public final class LegacyBlockCompat {

    private static final Map<String, BlockTemplate> templateCache = new ConcurrentHashMap<>();

    private LegacyBlockCompat() {
    }

    @NonNull
    public static BlockTemplate toTemplate(@NonNull KnownBlockRepr repr) {
        String key = repr.name();
        BlockTemplate cached = templateCache.get(key);
        if (cached != null) return cached;
        Block block = buildBlock(repr);
        BlockIcon icon = repr.texPath != null ? new TexPathBlockIcon(repr.texPath) : new NoBlockIcon();
        String subName = (repr.subName == null || repr.subName.isEmpty()) ? null : repr.subName;
        BlockTemplate template = new BlockTemplate(subName, block, icon, repr.color, repr.hasBiomeShading);
        templateCache.put(key, template);
        return template;
    }

    @NonNull
    public static Block toBlock(@NonNull KnownBlockRepr repr) {
        return toTemplate(repr).getBlock();
    }

    @NonNull
    private static Block buildBlock(@NonNull KnownBlockRepr repr) {
        BlockTemplate[] templates = BlockTemplates.getOfType(repr.identifier);
        if (templates != null && templates.length > 0) {
            BlockTemplate best = templates[0];
            if (repr.subName != null && !repr.subName.isEmpty()) {
                for (BlockTemplate candidate : templates) {
                    if (repr.subName.equals(candidate.getSubName())) {
                        best = candidate;
                        break;
                    }
                }
            }
            if (best.getBlock() != null) return best.getBlock();
        }
        return new Block.Builder(repr.identifier).build();
    }

    /**
     * Converts a legacy palette entry ("name" + "val") to a modern Block.
     */
    @NonNull
    public static Block fromLegacyVal(@NonNull String name, int val) {
        KnownBlockRepr repr = KnownBlockRepr.getBlockNew(name, val);
        if (repr == null) {
            int id = KnownBlockRepr.resolve(name);
            if (id > 0 || "minecraft:air".equals(name)) {
                repr = KnownBlockRepr.getBestBlock(id, val);
            }
        }
        if (repr != null) return toBlock(repr);
        BlockType type = BlockType.get(name);
        if (type != null) return new Block.Builder(type).build();
        return new Block.Builder(name).build();
    }

    /**
     * Converts a modern Block to the closest legacy numeric block representation.
     */
    @NonNull
    public static KnownBlockRepr toLegacy(@NonNull Block block) {
        CompoundTag states = buildStates(block);
        OldBlock oldBlock = new OldBlock(new OldBlockType(block.getName()), states, block.getStateVersion());
        KnownBlockRepr repr = oldBlock.getLegacyBlock();
        if (repr != null && repr != KnownBlockRepr.B_0_0_AIR) return repr;
        KnownBlockRepr colored = resolveColoredLegacy(block.getName());
        if (colored != null) return colored;
        return repr != null ? repr : KnownBlockRepr.B_0_0_AIR;
    }

    private static final String[] COLOR_NAMES = {
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
    };

    private static final Map<String, String> COLORED_LEGACY_BASES = new java.util.HashMap<>();

    static {
        COLORED_LEGACY_BASES.put("wool", "minecraft:wool");
        COLORED_LEGACY_BASES.put("carpet", "minecraft:carpet");
        COLORED_LEGACY_BASES.put("concrete", "minecraft:concrete");
        COLORED_LEGACY_BASES.put("concrete_powder", "minecraft:concretePowder");
        COLORED_LEGACY_BASES.put("stained_glass", "minecraft:stained_glass");
        COLORED_LEGACY_BASES.put("stained_glass_pane", "minecraft:stained_glass_pane");
        COLORED_LEGACY_BASES.put("hard_stained_glass", "minecraft:hard_stained_glass");
        COLORED_LEGACY_BASES.put("hard_stained_glass_pane", "minecraft:hard_stained_glass_pane");
    }

    @Nullable
    private static KnownBlockRepr resolveColoredLegacy(@Nullable String name) {
        if (name == null) return null;
        String bare = name.startsWith("minecraft:") ? name.substring("minecraft:".length()) : name;
        for (int i = 0; i < COLOR_NAMES.length; i++) {
            String prefix = COLOR_NAMES[i] + "_";
            if (bare.startsWith(prefix)) {
                String base = COLORED_LEGACY_BASES.get(bare.substring(prefix.length()));
                if (base != null) {
                    KnownBlockRepr repr = KnownBlockRepr.getBlockNew(base, i);
                    if (repr != null) return repr;
                }
            }
        }
        return null;
    }

    @NonNull
    public static CompoundTag buildStates(@NonNull Block block) {
        ArrayList<Tag> tags = new ArrayList<>();
        BlockType type = block.getType();
        if (type != null && block.getKnownProperties() != null) {
            BlockProperty[] props = type.getKnownProperties();
            Object[] values = block.getKnownProperties();
            for (int i = 0; i < props.length && i < values.length; i++) {
                if (values[i] == null) continue;
                Tag tag = createTag(props[i].getName(), props[i].getType(), values[i]);
                if (tag != null) tags.add(tag);
            }
        }
        if (block.getCustomProperties() != null) {
            for (Map.Entry<String, Object> entry : block.getCustomProperties().entrySet()) {
                if (entry.getValue() == null) continue;
                Tag tag = createTag(entry.getKey(), null, entry.getValue());
                if (tag != null) tags.add(tag);
            }
        }
        return new CompoundTag("states", tags);
    }

    @Nullable
    public static Tag createTag(@NonNull String name, @Nullable NBTConstants.NBTType typeHint, @NonNull Object value) {
        NBTConstants.NBTType type = typeHint;
        if (type == null) {
            if (value instanceof Byte) type = NBTConstants.NBTType.BYTE;
            else if (value instanceof Short) type = NBTConstants.NBTType.SHORT;
            else if (value instanceof Integer) type = NBTConstants.NBTType.INT;
            else if (value instanceof Long) type = NBTConstants.NBTType.LONG;
            else if (value instanceof Float) type = NBTConstants.NBTType.FLOAT;
            else if (value instanceof Double) type = NBTConstants.NBTType.DOUBLE;
            else if (value instanceof String) type = NBTConstants.NBTType.STRING;
            else return null;
        }
        if (!(value instanceof Number) && !(value instanceof String)) {
            // A property value was deserialized with an unexpected representation; fall back to string.
            return new StringTag(name, String.valueOf(value));
        }
        switch (type) {
            case BYTE:
                return new ByteTag(name, value instanceof Number ? ((Number) value).byteValue() : Byte.parseByte(value.toString()));
            case SHORT:
                return new ShortTag(name, value instanceof Number ? ((Number) value).shortValue() : Short.parseShort(value.toString()));
            case INT:
                return new IntTag(name, value instanceof Number ? ((Number) value).intValue() : Integer.parseInt(value.toString()));
            case LONG:
                return new LongTag(name, value instanceof Number ? ((Number) value).longValue() : Long.parseLong(value.toString()));
            case FLOAT:
                return new FloatTag(name, value instanceof Number ? ((Number) value).floatValue() : Float.parseFloat(value.toString()));
            case DOUBLE:
                return new DoubleTag(name, value instanceof Number ? ((Number) value).doubleValue() : Double.parseDouble(value.toString()));
            case STRING:
                return new StringTag(name, String.valueOf(value));
            default:
                return new StringTag(name, String.valueOf(value));
        }
    }
}
