# Stare budowle modów

Koniec z krótkimi zawieszeniami świata przy odkrywaniu nowego terenu (`oldstructures`).

Wiele modów ma w sobie budowle zapisane w formacie starszej wersji Minecrafta. W paczce jest ich około 1840, najwięcej w Blue Skies, YUNG's Better Dungeons i innych modach YUNG's oraz MineColonies. Gra zamienia taką budowlę na nowy format dopiero wtedy, gdy stawia ją w świecie. Świat wtedy stoi, zwykle od 1 do 2 sekund. ModernFix zapisuje gotowy wynik na dysku (`modernfix/structureCacheV1`), ale to pomaga dopiero za drugim razem.

Łatka robi tę zamianę z góry, w tle, z najniższym priorytetem, po pierwszym otwarciu świata lub starcie serwera. Wynik trafia do tego samego folderu ModernFix. Następnym razem łatka nie robi nic, dopóki nie zmieni się lista modów. Skasowanie folderu `modernfix/structureCacheV1` uruchamia zamianę od nowa.

Po zakończeniu w logu jest linia `Checked … structures`. Wyjście ze świata w trakcie przerywa pracę, a przy następnym wejściu gotowe budowle są już tylko odczytywane.

Łatka korzysta z klasy ModernFix, więc wymaga wersji 5.28.3. Po aktualizacji ModernFix sprawdź, czy `CachingStructureManager.readStructureTag` nadal istnieje i zapisuje pliki w tym samym folderze.
