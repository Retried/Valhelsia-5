#!/usr/bin/env python3
"""Wpisuje numer wersji paczki we wszystkie miejsca, które go pokazują.

Użycie: python3 tools/set-version.py 1.1
Potem uruchom: packwiz refresh
"""
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
# plik: (wzór wiersza, ile wierszy ma być)
PLACES = {
    "pack.toml": (r'^(version = ")[^"\r\n]*(?=")', 1),
    # Better Compatibility Checker porównuje ten numer z serwerem na liście serwerów.
    "config/bcc-common.toml": (r'^(\s*modpackVersion = ")[^"\r\n]*(?=")', 1),
    # Napis w rogu menu głównego.
    "config/fancymenu/customization/main_menu.txt": (r"^(  (?:hover)?label = [^\r\n]* )\d+\.\d+[^\s]*(?=\r?$)", 2),
}


def main():
    if len(sys.argv) != 2 or not re.fullmatch(r"\d+(\.\d+)+(-[0-9A-Za-z.]+)?", sys.argv[1]):
        sys.exit(__doc__)
    version = sys.argv[1]
    results = {}
    for path, (pattern, expected) in PLACES.items():
        text = (ROOT / path).read_bytes().decode("utf-8")
        text, count = re.subn(pattern, lambda m: m[1] + version, text, flags=re.M)
        if count != expected:
            sys.exit(f"{path}: znalazłem {count} miejsc zamiast {expected}. Nic nie zmieniłem, popraw skrypt.")
        results[path] = text
    for path, text in results.items():
        (ROOT / path).write_bytes(text.encode("utf-8"))
        print("Zmieniono", path)
    print("Teraz uruchom: packwiz refresh")


if __name__ == "__main__":
    main()
