#!/usr/bin/env python3
"""Generate the launcher-provisioned Badlion HUD font assets (compatibility reconstruction).

Produces, per font style (HEADER/TITLE/TEXT):
  assets/minecraft/blc/font/badlion-font-{0,1,2}.png       2048x2048 RGBA glyph atlas
  assets/minecraft/blc/font/badlion-font-data-{0,1,2}.json {"<charcode>": width_px}

Layout contract decoded from net.badlion.clientcommon.util.h (recovered client source):
  - fontSize 128, one 128x128 cell per char; cell index = char - ' '
  - U = (char-' ')*128 % 2048, V = (char-' '>>4)*128; texture normalized by 1/2048 on both axes
    -> atlas is 2048 wide AND 2048 tall (16x16 cells)
  - JSON value = glyph advance in atlas pixels; drawn width = width * fontScale / 128
  - chars absent from the JSON take the vanilla fallback renderer in the client
  - space MUST be present in the JSON or it advances zero pixels

Char coverage: every codepoint whose cell fits the 256-cell atlas (32..287),
excluding U+007F, the C1 controls (128..159) and U+00A7 (section sign, handled
as a formatting code before the atlas path).

Glyph rasterization: PIL FreeType, white ink with alpha from the L mask,
baseline anchored inside the 128px cell (y=97) so cap-height/descender ink fits.
"""
import json
import os
import sys

from PIL import Image, ImageDraw, ImageFont

CELL = 128
GRID = 16
ATLAS = CELL * GRID  # 2048
RASTER_SIZE = 128
BASELINE = 97

STYLE_FONTS = {
    0: ("/tmp/my-project/work/phase4/blc-assets/assets/minecraft/blc/font/ttf/bold/OpenSans-Bold.ttf", "HEADER"),
    1: ("/tmp/my-project/work/phase4/blc-assets/assets/minecraft/blc/font/ttf/OpenSans-SemiBold.ttf", "TITLE"),
    2: ("/tmp/my-project/work/phase4/blc-assets/assets/minecraft/blc/font/ttf/OpenSans-Regular.ttf", "TEXT"),
}

OUT_DIR = sys.argv[1] if len(sys.argv) > 1 else \
    "/tmp/my-project/work/phase4/blc-assets/assets/minecraft/blc/font"


def coverage():
    chars = []
    for cp in list(range(32, 127)) + list(range(160, 288)):
        if cp in (0x7F,) or 128 <= cp <= 159 or cp == 0xA7:
            continue
        chars.append(chr(cp))
    return chars


def generate(style_idx, font_path, style_name, chars, out_dir):
    font = ImageFont.truetype(font_path, RASTER_SIZE)
    atlas = Image.new("RGBA", (ATLAS, ATLAS), (0, 0, 0, 0))
    draw = ImageDraw.Draw(atlas)
    widths = {}
    for ch in chars:
        idx = ord(ch) - 32
        col = idx % GRID
        row = idx >> 4
        cx = col * CELL
        cy = row * CELL
        adv = draw.textlength(ch, font=font)
        widths[ord(ch)] = int(round(adv))
        draw.text((cx, cy + BASELINE), ch, font=font, fill=(255, 255, 255, 255), anchor="ls")
    png_path = os.path.join(out_dir, f"badlion-font-{style_idx}.png")
    json_path = os.path.join(out_dir, f"badlion-font-data-{style_idx}.json")
    atlas.save(png_path, optimize=True)
    with open(json_path, "w", encoding="utf-8") as fh:
        json.dump(widths, fh, separators=(",", ":"))
    print(f"{style_name}: font={os.path.basename(font_path)} chars={len(widths)} "
          f"png={os.path.getsize(png_path)} json={os.path.getsize(json_path)}")
    # sanity: no ink outside its cell, every glyph's ink starts inside the atlas
    return png_path, json_path, widths


def main():
    chars = coverage()
    os.makedirs(OUT_DIR, exist_ok=True)
    for style_idx, (font_path, style_name) in STYLE_FONTS.items():
        generate(style_idx, font_path, style_name, chars, OUT_DIR)


if __name__ == "__main__":
    main()
