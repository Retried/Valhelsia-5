# Every Compat Fix

Mały własny mod dla Minecraft 1.19.2 i Forge. Musi być zainstalowany po obu stronach: u gracza i na serwerze.

## Co naprawia

Every Compat dodaje bloki innych modów w brakujących rodzajach drewna. Pomija te, które już istnieją. W wersji 2.5.32 przepisano to sprawdzanie i zginęły dwa wyjątki, więc mod pomija też bloki, które mają tylko taką samą nazwę:

- słupki Valhelsia Structures, gdy mod z drewnem ma własne słupki w stylu Quarka (np. `atmospheric:aspen_post`). Bez nich nie da się też zrobić ciętych słupków, bo powstają ze zwykłych;
- żywopłot, dywan i stos liści z mangrowca Twilight Forest, bo Quark i Woodworks mają takie same bloki dla zwykłego mangrowca.

Dodatek przywraca oba wyjątki. Bloki mają te same nazwy co w Every Compat 2.5.31 i starszych, więc stare światy je odczytają.

Nie przywraca 11 pustych kłód i okorowanego słupka kwitnącej azalii z Ecologics. Autor Every Compat usunął je celowo, bo te drewna nie mają okorowanej kłody albo blok wyglądał tak samo jak inny.

Every Compat ma zastrzeżone wszystkie prawa, więc poprawka jest osobnym modem i nie zawiera jego kodu. Wersja 2.5.37 jest według autora ostatnią dla 1.19.2. Gdyby nowsza to naprawiła, dodatek trzeba usunąć.

Receptury dla przedmiotów Every Compat, które ich nie mają, są osobno w `kubejs/server_scripts/recipes/everycompat.js`.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
