# Automatyczne aktualizacje w Prism

[English](auto-update.md) | **Polski**

Instancja z `tools/export-prism.py` przy każdym starcie porównuje się z wydaną wersją paczki w tym repozytorium i pobiera tylko to, co się zmieniło. Nie trzeba importować nowego pliku po każdej zmianie. Działa w Prism Launcher, a w aplikacji CurseForge nie.

## Instalacja

1. W Prism wybierz `Add Instance`, potem `Import`, i wskaż plik zip.
2. Uruchom instancję. Przy pierwszym starcie pobierze się cała paczka, około 1 GB.

Bez internetu pojawi się okno błędu. `Continue without updating` uruchamia grę w wersji, która jest już na dysku.

## Co zostaje przy aktualizacji

| Zostaje | Zmienia się |
|---|---|
| światy, zrzuty ekranu, mapy Xaero, lista serwerów | mody z listy: nowe wersje, nowe i usunięte mody |
| `options.txt`, klawisze, ustawienia grafiki | pliki `config` i `kubejs`, które zmieniły się w paczce |
| mody i paczki zasobów dodane samodzielnie | wersja Forge, po potwierdzeniu w oknie |
| ustawienia oznaczone `preserve = true` w `index.toml` | |

Jeśli gracz zmieni plik, którego paczka nie ruszała, jego zmiana zostaje. Jeśli ten sam plik zmieni też paczka, wygrywa wersja paczki. Wyjątkiem są pliki z `preserve = true`, na przykład minimapa, Jade i ustawienia wyglądu: paczka zapisuje je tylko wtedy, gdy ich nie ma. Zmiany w tych plikach nie dotrą więc do graczy, którzy mają już paczkę.

Nowy plik oznaczysz, dopisując `preserve = true` pod jego wpisem w `index.toml`. `packwiz refresh` zachowuje to oznaczenie.

## Tworzenie pliku zip

```
python3 tools/export-prism.py "Nazwa instancji.zip" [gałąź lub tag]
```

Domyślnie instancja śledzi gałąź `release`, tak samo jak skrypty serwera. Zmiany z `main` trafiają do graczy dopiero po [wydaniu wersji](release.pl.md). Do testów utwórz instancję śledzącą `main`: podaj `main` jako drugi argument.

Nazwy pliku zip nie zmieniaj między wersjami i nie dodawaj do niej numeru, bo Prism rozpoznaje po niej tę samą instancję.
