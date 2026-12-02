"""Cuts the full grabs (1280x800, GUI scale 2) into the pictures the docs use.
  python3 tools/docs-guide/crops.py RAW_FOLDER
RAW_FOLDER holds the full grabs named as in SHOTS.md; the results go to docs/.gitbook/assets/."""
import os, sys
from PIL import Image

DIALOG = (200, 0, 1080, 800)
CROPS = {
    # name: (raw grab, box or None for the whole picture)
    'setup-reminder.png': ('01-join', (0, 640, 760, 720)),
    'tour-welcome.png': ('02-welcome', DIALOG),
    'tour-elytra.png': ('03-step1', DIALOG),
    'tour-claim-mode.png': ('04-step2', DIALOG),
    'tour-cost.png': ('05-step3', DIALOG),
    'tour-refresh.png': ('08-step7', DIALOG),
    'tour-scope.png': ('09-step9', DIALOG),
    'tour-auto-reset.png': ('10-step12', DIALOG),
    'tour-finish.png': ('11-finish', DIALOG),
    'discovery-message.png': ('12-discovered', (0, 647, 680, 682)),
    'player-frame.png': ('13-frame', None),
    'player-price.png': ('14-price', (0, 690, 760, 720)),
    'player-claimed.png': ('15-claimed', (160, 0, 1120, 702)),
    'player-already-claimed.png': ('16-already', (160, 0, 1120, 800)),
    'player-loot.png': ('17-loot', (460, 170, 820, 520)),
    'player-protected.png': ('18-protected', (160, 0, 1120, 800)),
    'menu-main.png': ('19-menu', DIALOG),
    'menu-elytra.png': ('21-elytra-bottom', DIALOG),
    'menu-loot.png': ('22-loot', DIALOG),
    'menu-protection.png': ('23-protection', DIALOG),
    'menu-discovery.png': ('24-discovery', DIALOG),
    'cost-picker.png': ('25-picker', (440, 220, 1060, 590)),
    'loot-template.png': ('26-template', (0, 220, 840, 760)),
    'command-list.png': ('27-list', (0, 650, 760, 720)),
    'command-info.png': ('28-info', (0, 560, 760, 720)),
    'command-reset.png': ('29-reset', (0, 660, 760, 720)),
    'hero-ship.png': ('30-hero', None),
}

raw = sys.argv[1]
out = os.path.join(os.path.dirname(__file__), '..', '..', 'docs', '.gitbook', 'assets')
os.makedirs(out, exist_ok=True)
for name, (src, box) in CROPS.items():
    im = Image.open(os.path.join(raw, src + '.png')).convert('RGB')
    (im.crop(box) if box else im).save(os.path.join(out, name))
    print(name)
