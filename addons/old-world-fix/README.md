# Old World Fix

Mały własny mod dla Minecraft 1.19.2 i Forge. Pilnuje, żeby świat z Valhelsii 5 (5.3.0) nic nie stracił po przejściu na tę paczkę. Potrzebny tam, gdzie jest świat: na serwerze albo u gracza w grze jednoosobowej. Gracz bez niego wejdzie na serwer.

Dzikie pałki i suche krzaki zamienia osobny dodatek, `environmentalfix`. Potrzebne są oba.

## Co naprawia

**Biomy.** Nowsze wersje Atmospheric, Environmental i Integrated Dynamics przesuwają granice biomów na całej mapie. Nowy teren w starym świecie nie pasowałby do starego w ok. 44% miejsc. Świat zapisany ze starszymi wersjami tych modów dostaje plik `data/oldworldfix_biomes.txt` i zachowuje dawny układ. Nie ma w nim więc nowych biomów. Kto je woli, wpisuje w pierwszej linii `new` zamiast `old` i uruchamia świat ponownie. Nowe światy mają od razu nowy układ.

**Bloki, przedmioty i moby bez odpowiednika.** Bez dodatku znikają.

| Było | Jest |
|---|---|
| 11 pustych kłód z Every Compat | pełna kłoda z tego samego drewna, a z archwood niebieska |
| słupek ze struganej kwitnącej azalii (Quark) | słupek ze struganej azalii |
| skrzynki marakui i kaczka w marakui (przedmioty) | te same pod nową nazwą |
| ciasto battenberg | wykwintne ciasto battenberg |
| worek nasion pałki | blok puchu pałki |
| skrzynka trufli | postawiona: pusta beczka, w ekwipunku: jedna trufla |
| purée i ciasto z trufli | trufla |
| mikstura witalności | mikstura regeneracji |
| `zombie_deer`, `fennec_fox`, `flying_scarab` | jeleń, lis, skarabeusz |

**Zawartość bloków.** Zmienił się jej zapis, a mody nie czytają starego:

- karty w NBT Extractor (Integrated NBT),
- zaklęcia na postawionych butlach powietrza z Create,
- woda w kotle alchemicznym z Iron's Spells.

**Pozostałe:**

- Liście wisterii 7 bloków od pnia nie opadają. Nowe Environmental skróciło ten zasięg o 1.
- Kominy diesla ze Steam 'n' Rails nie obracają się do góry nogami, także na pociągach.
- Nieotwarte skrzynie w górskich wieżach (Iron's Spells) i pustynnych kapliczkach (Atmospheric) nie są puste.

Bez odpowiednika zostaje byt `treasure_chest` z Rotten Creatures.

## Kiedy musi być w paczce

**Przed pierwszym otwarciem starego świata.** Gra przy zapisie gubi to, czego nie rozpoznała, i nadpisuje listę starych wersji modów, po której dodatek poznaje stary świat. Jeśli świat był już otwarty bez dodatku, utwórz plik `data/oldworldfix_biomes.txt` ze słowem `old`. Teren wygenerowany w międzyczasie zostanie przesunięty, a straconych rzeczy to nie przywróci.

Teren jest zamieniany dopiero wtedy, gdy gra go wczyta, dlatego dodatek musi zostać w paczce na stałe.

Układ biomów zależy od konkretnych wersji Blueprint i TerraBlender, dlatego dodatek wymaga dokładnie 6.2.0 i 2.0.1.166. Po aktualizacji Atmospheric albo Environmental sprawdź w logu, czy przy wczytywaniu starego świata nie ma błędu `Unknown version of biome slice`.

## Budowanie

JDK 17: `./gradlew build`. Gotowy plik pojawi się w `build/libs/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
