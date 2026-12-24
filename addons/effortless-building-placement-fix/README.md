# Effortless Building Placement Fix

Mały dodatek do Effortless Building 3.5 dla Minecraft 1.19.2 i Forge. Zapobiega awarii gry, gdy włączony jest tryb budowania, a gracz trzyma blok, który przy stawianiu sprawdza, kto go stawia. Przykład to `SpiralBrickBlock` z Twilight Forest (`NullPointerException: ... "placer" is null`).

Effortless Building co tick liczy podgląd bloku i podaje `null` zamiast gracza. Dodatek nadpisuje `getPlayer` w `MyPlaceContext`, żeby zwracało lokalnego gracza. Wersja 3.5 jest ostatnia dla 1.19.2, a w 3.11 dla 1.20.1 błąd nadal jest.

Potrzebny tylko u gracza, bo stan bloku liczy klient. Skrypty w `server/` usuwają plik z serwera. Dodatek nie zawiera kodu Effortless Building. Jest nieoficjalny, na licencji MIT.

Skutek uboczny: kilka bloków (na przykład `domum_ornamentum:shingle_slab`, `tetra:forged_vent`) w trybie budowania ustawia się teraz według kierunku patrzenia gracza.

Sprawdzone w kliencie Forge 43.5.2 z 20 modami z listy: bez dodatku grę wyłącza 26 z 3921 bloków, z dodatkiem żaden.

Budowanie (JDK 17 lub nowszy): `./build.sh`. Gotowy plik pojawi się w `build/`. Po zmianie skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
