# Entity Data Order

Mały własny mod dla Minecraft 1.19.2 i Forge. Musi być zainstalowany po obu stronach: u gracza i na serwerze.

## Co naprawia

Gra numeruje dane mobów (np. `Citadel`, `Galosphere` i `Spirit` dodają swoje do każdego żywego stworzenia) według kolejności, w jakiej mody je dopisują, i przesyła same numery. Forge ustala tę kolejność zależnie od całego zestawu modów, a zestaw gracza i serwera się różni. Ten sam numer oznaczał więc co innego po obu stronach. Log klienta zapełniał się wtedy błędami `Invalid entity data item type for field 15 on entity ...`, a dane mobów nie docierały do gracza.

Mod sortuje te definicje po nazwie, więc kolejność jest taka sama niezależnie od listy modów. Zapisane światy się nie zmieniają, bo numery nie trafiają na dysk.

W logu widać to w liniach `EntityDataOrder`: stara i nowa kolejność dla każdej klasy.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.

Jeśli nowy mod dopisuje dane do innego moba, którego zmienia też drugi mod, dodaj tę klasę w `EntityMarkerMixin`.
