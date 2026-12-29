# Nazwa i grafiki paczki

[English](pack-name.md) | **Polski**

## Zasady dotyczące nazwy

- Nazwa i logo Valhelsii mogą pojawiać się tylko w informacji o autorach.
- Wyjątkiem są mody ValhelsiaTeam (Valhelsia Core, Structures, Furniture, Tweaks) i identyfikatory techniczne, takie jak `valhelsia:crafting/...` w nazwach receptur. Ich zmiana mogłaby zepsuć światy, na przykład zapisane wzory AE2.
- Nagłówków z autorami w skryptach `kubejs` nie usuwaj.

## Zmiana nazwy paczki

```
python3 tools/set-name.py "Nowa nazwa"
packwiz refresh
```

Skrypt wpisuje nazwę do `pack.toml`, tytułu okna gry, statusu na Discordzie, dymków przedmiotów, wiadomości powitalnej i Better Compatibility Checker.

Własne grafiki można dodać później:

- ikona okna: `kubejs/config/packicon.png` (kwadratowy PNG),
- baner w README: `docs/images/banner.png`. Skrypt nie zmienia nazwy na tym obrazku.
- logo w menu głównym: `kubejs/assets/custom-menu/textures/gui/youngwilcy.png`, rysuje je `python3 tools/menu-art.py` razem z dwoma kwadratowymi przyciskami z odnośnikami. `set-name.py` go nie zmienia, więc napis trzeba zmienić ręcznie w `WORD`. Przy zmianie rozmiaru obrazka trzeba też poprawić element `image` w `config/fancymenu/customization/main_menu.txt`.

Nagłówek i duży obrazek statusu na Discordzie zależą od aplikacji wskazanej w `applicationID` w `config/simple-rpc/simple-rpc.toml`. Teraz jest to domyślna aplikacja moda Simple Discord RPC. Żeby pokazać tam własną nazwę i logo, trzeba założyć własną aplikację w [Discord Developer Portal](https://discord.com/developers/applications).
