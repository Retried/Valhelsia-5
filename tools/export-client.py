#!/usr/bin/env python3
"""Eksportuje paczkę dla graczy (zip CurseForge) i wpisuje do niej zalecaną pamięć.

Użycie: python3 tools/export-client.py PLIK.zip
Wymaga programu packwiz w PATH albo jego ścieżki w zmiennej PACKWIZ.
packwiz nie zna pola recommendedRam, dlatego dopisuje je ten skrypt.
"""
import json
import os
import subprocess
import sys
import zipfile
from pathlib import Path

RECOMMENDED_RAM_MB = 8192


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
                data = source.read(item)
                if item.filename == "manifest.json":
                    manifest = json.loads(data)
                    manifest["minecraft"]["recommendedRam"] = RECOMMENDED_RAM_MB
                    data = json.dumps(manifest, indent=2, ensure_ascii=False).encode("utf-8")
                result.writestr(item, data)
    finally:
        raw.unlink(missing_ok=True)
    print(f"Gotowe: {target} (zalecana pamięć {RECOMMENDED_RAM_MB} MB)")


if __name__ == "__main__":
    main()
