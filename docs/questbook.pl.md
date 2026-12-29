# Książka z questami

[English](questbook.md) | **Polski**

Poradnik, który prowadzi gracza przez większość modów w paczce. Działa na FTB Quests. Pliki są w `config/ftbquests/quests/`:

- `data.snbt` i `chapter_groups.snbt`: ustawienia książki i cztery grupy rozdziałów. Autorzy rozdziałów ich nie zmieniają.
- `chapters/<nazwa>.snbt`: jeden rozdział, razem z tekstami.

Po każdej zmianie uruchom `packwiz refresh`, tak jak przy innych plikach w `config`.

## Rozdziały

| NN | Plik | Mody | Questów |
|---|---|---|---|
| 01 | `start` | Akashic Tome, Sophisticated Backpacks, Waystones, Storage Drawers, Nature's Compass, Carry On, Open Parties and Claims, Shoppy | 14 |
| 02 | `jedzenie` | Farmer's Delight, Cooking for Blockheads, Brewin' and Chewin', Farmer's Respite, Neapolitan, Slice & Dice, Nether's Delight | 12 |
| 03 | `budowanie` | Supplementaries, Quark, FramedBlocks, Rechiseled, Exposure, Design n' Decor, Copycats+, Effortless Building, Elevator Mod, Joy of Painting, Etched, Fairy Lights, Clayworks, Decorative Blocks, Create Deco, Valhelsia Furniture, Interiors, Chalk, XercaMusic, Engineer's Decor | 26 |
| 04 | `create` | Create, Vintage Improvements, Crafts & Additions, Steam 'n' Rails, Enchantment Industry, Diesel Generators, Ore Excavation, Big Cannons, Create Utilities, Dreams & Desires, Hypertube, Smarter Contraption Storage, Sound of Steam, Railways Navigator, Create Connected, Estrogen, Broken Bad | 41 |
| 05 | `immersive_engineering` | Immersive Engineering, Immersive Petroleum | 28 |
| 06 | `mekanism` | Mekanism, Generators, Tools, Additions | 30 |
| 07 | `pneumaticcraft` | PneumaticCraft, Compressed Creativity | 27 |
| 08 | `ae2` | Applied Energistics 2, Wireless Terminals, Applied Mekanistics, ME Requester, Ars Énergistique, Applied Botanics | 29 |
| 09 | `automatyzacja` | Integrated Dynamics i Tunnels, Modular Routers, Flux Networks, Ender Storage, CC: Tweaked, Integrated Terminals, Dark Utilities, Advanced Peripherals, Engineer's Decor | 28 |
| 10 | `magia` | Ars Nouveau z Ars Elemental, Botania, Iron's Spells, Malum, Forbidden & Arcanus, Ars Creo, Too Many Glyphs | 35 |
| 11 | `swiat_i_walka` | Tetra, Artifacts, Alex's Mobs, Aquamirae, Domestication Innovation, Spirit, Biomancy, Guard Villagers, Goblin Traders, YUNG's Better Dungeons, YUNG's Better Desert Temples, The Conjurer | 29 |
| 12 | `kolonie` | MineColonies, Domum Ornamentum | 17 |
| 13 | `statki` | Valkyrien Skies z Eureką, Valkyrien Sails, Immersive Aircraft, Man of Many Planes, Trackwork, VS Hose Connectors, Little Logistics, Little Contraptions, More Minecarts | 22 |
| 14 | `wymiary` | Twilight Forest, Aether, Blue Skies, Deeper and Darker, Enlightend | 25 |
| 15 | `kosmos` | Ad Astra, Ad Astra Giselle Addon | 17 |
| 16 | `trofea` | najtrudniejszy przedmiot z każdego z 20 modów i Youngwilcy Star za całość | 21 |

## Format

Nagłówek pliku (`id`, `group`, `order_index`, `filename`) zostaje bez zmian. Możesz poprawić `title`, `subtitle` i `icon` rozdziału. Quest wygląda tak:

```
{
	id: "5104000000000200"
	x: 2.0d
	y: 0.0d
	title: "Pierwszy obrót"
	description: [
		"Pierwszy akapit."
		""
		"Drugi akapit, z &6wyróżnionym&r słowem."
	]
	dependencies: ["5104000000000100"]
	tasks: [{ id: "5104000000000210", type: "item", item: "create:water_wheel" }]
	rewards: [{ id: "5104000000000221", type: "item", item: "minecraft:iron_ingot", count: 5 }]
}
```

**Identyfikatory** mają 16 znaków: `51` + `NN` + `00000000` + `QQ` + `KK`.

- `NN` to numer rozdziału z tabeli, a `QQ` numer questa w rozdziale, szesnastkowo od `01`.
- `KK` to `00` dla questa, `10`–`1F` dla jego zadań i `21`–`2F` dla nagród.
- Nie zmieniaj identyfikatora questa, który jest już w `main`, bo gracze straciliby w nim postęp.

**Zadania:**

| `type` | Pola | Kiedy |
|---|---|---|
| `item` | `item`, opcjonalnie `count: 4L` | domyślny wybór, przedmiot wykrywa się sam i zostaje u gracza |
| `kill` | `entity`, `value: 1L` | bossowie i moby |
| `dimension` | `dimension` | wejście do wymiaru |
| `advancement` | `advancement`, `criterion: ""` | gdy mod ma pasujące osiągnięcie |
| `checkmark` | `title` | tylko gdy czynności nie da się wykryć; gracz sam odhacza |

Dowolny przedmiot z tagu: `item: { id: "itemfilters:tag", Count: 1b, tag: { value: "minecraft:planks" } }`. Takie zadanie musi mieć własny `title` i `icon`.

**Nagrody** to zawsze przedmioty (`type: "item"`), bez doświadczenia. `count` pisz bez litery `L`, najwyżej 32 sztuki. Każdy członek drużyny odbiera swoją nagrodę.

- W środku ścieżki daj porządną porcję materiałów do następnego questa. Nagroda ma być odczuwalna, ale gotowy przedmiot gracz robi sam.
- Licz sztuki z receptury lub budowli: daj najwyżej tyle, ile następny quest naprawdę zużyje, żeby resztki nie zaśmiecały ekwipunku.
- Nagroda nie może od razu załatwiać następnego questa. Policz, ile z niej da się zrobić: ma wystarczyć najwyżej na połowę zadania, a brakująca część powinna wymagać pracy, a nie jednego patyka.
- Dołóż coś, co pomaga używać rzeczy z tego questa: ulepszenie, narzędzie albo drugą maszynę, na przykład drugi Inscriber. Zamiast ulepszeń prędkości dawaj te, które oszczędzają lub magazynują energię, bo na początku gracz ma mało prądu.
- Nie dawaj rzeczy bez wartości, takich jak bruk czy zwykłe piece, ani dużych ilości bloków maszyn, z których dałoby się budować ściany.
- Prosty quest, zwłaszcza na początku, może dać porcję ciekawego jedzenia. Bez zup, napojów, lodów i patyczków: po zjedzeniu nie może zostać miska, butelka ani patyk.
- Ostatni quest odnogi lub rozdziału daje ważny element z moda, najlepiej taki, którego książka jeszcze nie pokazała. Gracz ma pomyśleć „co fajnego można z tym zrobić?”.
- Nagroda nie może sama zaliczyć zadania z innego questa. Pilnuje tego `check`; bez `--data` nie sprawdza zadań na tag.
- Nowe nagrody numeruj od `21`. Numer `20` miały dawne nagrody z doświadczeniem, a kto je odebrał, nie dostałby przedmiotu.

**Układ:** pierwszy quest (`QQ` = `01`) leży w punkcie 0, 0 i jest jedynym bez zależności. Kolejne układaj w prawo co 2 jednostki, a odnogi w górę i w dół co 1,5–2. Questy nie mogą na siebie nachodzić, a linie zależności nie mogą się przecinać ani przechodzić przez ikony innych questów. `check` tego pilnuje. Zależności prowadzą tylko do questów z tego samego rozdziału.

**Rozdział `trofea`** jest wyjątkiem: 20 questów nie ma zależności, a środkowy (`QQ` = `01`) zależy od każdego z nich. Po dodaniu questa dopisz go do zależności środkowego, `check` tego pilnuje. Środkowy ma `progression_mode: "linear"`, bo inaczej dałoby się go odhaczyć od razu. Nagroda, `kubejs:youngwilcy_star`, powstaje w `kubejs/startup_scripts/items.js`, nie ma receptury ani żadnej funkcji.

## Styl

- Pisz po polsku, na „ty”, prostymi zdaniami. Zakładaj, że gracz zna Minecrafta, ale nie zna tego moda.
- Quest odpowiada na trzy pytania: co to jest, po co to robić i jaki jest następny krok. Wystarczy 2–5 zdań.
- Nazwy przedmiotów, bloków i modów podawaj po angielsku, dokładnie jak w grze. Większość modów nie ma polskiego tłumaczenia, a tak samo nazywają się na wiki i w podręcznikach.
- Zwykły znak `&` zapisuj jako `\\&` (na przykład `"Crafts \\& Additions"`), a `{` jako `\\{`. Inaczej gra pokaże zamiast wiersza czerwony komunikat o błędzie.
- Nie przepisuj receptur ani liczb z nich. Gracz klika przedmiot w zadaniu, żeby zobaczyć recepturę, a paczka zmienia część receptur.
- Odsyłaj do podręcznika moda, jeśli go ma. Gracz dostaje go w Akashic Tome. Przedmioty z Create mają samouczki w grze (przytrzymaj W na przedmiocie).
- W pierwszym queście napisz, o czym jest rozdział i czego potrzeba, żeby zacząć.
- Ostrzegaj przed tym, co może zniszczyć bazę lub zabić gracza.

## Wzory z innych paczek

Wzorujemy się na **kolejności i układzie**: co jest pierwsze, od czego zależy, gdzie są odnogi. Teksty piszemy własne, bo questbooki innych paczek są zwykle chronione prawem autorskim. Nie kopiuj ich ani nie tłumacz.

Warto przejrzeć paczki na 1.19.2 (questy są w zipie, w `overrides/config/ftbquests/quests/chapters`):

- **E9**: [Enigmatica 9 1.27.0](https://mediafilez.forgecdn.net/files/8161/103/Enigmatica9-1.27.0.zip), najlepszy wzór dla modów technicznych. Pomijaj pliki `*_expert`.
- **ATM8**: [All the Mods 8 1.0.23](https://mediafilez.forgecdn.net/files/4704/615/All%20the%20Mods%208-1.0.23.zip), dobry wzór dla magii i wymiarów.
- **CK**: [Crafted Knowledge 1.0.10](https://mediafilez.forgecdn.net/files/4688/410/Crafted%20Knowledge-1.0.10.zip), paczka poradnikowa z krótkimi rozdziałami dla początkujących.
- **CA**: [Create Airships 1.2.0](https://mediafilez.forgecdn.net/files/4719/34/create-airships-1.2.0.zip).

| Rozdział | Co przejrzeć |
|---|---|
| `start` | CK `start`, `storage_beginner`; ATM8 `welcome`, `storage`; E9 `storage` |
| `jedzenie` | CK `cooking`, `farming_beginner`; ATM8 `food_and_farming` |
| `budowanie` | CK `building`; E9 `building` |
| `create` | E9 `create`; CK `create_beginner`, `create_casual`, `create_advanced` |
| `immersive_engineering` | E9 `immersive_engineering` |
| `mekanism` | E9 `mekanism`; CK `mekanism_beginner`; ATM8 `mekanism_reactors` |
| `pneumaticcraft` | E9 `pneumaticcraft_repressurized`; CK `pc_casual` |
| `ae2` | E9 `applied_energistics_2`; CK `ae2_casual` |
| `automatyzacja` | E9 `automation`; CK `id_beginner`, `computercraft_casual`, `ender_storage` |
| `magia` | E9 i ATM8 `ars_nouveau`; ATM8 `botania`; CK `botania_beginner` |
| `swiat_i_walka` | CK `mobs`; E9 `adventure`, `tools` |
| `statki` | CA `getting_started` |
| `wymiary` | ATM8 `twilight_forest`, `blue_skies` |
| `kosmos` | CK `ad_astra_casual` |

Dla `kolonie` te paczki nie mają wzoru, więc idź za kolejnością z podręcznika MineColonies. Samą kolejność, bez tekstów, wypisze `python3 tools/questbook.py outline PLIK.snbt`.

## Sprawdzanie

Każdy quest musi dać się ukończyć w trybie przetrwania.

1. Uruchom `python3 tools/questbook.py check <rozdział> --data <folder>`. Skrypt sprawdza format, identyfikatory, zależności, układ oraz to, czy przedmioty, moby, wymiary i osiągnięcia istnieją w paczce. Nie może być żadnego błędu.
2. Ostrzeżenie „nie ma receptury” sprawdź ręcznie: czy przedmiot wypada z moba, leży w skrzyni albo rośnie w świecie. Jeśli nie wiesz, skąd go wziąć, zmień zadanie. Przedmiotów tylko z trybu kreatywnego nie używaj.
3. Sama receptura nie wystarczy. Przejrzyj w `recipes.tsv`, z czego powstaje przedmiot, i sprawdź zmiany paczki w `kubejs/server_scripts/recipes` i `kubejs/data`.
4. Sprawdź w podręczniku lub na wiki, czy opis pasuje do wersji moda z `mods/`. W nowszych wersjach wiele modów działa inaczej.

Folder `--data` to spis z działającego serwera paczki: `items.tsv` (przedmioty i nazwy), `recipes.tsv`, `loot.tsv`, `tags.tsv`, `entities.txt`, `dimensions.txt` i `advancements.txt`. Nie ma go w repozytorium, bo zmienia się z każdym modem. Przedmiot znajdziesz poleceniem `python3 tools/questbook.py find "water wheel" --data <folder>`.

## Edytor w grze

Nie zapisuj książki edytorem w grze prosto do repozytorium. Edytor zmienia kolejność pól we wszystkich plikach.
