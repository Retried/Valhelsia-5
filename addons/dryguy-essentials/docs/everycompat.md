# Brakujące bloki Every Compat

Every Compat dodaje bloki innych modów w brakujących rodzajach drewna. Pomija te, które już istnieją. W wersji 2.5.32 przepisano to sprawdzanie i zginęły dwa wyjątki, więc mod pomija też bloki, które mają tylko taką samą nazwę:

- słupki Valhelsia Structures, gdy mod z drewnem ma własne słupki w stylu Quarka (np. `atmospheric:aspen_post`). Bez nich nie da się też zrobić ciętych słupków, bo powstają ze zwykłych;
- żywopłot, dywan i stos liści z mangrowca Twilight Forest, bo Quark i Woodworks mają takie same bloki dla zwykłego mangrowca.

Dodatek przywraca oba wyjątki. Bloki mają te same nazwy co w Every Compat 2.5.31 i starszych, więc stare światy je odczytają.

Nie przywraca 11 pustych kłód i okorowanego słupka kwitnącej azalii z Ecologics. Autor Every Compat usunął je celowo, bo te drewna nie mają okorowanej kłody albo blok wyglądał tak samo jak inny.

Every Compat ma zastrzeżone wszystkie prawa, więc poprawka działa z zewnątrz i nie zawiera jego kodu. Wersja 2.5.37 jest według autora ostatnią dla 1.19.2. Gdyby nowsza to naprawiła, tę część trzeba usunąć.

## Receptury i modele

Dwie rzeczy, których Every Compat nie potrafi zrobić, są tu jako zwykłe pliki JSON:

- `data/valhelsia/recipes/crafting/every_compat`: 43 receptury dla przedmiotów, które ich nie mają. Every Compat kopiuje recepturę wersji dębowej i zamienia drewno, a gdy drewno nie ma okorowanej kłody, bloku kory lub półbloku pod znaną nazwą, receptura nie powstaje. Każda działa tylko wtedy, gdy jej przedmiot jest w grze.
- `assets/everycomp/models/block/vs/ad_astra`: 16 modeli słupków z trzonów Ad Astra (aeronos i strophar), które bez nich nie mają tekstury.

Wcześniej robiły to skrypty KubeJS. Nazwy receptur (`valhelsia:crafting/every_compat/...`) są te same.
