#!/usr/bin/env python3
"""The launcher's banner and icon and the repository's social preview, from one key-art image.

    python tools/make_art.py KEY_ART.jpg

writes
    dmc3d/port/launcher/assets/banner.jpg      1200x896, the launcher's banner (the art, fitted)
    dmc3d/port/launcher/assets/devilmaycry3d.ico   16-256 px, a square crop around Dante's face
    .github/social-preview.jpg                  1280x640, the whole art at full height, the sides
                                                filled with a blurred, darkened copy of it

The key art is the "Devil May Cry 3D Remastered" poster supplied by the project owner (NOTICE.md).
Needs Pillow (pip install pillow).
"""
import sys
from pathlib import Path

from PIL import Image, ImageEnhance, ImageFilter

ROOT = Path(__file__).resolve().parent.parent
ASSETS = ROOT / "dmc3d" / "port" / "launcher" / "assets"
BANNER = (1200, 896)
PREVIEW = (1280, 640)
# The icon's square, as fractions of the art (left, top, side): Dante's face and shoulders.
ICON_CROP = (0.44, 0.01, 0.155)
ICON_SIZES = [256, 128, 64, 48, 32, 24, 16]


def cover(img: Image.Image, size: tuple[int, int]) -> Image.Image:
    """Scaled to fill size, cropped at the centre."""
    w, h = size
    s = max(w / img.width, h / img.height)
    r = img.resize((max(w, round(img.width * s)), max(h, round(img.height * s))), Image.LANCZOS)
    x, y = (r.width - w) // 2, (r.height - h) // 2
    return r.crop((x, y, x + w, y + h))


def banner(art: Image.Image) -> Image.Image:
    return cover(art, BANNER)


def preview(art: Image.Image) -> Image.Image:
    w, h = PREVIEW
    back = cover(art, PREVIEW).filter(ImageFilter.GaussianBlur(28))
    back = ImageEnhance.Brightness(back).enhance(0.45)
    fg = art.resize((round(art.width * h / art.height), h), Image.LANCZOS)
    back.paste(fg, ((w - fg.width) // 2, 0))
    return back


def icon(art: Image.Image) -> Image.Image:
    fx, fy, fs = ICON_CROP
    side = round(art.width * fs)
    x, y = round(art.width * fx), round(art.height * fy)
    return art.crop((x, y, x + side, y + side)).resize((256, 256), Image.LANCZOS)


def main() -> int:
    if len(sys.argv) != 2:
        print(__doc__)
        return 2
    art = Image.open(sys.argv[1]).convert("RGB")
    ASSETS.mkdir(parents=True, exist_ok=True)
    banner(art).save(ASSETS / "banner.jpg", quality=92, optimize=True)
    icon(art).save(ASSETS / "devilmaycry3d.ico", sizes=[(s, s) for s in ICON_SIZES])
    (ROOT / ".github").mkdir(exist_ok=True)
    preview(art).save(ROOT / ".github" / "social-preview.jpg", quality=90, optimize=True)
    for p in (ASSETS / "banner.jpg", ASSETS / "devilmaycry3d.ico", ROOT / ".github" / "social-preview.jpg"):
        print(f"{p.relative_to(ROOT)}: {p.stat().st_size // 1024} KB")
    return 0


if __name__ == "__main__":
    sys.exit(main())
