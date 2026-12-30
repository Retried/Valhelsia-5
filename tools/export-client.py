#!/usr/bin/env python3
"""Eksportuje paczkę dla graczy (zip CurseForge) i wpisuje do niej zalecaną pamięć.

Użycie: python3 tools/export-client.py PLIK.zip
Wymaga programu packwiz w PATH albo jego ścieżki w zmiennej PACKWIZ.
packwiz nie zna pola recommendedRam, dlatego dopisuje je ten skrypt.

Silnika fizyki Valkyrien Skies 2 nie wolno rozdawać, a packwiz włożyłby go do zipa.
Skrypt go usuwa i zostawia w folderze valkyrienskies-engine spis plików do pobrania.
"""
import json
import os
import subprocess
import sys
import tomllib
import zipfile
from pathlib import Path

RECOMMENDED_RAM_MB = 8192
ENGINE = "valkyrienskies-engine"


def engine_list(root):
    """Spis plików silnika, które gracz pobiera sam od ich autorów."""
    lines = [
        "Bez tych plików gra się nie uruchomi. Pobierz je i włóż do tego folderu (nie do mods).",
        "The game does not start without these files. Download them and put them in this folder (not in mods).",
        "",
    ]
    files = [tomllib.loads(path.read_text(encoding="utf-8")) for path in sorted((root / ENGINE).glob("*.pw.toml"))]
    if not files:
        sys.exit(f"Brak spisu plików silnika w {ENGINE}")
    lines += [file["download"]["url"] for file in files]
    return "\n".join(lines) + "\n"


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    target = Path(sys.argv[1]).resolve()
    raw = target.with_name(target.name + ".tmp")
    root = Path(__file__).resolve().parent.parent
    try:
        subprocess.run(
            [os.environ.get("PACKWIZ", "packwiz"), "curseforge", "export", "-s", "client", "-o", str(raw)],
            cwd=root, check=True)
        with zipfile.ZipFile(raw) as source, zipfile.ZipFile(target, "w", zipfile.ZIP_DEFLATED) as result:
            for item in source.infolist():
                if item.filename.startswith(f"overrides/{ENGINE}/"):
                    continue
                data = source.read(item)
                if item.filename == "manifest.json":
                    manifest = json.loads(data)
                    manifest["minecraft"]["recommendedRam"] = RECOMMENDED_RAM_MB
                    data = json.dumps(manifest, indent=2, ensure_ascii=False).encode("utf-8")
                result.writestr(item, data)
            result.writestr(f"overrides/{ENGINE}/POBIERZ-DOWNLOAD.txt", engine_list(root))
    finally:
        raw.unlink(missing_ok=True)
    print(f"Gotowe: {target} (zalecana pamięć {RECOMMENDED_RAM_MB} MB)")
    print(f"Zip nie zawiera silnika Valkyrien Skies 2. Gracz musi pobrać pliki z {ENGINE}/POBIERZ-DOWNLOAD.txt")


if __name__ == "__main__":
    main()
