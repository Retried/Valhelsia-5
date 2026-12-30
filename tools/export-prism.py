#!/usr/bin/env python3
"""Tworzy instancję Prism Launcher, która przy każdym starcie sama pobiera zmiany paczki.

Użycie: python3 tools/export-prism.py PLIK.zip [GAŁĄŹ_LUB_TAG]
Domyślnie instancja śledzi gałąź release, czyli wydane wersje. Nazwa instancji to nazwa pliku zip.

W pliku zip są tylko ustawienia instancji i packwiz-installer (licencja MIT).
Mody i konfigurację pobiera on z listy w repozytorium przed startem gry.
"""
import hashlib
import json
import re
import sys
import tomllib
import urllib.request
import zipfile
from pathlib import Path

REPO_URL = "https://raw.githubusercontent.com/Retried/Youngwilcy-ModPack"
MIN_RAM_MB = 4096
RAM_MB = 8192
# Te same wersje i sumy co w server/update.sh
JARS = {
    "packwiz-installer-bootstrap.jar": (
        "https://github.com/packwiz/packwiz-installer-bootstrap/releases/download/v0.0.3/packwiz-installer-bootstrap.jar",
        "a8fbb24dc604278e97f4688e82d3d91a318b98efc08d5dbfcbcbcab6443d116c"),
    "packwiz-installer.jar": (
        "https://github.com/packwiz/packwiz-installer/releases/download/v0.5.14/packwiz-installer.jar",
        "c9f646908d340d84773948a9a7d98bc1dae250d35e1016dc6e2b8459760b5598"),
}


def fetch(name):
    url, expected = JARS[name]
    with urllib.request.urlopen(url) as response:
        data = response.read()
    if hashlib.sha256(data).hexdigest() != expected:
        sys.exit(f"Zła suma kontrolna: {url}")
    return data


def main():
    if len(sys.argv) not in (2, 3):
        sys.exit(__doc__)
    target = Path(sys.argv[1]).resolve()
    ref = sys.argv[2] if len(sys.argv) == 3 else "release"
    if not re.fullmatch(r"[A-Za-z0-9._/+-]+", ref):
        sys.exit(f"Niedozwolona nazwa gałęzi lub tagu: {ref}")
    root = Path(__file__).resolve().parent.parent
    versions = tomllib.loads((root / "pack.toml").read_text(encoding="utf-8"))["versions"]

    # Folder roboczy polecenia to folder gry (minecraft).
    command = (
        '\\"$INST_JAVA\\" -jar .installer/packwiz-installer-bootstrap.jar --bootstrap-no-update'
        ' --bootstrap-main-jar .installer/packwiz-installer.jar -s client'
        f' {REPO_URL}/{ref}/pack.toml')
    config = "\n".join([
        "[General]",
        "ConfigVersion=1.2",
        "InstanceType=OneSix",
        f"name={target.stem}",
        "OverrideCommands=true",
        f'PreLaunchCommand="{command}"',
        "OverrideMemory=true",
        f"MinMemAlloc={MIN_RAM_MB}",
        f"MaxMemAlloc={RAM_MB}",
        "",
    ])
    components = {
        "formatVersion": 1,
        "components": [
            {"uid": "net.minecraft", "version": versions["minecraft"], "important": True},
            {"uid": "net.minecraftforge", "version": versions["forge"]},
        ],
    }
    with zipfile.ZipFile(target, "w", zipfile.ZIP_DEFLATED) as result:
        result.writestr("instance.cfg", config)
        result.writestr("mmc-pack.json", json.dumps(components, indent=4))
        for name in JARS:
            result.writestr(f"minecraft/.installer/{name}", fetch(name))
    print(f"Gotowe: {target} (śledzi {ref})")


if __name__ == "__main__":
    main()
