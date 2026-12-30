# Przejście z Valhelsii 5

[English](migration.md) | **Polski**

Skrypt w folderze `migracja` przenosi światy, ustawienia i inne rzeczy gracza ze starej instancji do tej paczki. Tylko kopiuje: stara instancja zostaje bez zmian. Działa na Windowsie 10 i 11.

## Jak przenieść

1. Uruchom raz nową paczkę, poczekaj na menu główne i zamknij grę. Zamknij też starą.
2. W Prism kliknij nową instancję prawym przyciskiem i wybierz `Folder`. Wejdź do `minecraft`, potem do `migracja`.
3. Kliknij dwukrotnie `Przenies-z-Valhelsii-5.bat`.
4. Wybierz numer starej instancji i światy. Sam Enter oznacza pierwszą instancję z listy i wszystkie światy.

Skrypt szuka instancji w Prism, CurseForge, ATLauncher i aplikacji Modrinth. Jeśli żadnej nie znajdzie, otworzy okno wyboru folderu.

## Co się przenosi

| Przenosi się | Zostaje z nowej paczki |
|---|---|
| światy | mody i ich ustawienia rozgrywki |
| mapy i punkty Xaero, także z serwerów | ustawienia grafiki z Embeddium |
| lista serwerów | ustawienia, których gracz nie zmieniał |
| zrzuty ekranu, schematy Create, plany MineColonies, nuty | |
| klawisze i opcje gry, które gracz zmienił | |
| wygląd i wygoda w modach (pliki `client`), jeśli gracz je zmienił | |
| własne paczki zasobów, włączone jak wcześniej | |

Nie przenoszą się zakładki z JEI, shadery, kopie zapasowe światów i mody dodane samodzielnie. Skrypt wypisuje takie mody, bo bez nich ich bloki znikną ze świata.

## O czym pamiętać

- Świata otwartego w tej paczce nie da się już bezpiecznie otworzyć w Valhelsii 5. Oryginał zostaje w starej instancji.
- Jeśli świat o tej nazwie już tu jest, przeniesiony dostaje w nazwie folderu dopisek `(stara paczka)`.
- Skrypt można uruchomić drugi raz. Przenosi wtedy tylko to, czego brakuje, a o ustawienia pyta.
- Poprzednie wersje zmienionych plików są w `migracja/kopie`, a przebieg w `migracja/raport.txt`.

## Dla osób rozwijających paczkę

- `migracja/ustawienia-5.3.0.json` to domyślne ustawienia oryginału. Dzięki nim skrypt wie, co zmienił gracz. Tworzy go `tools/migration-baseline.py`.
- Skrypt musi działać w Windows PowerShell 5.1, więc `przenies.ps1` ma kodowanie UTF-8 z BOM.
- Po zmianie uruchom na Windowsie `powershell -ExecutionPolicy Bypass -File tools\test-migracja.ps1`, a potem `packwiz refresh`.
- `przenies.ps1 -Probnie` pokazuje, co by zrobił, i niczego nie zapisuje.
