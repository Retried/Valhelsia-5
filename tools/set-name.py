#!/usr/bin/env python3
"""Wpisuje nazwę paczki we wszystkie miejsca, które widzą gracze.

Użycie: python3 tools/set-name.py "Nowa nazwa"
Potem uruchom: packwiz refresh
"""
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
# plik: (wzór wiersza, czy wartość jest w cudzysłowie, ile wierszy ma być)
PLACES = {
    "pack.toml": (r"^(name = ).*$", True, 1),
    "config/bcc-common.toml": (r"^(\s*modpackName = ).*$", True, 1),
    "kubejs/config/client.properties": (r"^(title=).*$", False, 1),
    "kubejs/startup_scripts/misc.js": (r"^(const PACK_NAME = )[^;]*(?=;)", True, 1),
    "kubejs/assets/valhelsia/lang/en_us.json": (r'^(\s*"valhelsia\.chat\.first_start_message": "Welcome to )[^"]*(?=! Thanks)', False, 1),
    # Napis z numerem wersji w rogu menu głównego.
    "config/fancymenu/customization/main_menu.txt": (r"^(  (?:hover)?label = )[^\r\n]*(?= \d+\.\d+[^\s]*\r?$)", False, 2),
    # Pola Realms zostają bez zmian, bo opisują samego Minecrafta.
    "config/simple-rpc/simple-rpc.toml": (r'^(\s*largeImageText = )(?!"It\'s Minecraft).*$', True, 11),
}


def main():
    if len(sys.argv) != 2 or not sys.argv[1].strip() or sys.argv[1].startswith("-"):
        sys.exit(__doc__)
    name = sys.argv[1].strip()
    if re.search(r'["\\%\n]', name) or name.startswith("It's Minecraft"):
        sys.exit('Nazwa nie może zawierać znaków " \\ % ani zaczynać się od „It\'s Minecraft”.')
    results = {}
    for path, (pattern, quoted, expected) in PLACES.items():
        text = (ROOT / path).read_bytes().decode("utf-8")
        # Plik .properties jest czytany jako Latin-1, więc polskie litery zapisujemy jako \uXXXX.
        value = f'"{name}"' if quoted else name if path.endswith((".json", ".txt")) else name.encode("ascii", "backslashreplace").decode().replace("\\x", "\\u00")
        text, count = re.subn(pattern.replace(".*$", r"[^\r\n]*"), lambda m: m[1] + value, text, flags=re.M)
        if count != expected:
            sys.exit(f"{path}: znalazłem {count} miejsc zamiast {expected}. Nic nie zmieniłem, popraw skrypt.")
        results[path] = text
    for path, text in results.items():
        (ROOT / path).write_bytes(text.encode("utf-8"))
        print("Zmieniono", path)
    print("Teraz uruchom: packwiz refresh")


if __name__ == "__main__":
    main()
