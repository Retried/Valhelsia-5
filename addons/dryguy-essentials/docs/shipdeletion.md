# Znikanie pojazdów i statków

Poprawka do silnika Valkyrien Skies 2.4.12 (`shipdeletion`).

Mod może wyłączyć zderzenia między dwoma obiektami. Robi to Trackwork dla każdego koła napędowego gąsienicy. Gdy znikał statek z co najmniej dwiema takimi parami, wątek fizyki kończył się błędem `ConcurrentModificationException`. Statki przestawały się ruszać, a po około minucie serwer sam się wyłączał.

Powodem był błąd w silniku: przeglądał listę par i jednocześnie usuwał z niej wpisy. Łatka każe mu przeglądać kopię.

## Przy aktualizacji Valkyrien Skies 2

Klasa silnika ma zaciemnioną nazwę (`FN`), która może się zmienić w każdej wersji. Dlatego Dryguy Essentials przyjmuje tylko Valkyrien Skies 2.4.12. Po aktualizacji sprawdź, czy błąd nadal jest, i popraw nazwę w `PhysicsStageMixin`.
