#!/usr/bin/env python3
"""Zbiera domyślne ustawienia Valhelsii 5 do migracja/ustawienia-5.3.0.json.

Użycie: python3 tools/migration-baseline.py FOLDER_GRY_5.3.0

Folder musi pochodzić z czystej instalacji, w której grę uruchomiono raz i otwarto
Options (wtedy zapisuje się options.txt). Skrypt migracji porównuje z tym plikiem
ustawienia gracza i przenosi tylko te, które gracz zmienił.
"""
import hashlib
import json
import re
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent

# Pliki poza *-client.toml, w których gracz ustawia wygląd albo wygodę
EXTRA_TOML = ["advancementplaques-common", "craftingtweaks-common", "equipmentcompare-common", "trashslot-common"]
# Te ustala paczka: wydajność, reklamy, zgodność modów
SKIP_TOML = {"forge-client", "bhmenu-client", "flywheel-client", "structure_gel-client", "sodiumextras-client",
             "sodiumdynamiclights-client", "embeddium-client", "cumulus_menus-client", "valhelsia_core-client",
             "valhelsia_tweaks-client"}
# Klucze, które mody zapisują same
SKIP_KEYS = re.compile(r"(?i)version|(^|\|)(vboRenderMode|stencilBufferEnabled|useVBO)")
# Pliki przenoszone w całości, jeśli gracz je zmienił. Ich format jest w obu paczkach ten sam.
WHOLE = ["lightoverlay.properties", "MouseTweaks.cfg", "ambientsounds-client.json", "chat_heads.json5",
         "jade/jade.json", "jade/plugins.json", "InventoryHUD/curios.json",
         "pneumaticcraft/PneumaticArmorHUDLayout.cfg", "pneumaticcraft/ArmorFeatureStatus.cfg"]


def toml_values(text):
    section, values, multi = "", {}, False
    for line in text.splitlines():
        s = line.strip()
        if multi:
            multi = not s.endswith("]")
            continue
        if not s or s[0] == "#":
            continue
        if m := re.fullmatch(r"\[+([^\[\]=]+)\]+", s):
            section = m[1].strip()
        elif m := re.match(r'^\s*("[^"]*"|[^="\s][^=]*?)\s*=\s*(.*?)\s*$', line):
            if m[2].startswith("[") and not m[2].endswith("]"):
                multi = True
                continue
            values[f"{section}|{m[1].strip(chr(34))}"] = m[2]
    return values


def colon_values(text):
    return dict(line.split(":", 1) for line in text.splitlines() if line.find(":") > 0)


def mod_id(jar):
    with zipfile.ZipFile(jar) as z:
        if "META-INF/mods.toml" not in z.namelist():
            return None
        text = z.read("META-INF/mods.toml").decode("utf-8", "replace")
    m = re.search(r"""^\s*\[\[mods\]\].*?^\s*modId\s*=\s*["']([^"']+)""", text, re.S | re.M)
    return m and m[1]


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    game = Path(sys.argv[1])
    config = game / "config"
    read = lambda p: p.read_text(encoding="utf-8")

    tomls = sorted(config.rglob("*-client.toml")) + [config / f"{n}.toml" for n in EXTRA_TOML]
    toml = {}
    for p in tomls:
        if p.stem in SKIP_TOML or "defaultoptions" in p.parts or not p.exists():
            continue
        values = {k: v for k, v in toml_values(read(p)).items() if not SKIP_KEYS.search(k)}
        if values:
            toml[p.relative_to(game).as_posix()] = values

    options = colon_values(read(game / "options.txt"))
    for k in ("version", "resourcePacks", "incompatibleResourcePacks", "lastServer"):
        options.pop(k, None)
    options = {k: re.sub(r":NONE$", "", v) if k.startswith("key_") else v for k, v in options.items()}

    result = {
        "opcje": options,
        "toml": toml,
        "dwukropki": {f"config/{n}": colon_values(read(config / n)) for n in ("xaerominimap.txt", "xaeroworldmap.txt")},
        "pliki": {f"config/{n}": hashlib.sha256(re.sub(r"\s", "", read(config / n)).encode()).hexdigest() if (config / n).exists() else ""
                  for n in WHOLE},
        "paczkiZasobow": sorted(p.name for p in (game / "resourcepacks").iterdir()),
        "shadery": sorted(p.name for p in (game / "shaderpacks").iterdir()),
        # Mody usunięte z nowszych plików 5.3.x też nie są własnymi modami gracza
        "mody": sorted({m for j in (game / "mods").glob("*.jar") if (m := mod_id(j))}),
    }
    out = ROOT / "migracja" / "ustawienia-5.3.0.json"
    out.write_text(json.dumps(result, ensure_ascii=False, indent=1) + "\n", encoding="utf-8", newline="\n")
    print(f"{out}: {len(options)} opcji, {len(toml)} plików toml, {len(result['mody'])} modów")


if __name__ == "__main__":
    main()
