# Statki i działa na zajętym terenie

Dwie poprawki do Open Parties and Claims 0.34.x. Obie działają po stronie świata.

## Statki (`shipclaims`)

Valkyrien Skies 2 trzyma bloki statków w chunkach bardzo daleko od miejsca, w którym statek widać. Tamte chunki nie należą do nikogo, więc na statku stojącym nad zajętym terenem obcy mógł wszystko otworzyć, rozbić i wysadzić.

Teraz cały statek liczy się tak, jakby stał w chunku, **nad którym jest jego środek**:

| Kto i co robi | Statek nad cudzym terenem | Statek nad wolnym terenem |
|---|---|---|
| obcy niszczy bloki, otwiera skrzynie i drzwi | nie może | może |
| obcy siada za sterem lub na siedzeniu pustą ręką | może | może |
| obcy kuca i klika ster (menu, w którym rozbiera się statek z Eureki) | nie może | może |
| wybuch niszczy bloki statku | nie | tak |
| właściciel terenu | wszystko | wszystko |

- Ster działa zawsze, bo inaczej pilot utknąłby nad cudzym terenem. **Obcy może więc odlecieć cudzym statkiem**, a poza zajętym terenem statek przestaje być chroniony.
- Listę sterów i siedzeń określa tag bloków `dryguy_essentials:ship_controls`.
- Własny statek nad cudzym terenem też jest zablokowany, dopóki nie odleci, bo mod nie wie, czyj jest statek.
- Kontrapcje Create i tłoki sprawdzają teren po staremu. Wiertła na statku nadal nie ruszą zajętego terenu.

## Działa (`cannonclaims`)

Create Big Cannons 5.6.0 pyta Open Parties and Claims tylko o główny wybuch. Bez pytania działały: przebijanie ścian przez pocisk, pękanie bloków wokół trafienia, działka automatyczne, odłamki oraz ogień z pocisków z płynem.

Teraz pocisk może na zajętym terenie tyle, ile wybuch. Decyduje o tym ta sama opcja właściciela terenu, która dotyczy wybuchów. Obrażenia graczy i mobów zostają bez zmian.

**Pociski nie pamiętają, kto strzelał, więc własny teren też jest przed nimi chroniony.** Kto chce strzelać do swoich ścian, musi zezwolić na wybuchy w ustawieniach terenu.
