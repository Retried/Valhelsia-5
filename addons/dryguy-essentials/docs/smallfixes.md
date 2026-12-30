# Drobne poprawki

W większości to błędy naprawione przez autorów w nowszych wersjach, których nie ma na Minecraft 1.19.2. Kod jest własny, nie skopiowany z tych modów.

| Pakiet | Mod | Co było źle | Co jest teraz |
|---|---|---|---|
| `wirelessterminal` | AE2WTLib 12.9.7 | przy uzupełnianiu z sieci mikstura lub zupa wracała do ME po użyciu, a miska lub butelka znikała | przedmioty, które się nie stackują, nie są uzupełniane ani odkładane, a miska zostaje w ręce |
| `dragonfruit` | Atmospheric 5.1.2 | zapis świata podczas toczenia się kwitnącego smoczego owocu mógł wyłączyć grę | owoc zapisuje i wczytuje kierunek oraz czas toczenia |
| `requester` | ME Requester 1.1.4 | przy braku składników zamówienie ciągle liczyło plan od nowa, a zamówienia mogły pomylić swoje plany | kolejne próby co 1, 2, 4 i dalej do 30 sekund, każde zamówienie ma własny plan |
| `cookingpot` | Farmer's Delight 1.2.4 | posiłek wyjęty miską mógł wrócić po ponownym wczytaniu świata | garnek zapisuje się po wyjęciu |
| `crossbow` | Immersive Aircraft 0.7.11 | jedna strzała dawała dwa strzały i obie strzały dało się podnieść | wystrzelonych strzał nie można podnieść, tak jak w nowszych wersjach |
| `blueprint` | FramedBlocks 6.8.6 | projekt bloku z dwoma takimi samymi kamuflażami wymagał i zabierał 64 sztuki | zabiera 2 sztuki |
| `soulbound` | Ensorcellation 4.3.1 | przedmioty z Soulbound czekały na odrodzenie w ekwipunku martwego gracza, co mogło je zdublować | czekają w osobnych danych gracza |
| `copycatgate` | Create: Connected 0.9.4 z Copycats+ | postawienie Copycat Fence Gate z Create: Connected wyłączało grę | stawia się furtka z Copycats+, tak jak przy innych blokach Copycat |
| `milkcauldron` | Windswept 2.2.3 z Neapolitan 4.1.0 | Windswept szukał listy mleka w dawnym miejscu, więc drewniane wiadro nie działało z mlekiem w kotle | drewnianym wiadrem da się wlać i nabrać mleko |
| `malumparticles` | Malum 1.5.0.4 z Lodestone 1.4.2.90 | Malum szukał cząsteczek ekranu pod dawnym typem; gra wyłączała się przy pasku Soul Ward, a przedmioty Malum nie miały cząsteczek w oknach | pasek i cząsteczki działają |
| `malumsigns` | Malum 1.5.0.4 | gra nie znała tekstur tabliczek Runewood i Soulwood, więc postawiona tabliczka wyłączała grę, także po ponownym wejściu do świata | tabliczki się rysują i można na nich pisać |
| `unloadedsections` | Embeddium 0.3.44 | przy asynchronicznym ukrywaniu niewidocznych chunków (w paczce włączone) gra po dalekim teleporcie rysowała skrzynie i maszyny z chunków, które już zniknęły, i czasem się wyłączała | takie chunki są pomijane |
| `shipcannons` | Create Big Cannons 5.6.0 z Valkyrien Skies 2.4.12 | strzał z działa na statku wczytywał chunk z blokami statku, a po chwili go zwalniał, przez co statek przestawał działać | wczytywany jest chunk pod statkiem; ten sam błąd autorzy naprawili w wersji 5.10.2 |
| `chiselingpage` | Rechiseled 1.3.0 z EMI 1.1.26 | strona rzeźbienia w EMI była pusta: jeden blok i strzałka, bez wariantów | osobna strona dla EMI z listą wszystkich wariantów |
| `backtankinfo` | Jade Addons 3.6.0 z Create 0.5.1 | po spojrzeniu na postawiony Copper Backtank brakowało ilości powietrza | Jade pokazuje powietrze i pojemność |
| `holoremote` | More Minecarts 1.5.7 | pilot Holo Remote powodował błąd na granicy wysokości świata | gracz dostaje zwykły komunikat o limicie wysokości |
| `estrogen` | Estrogen 4.1.1 | efekt tabletki nałożony na moba powodował błąd serwera, bo potrzebne atrybuty ma tylko gracz | efekt na mobach nic nie robi, gracze dostają go bez zmian |

Po dołożeniu brakujących składników ME Requester może ruszyć z opóźnieniem do 30 sekund. Zmiana zamówienia uruchamia je od razu.

Jeśli gracz zginął przed dodaniem tej łatki i jeszcze się nie odrodził, jego przedmioty z Soulbound wrócą po staremu. Nie usuwaj moda, gdy ktoś jest na ekranie śmierci, bo czekające przedmioty przepadną.
