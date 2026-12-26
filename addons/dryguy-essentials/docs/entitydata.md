# Kolejność danych mobów

Gra numeruje dane mobów (np. `Citadel`, `Galosphere` i `Spirit` dodają swoje do każdego żywego stworzenia) według kolejności, w jakiej mody je dopisują, i przesyła same numery. Forge ustala tę kolejność zależnie od całego zestawu modów, a zestaw gracza i serwera się różni. Ten sam numer oznaczał więc co innego po obu stronach. Log klienta zapełniał się wtedy błędami `Invalid entity data item type for field 15 on entity ...`, a dane mobów nie docierały do gracza.

Mod sortuje te definicje po nazwie, więc kolejność jest taka sama niezależnie od listy modów. Zapisane światy się nie zmieniają, bo numery nie trafiają na dysk.

W logu widać to w liniach `Dryguy Essentials/entity data`: stara i nowa kolejność dla każdej klasy.
