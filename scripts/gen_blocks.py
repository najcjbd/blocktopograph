#!/usr/bin/env python3
"""Generate BlockType / BlockTemplates entries for blocks missing from the app.

Inputs (not committed):
  --data-dir: a checkout of pmmp/BedrockData containing canonical_block_states.nbt
  --textures: a directory of vanilla Java block textures (e.g. PrismarineJS/minecraft-assets
              data/1.21.1/blocks) used to derive average colors and icons.

The script only appends to the generated sections of BlockType.java / BlockTemplates.java,
so it is safe to re-run after updating the inputs.
"""
import argparse
import json
import os
import re
import shutil
import struct
import sys

try:
    from PIL import Image
except ImportError:
    Image = None


# ---------------------------------------------------------------------------
# Bedrock network-little-endian NBT reader (canonical_block_states.nbt)
# ---------------------------------------------------------------------------
def _varint(data, pos):
    val = 0
    shift = 0
    while True:
        b = data[pos]
        pos += 1
        val |= (b & 0x7F) << shift
        if not (b & 0x80):
            break
        shift += 7
    return val, pos


def _zigzag(v):
    return (v >> 1) ^ -(v & 1)


def _read_payload(data, pos, tag):
    if tag == 1:
        return data[pos], pos + 1
    if tag == 2:
        return struct.unpack_from('<h', data, pos)[0], pos + 2
    if tag == 3:
        v, pos = _varint(data, pos)
        return _zigzag(v), pos
    if tag == 4:
        v, pos = _varint(data, pos)
        return _zigzag(v), pos
    if tag == 5:
        return struct.unpack_from('<f', data, pos)[0], pos + 4
    if tag == 6:
        return struct.unpack_from('<d', data, pos)[0], pos + 8
    if tag == 7:
        length, pos = _varint(data, pos)
        return data[pos:pos + length], pos + length
    if tag == 8:
        length, pos = _varint(data, pos)
        return data[pos:pos + length].decode('utf8', 'replace'), pos + length
    if tag == 9:
        elem = data[pos]
        pos += 1
        length, pos = _varint(data, pos)
        out = []
        for _ in range(length):
            v, pos = _read_payload(data, pos, elem)
            out.append(v)
        return out, pos
    if tag == 10:
        out = {}
        while True:
            t = data[pos]
            pos += 1
            if t == 0:
                break
            nlen, pos = _varint(data, pos)
            name = data[pos:pos + nlen].decode('utf8', 'replace')
            pos += nlen
            v, pos = _read_payload(data, pos, t)
            out[name] = v
        return out, pos
    if tag == 11:
        length, pos = _varint(data, pos)
        arr = []
        for _ in range(length):
            v, pos = _varint(data, pos)
            arr.append(_zigzag(v))
        return arr, pos
    if tag == 12:
        length, pos = _varint(data, pos)
        arr = []
        for _ in range(length):
            v, pos = _varint(data, pos)
            arr.append(_zigzag(v))
        return arr, pos
    raise ValueError('unknown NBT tag %d at %d' % (tag, pos))


def load_canonical_states(path):
    data = open(path, 'rb').read()
    pos = 0
    states = []
    while pos < len(data):
        tag = data[pos]
        pos += 1
        if tag == 0:
            continue
        nlen, pos = _varint(data, pos)
        pos += nlen
        value, pos = _read_payload(data, pos, tag)
        if isinstance(value, dict) and 'name' in value:
            states.append(value)
    by_name = {}
    for st in states:
        by_name.setdefault(st['name'], []).append(st)
    return by_name


# ---------------------------------------------------------------------------
# Texture lookup + color helpers
# ---------------------------------------------------------------------------
ASSET_VERSIONS = ['1.21.1', '1.21.4', '1.21.5', '1.21.6', '1.21.9', '1.21.11', '26.1']

REPLACEMENTS = [
    ('waxed_', ''),
    ('hard_', ''),
    ('darkoak', 'dark_oak'),
    ('trip_wire', 'tripwire'),
    ('frog_spawn', 'frogspawn'),
    ('glow_frame', 'glow_item_frame'),
]

ALIASES = {
    'petrified_oak': 'oak_planks',
    'normal_stone': 'stone',
    'smooth_quartz': 'quartz_block_bottom',
    'smooth_sandstone': 'sandstone_top',
    'smooth_red_sandstone': 'red_sandstone_top',
    'suspicious_sand': 'suspicious_sand_0',
    'suspicious_gravel': 'suspicious_gravel_0',
    'sniffer_egg': 'sniffer_egg_not_cracked_top',
    'pitcher_plant': 'pitcher_crop_top',
    'torchflower_crop': 'torchflower_crop_stage1',
    'cave_vines_body_with_berries': 'cave_vines_lit',
    'cave_vines_head_with_berries': 'cave_vines_lit',
    'sweet_berry_bush': 'sweet_berry_bush_stage3',
    'small_dripleaf_block': 'small_dripleaf_top',
    'pointed_dripstone': 'pointed_dripstone_up_base',
    'azalea_leaves_flowered': 'flowering_azalea_leaves',
    'soul_campfire': 'soul_campfire_fire',
    'lit_blast_furnace': 'blast_furnace_front_on',
    'lit_smoker': 'smoker_front_on',
    'lit_deepslate_redstone_ore': 'deepslate_redstone_ore',
    'frosted_ice': 'frosted_ice_0',
    'soul_fire': 'soul_fire_0',
    'underwater_tnt': 'tnt_side',
    'dried_ghast': 'dried_ghast_hydration_0_top',
    'pale_oak_standing_sign': 'pale_oak_planks',
    'pale_oak_wall_sign': 'pale_oak_planks',
    'pale_oak_hanging_sign': 'pale_oak_planks',
    'pale_oak_double_slab': 'pale_oak_planks',
    'pale_oak_slab': 'pale_oak_planks',
    'pale_oak_stairs': 'pale_oak_planks',
    'pale_oak_fence': 'pale_oak_planks',
    'pale_oak_fence_gate': 'pale_oak_planks',
    'pale_oak_button': 'pale_oak_planks',
    'pale_oak_pressure_plate': 'pale_oak_planks',
    'pale_oak_shelf': 'pale_oak_planks',
    'pale_oak_door': 'pale_oak_door_bottom',
    'pale_oak_wood': 'pale_oak_log',
    'pale_oak_sapling': 'pale_oak_sapling',
    'darkoak_standing_sign': 'dark_oak_planks',
    'darkoak_wall_sign': 'dark_oak_planks',
    'standing_banner': 'white_wool',
    'wall_banner': 'white_wool',
    'decorated_pot': 'flower_pot',
    'colored_torch_red': 'redstone_torch',
    'colored_torch_green': 'torch',
    'colored_torch_blue': 'soul_torch',
    'colored_torch_purple': 'torch',
    'bubble_column': 'water_still',
    'camera': 'observer_front',
    'chalkboard': 'black_concrete',
    'compound_creator': 'brewing_stand',
    'element_constructor': 'brewing_stand',
    'lab_table': 'crafting_table_front',
    'material_reducer': 'furnace_front',
    'invisible_bedrock': 'bedrock',
    'deprecated_anvil': 'anvil',
    'deprecated_purpur_block_1': 'purpur_block',
    'deprecated_purpur_block_2': 'purpur_block',
    'dirt_with_roots': 'rooted_dirt',
    'infested_stone': 'stone',
    'infested_cobblestone': 'cobblestone',
    'infested_stone_bricks': 'stone_bricks',
    'infested_mossy_stone_bricks': 'mossy_stone_bricks',
    'infested_cracked_stone_bricks': 'cracked_stone_bricks',
    'infested_chiseled_stone_bricks': 'chiseled_stone_bricks',
    'infested_deepslate': 'deepslate',
    'copper_golem_statue': 'copper_block',
    'exposed_copper_golem_statue': 'exposed_copper',
    'weathered_copper_golem_statue': 'weathered_copper',
    'oxidized_copper_golem_statue': 'oxidized_copper',
    'copper_chest': 'copper_block',
    'exposed_copper_chest': 'exposed_copper',
    'weathered_copper_chest': 'weathered_copper',
    'oxidized_copper_chest': 'oxidized_copper',
    'undyed_shulker_box': 'shulker_box',
    'piston_arm_collision': 'piston_side',
    'sticky_piston_arm_collision': 'piston_side',
    'moving_block': 'piston_top',
    'sulfur_brick': 'sulfur_bricks',
    'cinnabar_brick': 'cinnabar_bricks',
    'resin_brick': 'resin_bricks',
    'end_brick': 'end_stone_bricks',
    'copper': 'copper_block',
    'campfire': 'campfire_log',
}

# Vanilla Bedrock block names that appear in real worlds but are absent from the
# canonical block state dump (legacy names / short-lived aliases).
EXTRA_BLOCKS = {
    'minecraft:wood': 'oak_log',
    'minecraft:stone_block_slab': 'smooth_stone',
    'minecraft:stone_block_slab2': 'smooth_stone',
    'minecraft:stone_block_slab3': 'smooth_stone',
    'minecraft:stone_block_slab4': 'smooth_stone',
    'minecraft:double_stone_block_slab': 'smooth_stone',
    'minecraft:double_stone_block_slab2': 'smooth_stone',
    'minecraft:double_stone_block_slab3': 'smooth_stone',
    'minecraft:double_stone_block_slab4': 'smooth_stone',
    'minecraft:stone_slab3': 'smooth_stone',
    'minecraft:stone_slab4': 'smooth_stone',
    'minecraft:double_stone_slab4': 'smooth_stone',
    'minecraft:light_block': 'light_block',
    'minecraft:concrete_powder': 'white_concrete_powder',
    'minecraft:chain': 'chain',
    'minecraft:lava_cauldron': 'lava_still',
    'minecraft:stickyPistonArmCollision': 'piston_side',
    'minecraft:null': 'unknown',
}

SUFFIX_STRIP = sorted([
    '_wall', '_slab', '_double_slab', '_stairs', '_fence', '_fence_gate', '_door',
    '_trapdoor', '_button', '_pressure_plate', '_standing_sign', '_wall_sign',
    '_hanging_sign', '_ceiling_hanging_sign', '_shelf', '_carpet', '_concrete_powder',
    '_concrete', '_glazed_terracotta', '_terracotta', '_coral_wall_fan', '_coral_fan',
    '_coral_block', '_coral', '_wall_banner', '_banner', '_candle_cake', '_candle',
    '_cake', '_potted', '_pane', '_wall_post', '_bars', '_chest', '_chain', '_lantern',
    '_torch', '_post', '_gateway', '_spike', '_clump', '_block', '_bricks', '_brick',
    '_wood', '_hyphae', '_stem', '_log', '_leaves', '_sapling', '_mushroom_block',
    '_mushroom', '_glass', '_wool',
], key=len, reverse=True)

TEXTURE_SUFFIX_TRY = [
    '', '_top', '_side', '_front', '_still', '_base', '_bottom', '_inner', '_outer',
    '_0', '_stage0', '_stage3',
]

# Synthesised textures for blocks that have no vanilla Java texture (Bedrock-only /
# Education / newer features).  Values are (rgb, pattern, alpha).
SYNTH_TEXTURES = {
    'sulfur': ((0xd9, 0xc9, 0x5c), 'solid', 0xff),
    'sulfur_bricks': ((0xc9, 0xb8, 0x4a), 'bricks', 0xff),
    'chiseled_sulfur': ((0xc2, 0xae, 0x45), 'chiseled', 0xff),
    'polished_sulfur': ((0xe0, 0xd0, 0x6a), 'solid', 0xff),
    'potent_sulfur': ((0xbf, 0xe0, 0x4a), 'solid', 0xff),
    'sulfur_spike': ((0xe6, 0xd8, 0x6a), 'spike', 0xff),
    'cinnabar': ((0x9b, 0x2f, 0x2f), 'solid', 0xff),
    'cinnabar_bricks': ((0x8c, 0x2a, 0x2a), 'bricks', 0xff),
    'chiseled_cinnabar': ((0x7a, 0x22, 0x22), 'chiseled', 0xff),
    'polished_cinnabar': ((0xa6, 0x3a, 0x3a), 'solid', 0xff),
    'barrier': ((0xd0, 0x20, 0x20), 'cross', 0xc0),
    'allow': ((0x30, 0xb0, 0x30), 'cross', 0xc0),
    'deny': ((0xd0, 0x30, 0x30), 'cross', 0xc0),
    'client_request_placeholder_block': ((0x90, 0x50, 0xc0), 'checker', 0xff),
    'unknown': ((0x80, 0x80, 0x80), 'solid', 0xff),
    'light_block': ((0xff, 0xf0, 0xb0), 'solid', 0xc0),
    'creeper_head': ((0x4f, 0x9a, 0x3a), 'face', 0xff),
    'dragon_head': ((0x2a, 0x1a, 0x3a), 'face', 0xff),
    'piglin_head': ((0xe0, 0x9a, 0x8a), 'face', 0xff),
    'player_head': ((0xc9, 0x9a, 0x6e), 'face', 0xff),
    'skeleton_skull': ((0xd8, 0xd8, 0xc8), 'face', 0xff),
    'wither_skeleton_skull': ((0x33, 0x33, 0x33), 'face', 0xff),
    'zombie_head': ((0x5a, 0x8a, 0x3a), 'face', 0xff),
}

ELEMENT_CATEGORIES = [
    ('nonmetal', (0x4f, 0x9a, 0xd9), {1, 6, 7, 8, 15, 16, 34}),
    ('halogen', (0x7a, 0x6a, 0xd9), {9, 17, 35, 53, 85, 117}),
    ('noble', (0xb5, 0x4f, 0xd9), {2, 10, 18, 36, 54, 86, 118}),
    ('metalloid', (0x4f, 0xb5, 0x9a), {5, 14, 32, 33, 51, 52, 84}),
    ('post_transition', (0x8f, 0xb5, 0x6a), {13, 31, 49, 50, 81, 82, 83, 113, 114, 115, 116}),
    ('lanthanide', (0xd9, 0x4f, 0xb5), set(range(57, 72))),
    ('actinide', (0xb5, 0x4f, 0x8f), set(range(89, 104))),
    ('alkali', (0xd9, 0x4f, 0x4f), {3, 11, 19, 37, 55, 87}),
    ('alkaline', (0xd9, 0x8a, 0x4f), {4, 12, 20, 38, 56, 88}),
    ('transition', (0xd9, 0xc0, 0x4f), set(range(21, 31)) | set(range(39, 49)) | set(range(72, 81))),
]


def _variants(base):
    out = []
    seen = set()
    queue = [base]
    while queue:
        n = queue.pop(0)
        if not n or n in seen:
            continue
        seen.add(n)
        out.append(n)
        for old, new in REPLACEMENTS:
            if n.startswith(old):
                queue.append(new + n[len(old):])
        if n in ALIASES:
            queue.append(ALIASES[n])
        if n == 'double_cut_copper' or n.endswith('_double_cut_copper'):
            stem = '' if n == 'double_cut_copper' else n[:-len('_double_cut_copper')]
            queue.append((stem + '_' if stem else '') + 'cut_copper')
        if n.startswith('lit_'):
            queue.append(n[4:])
        for suf in SUFFIX_STRIP:
            if n.endswith(suf) and len(n) > len(suf):
                stem = n[:-len(suf)]
                queue.append(stem)
                for extra in ('_planks', '_block', '_bricks', '_stone', '_wood', '_log',
                              '_sign', '_chest', '_chain', 's'):
                    queue.append(stem + extra)
                if suf == '_carpet' and 'moss' not in n:
                    queue.append(stem + '_wool')
                elif suf == '_candle_cake':
                    queue.append(stem + '_candle')
                elif suf == '_coral_wall_fan':
                    queue.append(stem + '_coral_fan')
                elif suf in ('_standing_sign', '_wall_sign'):
                    queue.append(stem + '_planks')
                    queue.append(stem + '_sign')
                elif suf == '_hanging_sign':
                    queue.append(stem + '_planks')
                elif suf == '_hyphae':
                    queue.append(stem + '_stem')
                elif suf == '_shelf':
                    queue.append(stem + '_planks')
                elif suf == '_wood':
                    queue.append(stem + '_log')
                break
    return out


def _candidate_files(base):
    variants = _variants(base)
    out = []
    seen = set()
    for n in variants:
        for suf in TEXTURE_SUFFIX_TRY:
            fn = n + suf + '.png'
            if fn not in seen:
                seen.add(fn); out.append(fn)
    return out


_SYNTH_FILES = {b + '.png' for b in SYNTH_TEXTURES}
_SYNTH_FILES.update('element_' + c + '.png' for c, _, _ in ELEMENT_CATEGORIES)
_SYNTH_FILES.add('element_unknown.png')


def resolve_texture(name, search_dirs):
    base = name.split(':', 1)[-1]
    for fn in _candidate_files(base):
        if fn in _SYNTH_FILES:
            continue
        for d in search_dirs:
            p = os.path.join(d, fn)
            if os.path.isfile(p):
                return fn, p
    return None


def _element_category(num):
    for cat, rgb, numbers in ELEMENT_CATEGORIES:
        if num in numbers:
            return cat, rgb
    return 'unknown', (0x99, 0x99, 0x99)


def _synth_base(base):
    if base.startswith('element_') and base[8:].isdigit():
        return 'element_' + _element_category(int(base[8:]))[0]
    if base.startswith('light_block_'):
        return 'light_block'
    b = base
    for suf in ('_double_slab', '_slab', '_stairs', '_wall'):
        if b.endswith(suf):
            b = b[:-len(suf)]
            break
    if b in SYNTH_TEXTURES:
        return b
    if b.endswith('_brick') and (b + 's') in SYNTH_TEXTURES:
        return b + 's'
    return None


def _synth_spec(base):
    if base.startswith('element_'):
        cat = base[len('element_'):]
        for c, rgb, _ in ELEMENT_CATEGORIES:
            if c == cat:
                return rgb, 'solid', 0xff
        return (0x99, 0x99, 0x99), 'solid', 0xff
    return SYNTH_TEXTURES.get(base, ((0x80, 0x80, 0x80), 'solid', 0xff))


def ensure_synth_texture(assets_dir, base):
    if Image is None:
        raise RuntimeError('Pillow is required to generate texture ' + base)
    fname = base + '.png'
    path = os.path.join(assets_dir, fname)
    (r, g, b), pattern, alpha = _synth_spec(base)
    im = Image.new('RGBA', (16, 16), (r, g, b, alpha))
    px = im.load()
    if pattern == 'solid':
        for y in range(16):
            for x in range(16):
                d = ((x + y) & 1) * 6 - 3
                px[x, y] = (max(0, min(255, r + d)), max(0, min(255, g + d)), max(0, min(255, b + d)), alpha)
    elif pattern == 'bricks':
        mortar = (max(0, r - 45), max(0, g - 45), max(0, b - 45), alpha)
        for y in range(16):
            for x in range(16):
                row = y // 4
                off = 0 if row % 2 == 0 else 4
                if y % 4 == 3 or (x + off) % 8 == 7:
                    px[x, y] = mortar
                else:
                    d = ((x ^ y) & 1) * 8 - 4
                    px[x, y] = (max(0, min(255, r + d)), max(0, min(255, g + d)), max(0, min(255, b + d)), alpha)
    elif pattern == 'chiseled':
        dark = (max(0, r - 50), max(0, g - 50), max(0, b - 50), alpha)
        light = (min(255, r + 25), min(255, g + 25), min(255, b + 25), alpha)
        for y in range(16):
            for x in range(16):
                if x in (0, 15) or y in (0, 15):
                    px[x, y] = dark
                elif 3 <= x <= 12 and 3 <= y <= 12:
                    px[x, y] = light if (x in (3, 12) or y in (3, 12)) else (r, g, b, alpha)
    elif pattern == 'spike':
        for y in range(16):
            for x in range(16):
                d = (x * 11 + y * 5) % 24 - 12
                px[x, y] = (max(0, min(255, r + d)), max(0, min(255, g + d)), max(0, min(255, b + d)), alpha)
        for y in range(4, 16):
            half = max(0, (15 - y) // 3)
            for x in range(8 - half, 9 + half):
                px[x, y] = (min(255, r + 35), min(255, g + 35), min(255, b + 35), alpha)
    elif pattern == 'cross':
        for y in range(16):
            for x in range(16):
                if abs(x - y) <= 1 or abs(x + y - 15) <= 1:
                    px[x, y] = (min(255, r + 60), min(255, g + 60), min(255, b + 60), alpha)
                else:
                    px[x, y] = (r, g, b, alpha)
    elif pattern == 'checker':
        for y in range(16):
            for x in range(16):
                d = 28 if ((x // 4 + y // 4) & 1) else -28
                px[x, y] = (max(0, min(255, r + d)), max(0, min(255, g + d)), max(0, min(255, b + d)), alpha)
    elif pattern == 'face':
        dark = (25, 20, 20, 255)
        for y in range(16):
            for x in range(16):
                d = 10 if (x + y) % 5 == 0 else 0
                px[x, y] = (max(0, min(255, r - d)), max(0, min(255, g - d)), max(0, min(255, b - d)), alpha)
        for y in (5, 6):
            for x in (4, 5, 10, 11):
                px[x, y] = dark
        for x in range(5, 11):
            px[x, 11] = dark
    im.save(path)
    return fname, path


def average_color(path):
    if Image is None:
        return None
    try:
        im = Image.open(path).convert('RGBA')
    except Exception:
        return None
    im = im.resize((min(im.width, 64), min(im.height, 64)))
    pixels = list(im.getdata())
    total = [0, 0, 0]
    n = 0
    for r, g, b, a in pixels:
        if a < 32:
            continue
        total[0] += r
        total[1] += g
        total[2] += b
        n += 1
    if n == 0:
        return None
    return tuple(v // n for v in total)


FALLBACK_COLORS = [
    ('deepslate', (0x4a, 0x4a, 0x4f)),
    ('sculk', (0x0d, 0x2b, 0x2a)),
    ('copper', (0xc0, 0x6d, 0x4c)),
    ('mud', (0x4b, 0x3a, 0x2e)),
    ('mangrove', (0x76, 0x3b, 0x3d)),
    ('cherry', (0xe5, 0xa9, 0xb8)),
    ('pale_oak', (0xd6, 0xd2, 0xc6)),
    ('tuff', (0x6d, 0x6e, 0x62)),
    ('calcite', (0xdf, 0xe0, 0xdc)),
    ('amethyst', (0x9a, 0x6f, 0xd0)),
    ('dripstone', (0x86, 0x62, 0x5b)),
    ('pointed_dripstone', (0x86, 0x62, 0x5b)),
    ('azalea', (0x5f, 0x8a, 0x3c)),
    ('moss', (0x5a, 0x7a, 0x2e)),
    ('sulfur', (0xd9, 0xc9, 0x5c)),
    ('cinnabar', (0x9b, 0x2f, 0x2f)),
    ('resin', (0xd9, 0x7a, 0x24)),
    ('pink_petals', (0xe8, 0x9c, 0xb5)),
    ('pale_moss', (0x8a, 0x91, 0x84)),
    ('bamboo', (0x7a, 0x9c, 0x3a)),
    ('crimson', (0x7a, 0x2a, 0x3a)),
    ('warped', (0x2a, 0x7a, 0x74)),
    ('nether', (0x6b, 0x2a, 0x2a)),
    ('prismarine', (0x5a, 0x9a, 0x8a)),
    ('obsidian', (0x14, 0x0b, 0x21)),
    ('stone', (0x7a, 0x7a, 0x7a)),
    ('wood', (0x9c, 0x7f, 0x4e)),
    ('planks', (0x9c, 0x7f, 0x4e)),
    ('log', (0x6b, 0x53, 0x33)),
    ('leaves', (0x3a, 0x7a, 0x28)),
    ('sand', (0xd9, 0xcf, 0x9c)),
    ('glass', (0xda, 0xf0, 0xf4)),
    ('water', (0x2e, 0x43, 0xf4)),
    ('lava', (0xb1, 0x54, 0x17)),
    ('iron', (0xb0, 0xb0, 0xb0)),
    ('gold', (0xd9, 0xb4, 0x2a)),
    ('diamond', (0x5a, 0xd0, 0xd0)),
    ('emerald', (0x2a, 0xc0, 0x50)),
    ('redstone', (0xa0, 0x10, 0x10)),
    ('lapis', (0x1a, 0x35, 0xa0)),
    ('coal', (0x22, 0x22, 0x22)),
]


def fallback_color(name):
    base = name.split(':', 1)[-1]
    for key, rgb in FALLBACK_COLORS:
        if key in base:
            return rgb
    # deterministic neutral tone from name hash
    h = 0
    for ch in base:
        h = (h * 31 + ord(ch)) & 0xFFFFFF
    r = 0x70 + (h & 0x3F)
    g = 0x70 + ((h >> 6) & 0x3F)
    b = 0x70 + ((h >> 12) & 0x3F)
    return (r, g, b)


def alpha_for(name):
    base = name.split(':', 1)[-1]
    if 'water' in base:
        return 0x80
    if 'glass' in base:
        return 0x60
    if base.endswith('ice') or 'ice_' in base:
        return 0x9f
    if 'portal' in base:
        return 0x80
    return 0xff


def biome_shading(name):
    base = name.split(':', 1)[-1]
    return ('leaves' in base or base in ('grass_block', 'grass', 'vine', 'moss_block', 'moss_carpet')
            or 'lily' in base)


# ---------------------------------------------------------------------------
# Java source patching
# ---------------------------------------------------------------------------
BEGIN_BT = '    // BEGIN GENERATED BLOCKS'
END_BT = '    // END GENERATED BLOCKS'
BEGIN_TPL = '    // BEGIN GENERATED BLOCK TEMPLATES'
END_TPL = '    // END GENERATED BLOCK TEMPLATES'


def strip_section(text, begin, end):
    return re.sub(re.escape(begin) + r'.*?' + re.escape(end) + r'\n?', '', text, flags=re.S)


def insert_section(text, begin, end, body, before_pattern=None, after_pattern=None):
    # strip old section
    text = re.sub(re.escape(begin) + r'.*?' + re.escape(end) + r'\n?', '', text, flags=re.S)
    if before_pattern:
        m = re.search(before_pattern, text)
        if not m:
            raise RuntimeError('anchor not found: ' + before_pattern)
        idx = m.start()
        return text[:idx] + begin + '\n' + body + end + '\n' + text[idx:]
    if after_pattern:
        m = re.search(after_pattern, text)
        if not m:
            raise RuntimeError('anchor not found: ' + after_pattern)
        idx = m.end()
        return text[:idx] + '\n' + begin + '\n' + body + end + '\n' + text[idx:]
    raise RuntimeError('no anchor')


def java_const_name(name, used):
    base = name.split(':', 1)[-1].upper()
    base = re.sub(r'[^A-Z0-9]', '_', base)
    if not base or base[0].isdigit():
        base = 'B_' + base
    cand = 'GEN_' + base
    i = 2
    while cand in used:
        cand = 'GEN_%s_%d' % (base, i)
        i += 1
    used.add(cand)
    return cand


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--data-dir', default='/tmp/BedrockData')
    ap.add_argument('--textures', default=None, help='single directory of vanilla block textures')
    ap.add_argument('--textures-root', default='/tmp/mca/data',
                    help='directory containing per-version folders like 1.21.1/blocks')
    ap.add_argument('--root', default=os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
    args = ap.parse_args()

    root = args.root
    bt_path = os.path.join(root, 'app/src/main/java/com/mithrilmania/blocktopograph/block/BlockType.java')
    tpl_path = os.path.join(root, 'app/src/main/java/com/mithrilmania/blocktopograph/block/BlockTemplates.java')
    assets_dir = os.path.join(root, 'app/src/main/assets/blocks')

    blocks = load_canonical_states(os.path.join(args.data_dir, 'canonical_block_states.nbt'))
    bt_src = open(bt_path).read()
    tpl_src = open(tpl_path).read()
    bt_base = strip_section(bt_src, BEGIN_BT, END_BT)
    tpl_base = strip_section(tpl_src, BEGIN_TPL, END_TPL)

    existing_tpl = set(re.findall(r'allTemplates\.put\("([^"]+)"', tpl_base))
    existing_bt = set(re.findall(r'\("(minecraft:[^"]+)"', bt_base))
    used_const_names = set(re.findall(r'^\s*([A-Z0-9_]+)\(', bt_base, re.M))

    missing = sorted(set(n for n in blocks if n not in existing_tpl)
                     | set(n for n in EXTRA_BLOCKS if n not in existing_tpl))
    print('canonical block names: %d, missing templates: %d' % (len(blocks), len(missing)))

    os.makedirs(assets_dir, exist_ok=True)
    search_dirs = []
    if os.path.isdir(assets_dir):
        search_dirs.append(assets_dir)
    if args.textures_root:
        for ver in ASSET_VERSIONS:
            d = os.path.join(args.textures_root, ver, 'blocks')
            if os.path.isdir(d):
                search_dirs.append(d)
    if args.textures and os.path.isdir(args.textures):
        search_dirs.append(args.textures)
    print('texture search dirs: %d' % len(search_dirs))

    bt_lines = []
    tpl_lines = []
    stats = {'tex': 0, 'synth': 0, 'fallback': 0}
    unresolved = []
    for name in missing:
        if name == 'minecraft:air':
            continue
        const = java_const_name(name, used_const_names)
        if name not in existing_bt:
            bt_lines.append('    %s("%s", new BlockProperty[]{}),' % (const, name))
        plain_base = name.split(':', 1)[-1]
        base = EXTRA_BLOCKS.get(name, plain_base)
        tex_file = None
        color = None
        resolved = resolve_texture('minecraft:' + base, search_dirs)
        if resolved is not None:
            tex_file, src_path = resolved
            color = average_color(src_path)
            if color is not None:
                dst = os.path.join(assets_dir, tex_file)
                if os.path.abspath(src_path) != os.path.abspath(dst) and not os.path.exists(dst):
                    shutil.copyfile(src_path, dst)
                stats['tex'] += 1
            else:
                tex_file = None
        if tex_file is None:
            synth_base = _synth_base(base)
            if synth_base is not None:
                tex_file, src_path = ensure_synth_texture(assets_dir, synth_base)
                color = average_color(src_path)
                if color is not None:
                    stats['synth'] += 1
        if tex_file is not None and color is not None:
            icon = 'new TexPathBlockIcon("blocks/%s")' % tex_file
        else:
            color = fallback_color(name)
            icon = 'new NoBlockIcon()'
            stats['fallback'] += 1
            unresolved.append(name)
        argb = 0xFF000000 | (color[0] << 16) | (color[1] << 8) | color[2]
        argb = (argb & 0x00FFFFFF) | (alpha_for(plain_base) << 24)
        shade = 'true' if biome_shading(plain_base) else 'false'
        tpl_lines.append('''        allTemplates.put("%s", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.%s).build(), %s, 0x%08x, %s)
        });''' % (name, const, icon, argb, shade))

    print('textures: %d, synthetic: %d, fallback: %d' % (stats['tex'], stats['synth'], stats['fallback']))
    if unresolved:
        print('UNRESOLVED (%d): %s' % (len(unresolved), ' '.join(unresolved)))

    bt_body = '\n'.join(bt_lines) + ('\n' if bt_lines else '')
    bt_src = insert_section(bt_src, BEGIN_BT, END_BT, bt_body,
                            before_pattern=r'    UNKNOWN\("blocktopograph:unknown"')
    open(bt_path, 'w').write(bt_src)

    # Split generated templates into chunks so no method exceeds the JVM 64KB bytecode limit.
    CHUNK = 150
    chunks = [tpl_lines[i:i + CHUNK] for i in range(0, len(tpl_lines), CHUNK)]
    methods = []
    for i, chunk in enumerate(chunks):
        methods.append('    private static void initGenerated%d() {' % i)
        methods.extend(chunk)
        methods.append('    }')
    calls = '\n'.join('        initGenerated%d();' % i for i in range(len(chunks)))
    tpl_body = '\n'.join(methods) + '\n\n    private static void initGenerated() {\n' + calls + '\n    }\n'
    tpl_src = insert_section(tpl_src, BEGIN_TPL, END_TPL, tpl_body,
                             before_pattern=r'    public static BlockTemplate\[\] getOfType')
    tpl_src = tpl_src.replace('    private static void init() {\n        initGenerated();\n',
                              '    private static void init() {\n')
    tpl_src = tpl_src.replace('    private static void init() {\n',
                              '    private static void init() {\n        initGenerated();\n', 1)
    open(tpl_path, 'w').write(tpl_src)
    print('done, %d template chunks' % len(chunks))


if __name__ == '__main__':
    main()
