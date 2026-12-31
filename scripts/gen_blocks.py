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
SUFFIX_STRIP = sorted([
    '_wall', '_slab', '_double_slab', '_stairs', '_fence', '_fence_gate', '_door',
    '_trapdoor', '_button', '_pressure_plate', '_standing_sign', '_wall_sign',
    '_hanging_sign', '_ceiling_hanging_sign', '_shelf', '_carpet', '_concrete_powder',
    '_concrete', '_glazed_terracotta', '_terracotta', '_coral_fan', '_coral_wall_fan',
    '_coral_block', '_coral', '_wall_banner', '_banner', '_candle_cake', '_candle',
    '_cake', '_potted', '_pane', '_wall_post',
], key=len, reverse=True)

TEXTURE_SUFFIX_TRY = [
    '', '_top', '_side', '_front', '_still', '_base', '_bottom', '_inner', '_outer',
]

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


def texture_candidates(name):
    base = name.split(':', 1)[-1]
    cands = []
    pieces = [base]
    b = base
    changed = True
    while changed:
        changed = False
        for suf in SUFFIX_STRIP:
            if b.endswith(suf) and len(b) > len(suf):
                b = b[:-len(suf)]
                pieces.append(b)
                changed = True
                break
    # handle _wood -> _log
    for p in list(pieces):
        if p.endswith('_wood'):
            pieces.append(p[:-5] + '_log')
    for p in list(pieces):
        if p.startswith('hard_'):
            pieces.append(p[5:])
    expanded = []
    for p in pieces:
        expanded.append(p)
        for extra in ('_planks', '_block', '_bricks', '_brick', '_stone', '_wood', '_log',
                      '_sign', '_hanging_sign', '_chest', '_chain', 's'):
            expanded.append(p + extra)
    for p in expanded:
        for suf in TEXTURE_SUFFIX_TRY:
            cands.append(p + suf + '.png')
    if base.endswith('_stem'):
        cands.append(base + '.png')
        cands.append(base + '_top.png')
    seen = set()
    out = []
    for c in cands:
        if c not in seen:
            seen.add(c)
            out.append(c)
    return out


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
    ap.add_argument('--textures', default='/tmp/mca/data/1.21.1/blocks')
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

    missing = sorted(n for n in blocks if n not in existing_tpl)
    print('canonical block names: %d, missing templates: %d' % (len(blocks), len(missing)))

    os.makedirs(assets_dir, exist_ok=True)
    bt_lines = []
    tpl_lines = []
    stats = {'tex': 0, 'fallback': 0}
    for name in missing:
        if name == 'minecraft:air':
            continue
        const = java_const_name(name, used_const_names)
        if name not in existing_bt:
            bt_lines.append('    %s("%s", new BlockProperty[]{}),' % (const, name))
        # find texture + color
        tex_file = None
        color = None
        for cand in texture_candidates(name):
            p = os.path.join(args.textures, cand)
            if os.path.isfile(p):
                c = average_color(p)
                if c is not None:
                    tex_file = cand
                    color = c
                    break
        if color is None:
            color = fallback_color(name)
            stats['fallback'] += 1
        else:
            stats['tex'] += 1
        if tex_file:
            dst = os.path.join(assets_dir, tex_file)
            if not os.path.exists(dst):
                shutil.copyfile(os.path.join(args.textures, tex_file), dst)
            icon = 'new TexPathBlockIcon("blocks/%s")' % tex_file
        else:
            icon = 'new NoBlockIcon()'
        argb = 0xFF000000 | (color[0] << 16) | (color[1] << 8) | color[2]
        argb = (argb & 0x00FFFFFF) | (alpha_for(name) << 24)
        shade = 'true' if biome_shading(name) else 'false'
        tpl_lines.append('''        allTemplates.put("%s", new BlockTemplate[]{
                new BlockTemplate(null, new Block.Builder(BlockType.%s).build(), %s, 0x%08x, %s)
        });''' % (name, const, icon, argb, shade))

    print('textures: %d, fallback colors: %d' % (stats['tex'], stats['fallback']))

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
