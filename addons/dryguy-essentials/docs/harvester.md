# Mechanical Harvester i uprawy z modów

Poprawka do Create 0.5.1 (`harvester`). Harvester zbiera sześć roślin, które wcześniej omijał, wyrywał albo zbierał bez owoców. Zbiera tylko dojrzałe, a roślina zostaje i odrasta.

| Roślina | Mod | Co daje zbiór | Co zostaje |
|---|---|---|---|
| Brewberry (trzy kolory) | Blue Skies | 1–2 owoce, na farmlandzie i podzolu do 4 | krzak bez owoców |
| Mulberry | Upgrade Aquatic | 1 lub 2 owoce, zależnie od pnącza | pnącze bez owoców |
| Azure Berry | Enlightened End | 2–3 owoce | pnącze bez owoców |
| Wysoki aloes | Atmospheric | 3 kwiaty, 1 nasiono, 3–7 liści, jak przy użyciu nożyc | niski aloes |
| Wanilia | Neapolitan | 1 strąk z każdego ściętego bloku | dolna część pnącza |
| Krzew jagód | Aether | tyle co przy zbiorze ręką | krzew bez jagód |

## Jak ustawić Harvester

- **Wanilia:** na drugim bloku pnącza lub dalej, licząc od miejsca, z którego rośnie. Pierwszy blok zawsze zostaje. Pnącze jest ścinane od Harvestera do końca, ale tylko w tym samym chunku.
- **Wysoki aloes:** na górnym bloku. Na dolnym Harvester zetnie aloes, gdy jest jeszcze niski.

## Czego łatka nie zmienia

- Gdy w konfiguracji Create wyłączone jest `harvesterReplants`, Harvester działa po staremu.
- Na zajętym terenie, na którym konstrukcja nie ma uprawnień (Open Parties and Claims), te rośliny zostają nietknięte.
- Elevibloom i Cattail Harvester nadal wyrywa.

## Jak to działa

Create pyta o każdy blok, na który wjeżdża Harvester, czy to dojrzała roślina. Tuż przed tym pytaniem łatka sprawdza, czy blok jest na powyższej liście. Rośliny są rozpoznawane po nazwie, więc żaden z tych modów nie jest wymagany.
