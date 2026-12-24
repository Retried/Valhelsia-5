# Trade List Fix

Mały dodatek do Just Enough Resources dla Minecraft 1.19.2 i Forge. Potrzebny tylko graczowi, serwer go nie używa.

## Co naprawia

Just Enough Resources pokazuje wymiany wieśniaków w EMI i JEI. Pyta każdą wymianę o przykładową ofertę, ale nie podaje wieśniaka. Wymiany z Valhelsia Structures, Blue Skies i Iron's Spells chcą odczytać jego świat i zgłaszają błąd. Wtedy znika cały zawód: kartograf, dwa zawody z Blue Skies (stargazer i shoveler) oraz wędrowny handlarz.

Dodatek:

- podaje wymianom pomocniczego wieśniaka, który nie istnieje w świecie gry;
- pomija wymianę, która mimo to zgłasza błąd, zamiast całego zawodu;
- nie kończy listy na wymianie bez oferty. Wcześniej przepadały wszystkie następne wymiany z tego poziomu.

Wymiany map do budowli nadal się nie pokazują, bo mapę może utworzyć tylko serwer.

Dodatek jest nieoficjalny, na licencji MIT i nie zawiera kodu Just Enough Resources.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
