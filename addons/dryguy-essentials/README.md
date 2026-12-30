# Dryguy Essentials

Własny mod paczki dla Minecraft 1.19.2 i Forge. Zbiera w jednym pliku wszystkie łatki, które wcześniej były osobnymi modami.

**Musi być po obu stronach, w tej samej wersji:** u gracza i na serwerze. Inaczej gracz nie wejdzie na serwer.

| Część | Co daje | Działa z | Gdzie działa |
|---|---|---|---|
| [Stare światy](docs/oldworld.md) | świat z Valhelsii 5 (5.3.0) zachowuje układ biomów, bloki, przedmioty i zawartość bloków | Blueprint 6.2.0, TerraBlender 2.0.1.166, Atmospheric, Environmental | świat |
| [Dawne rośliny Environmental](docs/oldplants.md) | dzikie pałki i suche krzaki ze starego terenu stają się obecnymi roślinami | Environmental | świat |
| [Brakujące bloki Every Compat](docs/everycompat.md) | wracają słupki i bloki z liści, które Every Compat przestał dodawać, a 43 przedmioty dostają brakujące receptury | Every Compat od 2.5.32 | obie strony |
| [Kolejność danych mobów](docs/entitydata.md) | klient i serwer tak samo numerują dane mobów | — | obie strony |
| [Twilight Forest](docs/twilightforest.md) | poprawki i dwie zmiany walk z bossami z nowszych wersji | Twilight Forest 4.2.1518 | obie strony |
| [Wycieki pamięci](docs/memoryleak.md) | zamknięte światy i stare modele zwalniają pamięć, AE2 nie zawiesza ponownego wejścia | części dla Create, AE2, Tetra i Eureka | obie strony |
| [Pliki modów po wyjściu ze świata](docs/jaraccess.md) | wyjście ze świata nie psuje plików modów, więc przeładowanie zasobów i ponowne wejście nie wyłączają gry | Xaero's World Map 1.47.0, Open Parties and Claims 0.34.x | obie strony |
| [Dynamiczne modele](docs/dynamicmodels.md) | opcja ModernFix, która oszczędza pamięć, nie psuje łączonych tekstur, wind, maszyn AE2 i ośnieżonych roślin | ModernFix 5.28.3, Connectedness 2.0.1a, Snow! Real Magic! 6.5.4 | gracz |
| [Stare budowle modów](docs/oldstructures.md) | odkrywanie nowego terenu nie zawiesza świata na 1–2 sekundy przy budowlach z modów | ModernFix 5.28.3 | świat |
| [Kopie zapasowe](docs/backup.md) | przed kopią zapisują się wszystkie zmienione chunki, a kopia w toku nie trzyma w pamięci zamkniętego świata | Simple Backups 2.1.15 | świat |
| [Spawnery i forceload](docs/spawner.md) | farmy na forceloadowanych chunkach działają bez gracza, limit 100 mobów, wiedźmy i złosadnicy chodzą po całej działce | Open Parties and Claims 0.34.x | świat |
| [Powietrze na orbicie](docs/orbitair.md) | na stacjach kosmicznych zawsze jest powietrze | Ad Astra 1.12.x od 1.12.7 | świat |
| [Pusty przycisk FancyMenu](docs/fancymenu.md) | gra nie wyłącza się przy bardzo wąskich przyciskach | FancyMenu od 3.10.0 | gracz |
| [Lista wymian wieśniaków](docs/tradelist.md) | w EMI i JEI widać pominięte zawody | Just Enough Resources | gracz |
| [Maszyny Immersive Engineering](docs/multiblocklist.md) | w EMI i JEI widać budowę maszyn także na serwerze | Immersive Engineering od 9.2.4-170 | gracz |
| [PneumaticCraft](docs/pneumaticcraft.md) | koniec z powielaniem dronów, Solar Compressora i płynów | PneumaticCraft 1.19.2-4.3.15 | obie strony |
| [Mekanism](docs/mekanism.md) | kable i rury bez sieci nie wyłączają gry, pewniejszy zapis dużych konstrukcji | Mekanism 10.3.9 | obie strony |
| [Night vision z hełmu](docs/visionenhancement.md) | night vision z hełmu MekaSuit nie zajmuje miejsca na liście efektów na ekranie i w ekwipunku | Mekanism 10.3.9, Inventory HUD+ 3.4.26 | gracz |
| [Effortless Building](docs/effortlessbuilding.md) | tryb budowania nie wyłącza gry przy części bloków | Effortless Building 3.5 | gracz |
| [FerriteCore](docs/ferritecore.md) | zmiany z nowszych wersji: mniej pamięci, szybsze modele, poprawne błędy | FerriteCore 5.0.3 | obie strony |
| [Drobne poprawki](docs/smallfixes.md) | mniej duplikacji przedmiotów, mniej awarii i mniejsze obciążenie serwera | AE2WTLib, Atmospheric, ME Requester, Farmer's Delight, Immersive Aircraft, FramedBlocks, Ensorcellation, Create: Connected, Windswept, Malum, Embeddium, Create Big Cannons, Rechiseled, Jade Addons, More Minecarts, Estrogen | obie strony |
| [Magazyny na kontrapcjach](docs/contraptionstorage.md) | rzeczy na konstrukcjach Create nie znikają i się nie powielają, a skrzynka Toolbox nie wywraca serwera | Create 0.5.1.i, Quark, Tetra, PneumaticCraft, Create Utilities 0.3.0, Smarter Contraption Storage 1.3.2 | świat |
| [Dreams & Desires](docs/dreamsdesires.md) | gracze mogą niszczyć bloki na serwerze, świat się nie zawiesza, wiertła i narzędzia działają | Create: Dreams & Desires 1.2c | obie strony |
| [Harvester i uprawy](docs/harvester.md) | Mechanical Harvester zbiera sześć roślin z modów, które wcześniej omijał lub niszczył | Create 0.5.1 | świat |
| [Rury na statkach](docs/hypertubeships.md) | jazda rurą, kamera i wylot obracają się razem ze statkiem | Create Hypertube 0.6.0, Valkyrien Skies 2.4.x | obie strony |
| [Statki i działa na zajętym terenie](docs/shipclaims.md) | obcy nie rozbije ani nie okradnie statku nad cudzym terenem, a działa nie przebiją jego ścian | Open Parties and Claims 0.34.x, Valkyrien Skies 2.4.12, Create Big Cannons 5.6.0 | świat |
| [Okna maszyn na statkach](docs/shipmenus.md) | okna kilku modów nie zamykają się od razu po otwarciu na statku | Valkyrien Skies 2.4.12, Engineer's Decor, Create Big Cannons, Immersive Petroleum | obie strony |
| [Tłoki Quarka](docs/pistons.md) | tłoki nie rozrywają maszyn z wielu bloków ani bloków przypisanych do miejsca | Quark 3.4-418 | świat |
| [Toolgun tylko w creative](docs/vmodsurvival.md) | Toolgun nie działa w survivalu, a w trybie kreatywnym na cudzym terenie ani na duże odległości | VMod 1.9.1, Valkyrien Skies 2.4.12 | świat |
| [Znikanie pojazdów i statków](docs/shipdeletion.md) | usunięty pojazd z gąsienicami nie zawiesza świata | Valkyrien Skies 2.4.12 | świat |
| [Chunki po teleporcie](docs/chunksending.md) | gracz nie dostaje chunków z wymiaru, z którego właśnie wyszedł | Chunk Sending 2.8 | świat |
| [Opisy płynów z Aethera](docs/fluidtooltip.md) | opisy płynów w EMI i JEI działają z nowszym JEI | Aether (biblioteka Nitrogen 1.0.7), JEI od 11.81 | gracz |
| [Trackwork](docs/trackwork.md) | gąsienice widoczne od razu po złożeniu pojazdu | Trackwork 1.2.4.1 | gracz |
| [Żywe kolory](docs/vividcolors.md) | mocniejsze kolory świata z suwakiem w ustawieniach grafiki | suwak wymaga Embeddium od 0.3.43 | gracz |

"Świat" oznacza serwer albo grę jednoosobową.

## Zasady

- Część, której moda nie ma w grze, po prostu się nie włącza. Lista włączonych jest w logu, w linii `Active fixes`.
- Jeśli mod jest w wersji, której łatka nie zna, gra zatrzyma się przy starcie i poda wymaganą wersję. Po aktualizacji takiego moda trzeba sprawdzić łatkę i zmienić zakres w `mods.toml`.
- Jeśli ktoś ma jeszcze dawny osobny mod (na przykład `oldworldfix`), jego część tutaj się nie włącza, żeby nic nie działało dwa razy.
- **W starych światach zostają dawne nazwy:** plik `data/oldworldfix_biomes.txt` i znaczniki `spawnerfix:admitted` oraz `TwilightForestFixGroupSize`. Nie zmieniaj ich, bo istniejące światy straciłyby te dane.
- Mod musi być w paczce **przed pierwszym otwarciem starego świata** i zostać w niej na stałe.

## Budowanie

JDK 17: `./gradlew build`. Skopiuj plik z `build/libs/` do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.

Każda część ma własny pakiet i własny plik `dryguy_essentials.<część>.mixins.json`. Nową trzeba dopisać w `Fix.java`, a jej mod w `mods.toml`.

## Licencja

Całość jest na LGPL-2.1 (`LICENSE`), bo część `twilightforest` przenosi kod Twilight Forest. Pozostałe części są też dostępne na licencji MIT (`LICENSE-MIT`). Część `ferritecore` korzysta ze zmian z nowszych wersji FerriteCore, których autorem jest malte0811, a pomysł na jedną z nich dał KJP12 (MIT, `LICENSE-FERRITECORE`). Część `mekanism` powtarza dwie małe poprawki z Mekanism 10.4 (MIT). Mod jest nieoficjalny i nie zawiera kodu ani plików innych poprawianych modów.

Gotowy opis na stronę CurseForge: [CURSEFORGE.md](CURSEFORGE.md).
