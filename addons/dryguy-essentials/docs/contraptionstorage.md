# Magazyny na kontrapcjach

Poprawki Create i dwóch dodatków do niego. Bez nich można stracić albo powielić przedmioty. Działają w grze jednoosobowej i na serwerze.

## Create 0.5.1.i z innymi modami (`mountedstorage`)

- **Toolbox ze Smarter Contraption Storage:** po ponownym wczytaniu świata zmiana zawartości skrzynki narzędziowej na konstrukcji albo rozłożenie tej konstrukcji powodowało błąd, który wywraca serwer. Teraz skrzynka działa normalnie.
- **Crate z Quarka:** po ponownym wczytaniu świata konstrukcja nie widziała rzeczy w skrzyni, a rozłożenie kasowało pierwszy stos. Teraz zawartość zostaje, także ta zmieniona w trakcie ruchu.
- **Stół Tetry (`tetra:basic_workbench`) i Programmable Controller z PneumaticCraft:** konstrukcja wkładała do nich zebrane rzeczy, a po rozłożeniu te rzeczy znikały. Teraz te bloki nie są magazynem konstrukcji. To, co było w nich wcześniej, zostaje. Kolejne takie bloki można dopisać do tagu `create:contraption_inventory_deny`.

## Create Utilities 0.3.0 (`voidstorage`)

- **Wagonik ze skrzynią:** rozłożenie konstrukcji stojącej na takim wagoniku kasowało zawartość jego skrzyni. Dodatek przez pomyłkę traktował każdy zewnętrzny magazyn jak część konstrukcji. Teraz zawartość zostaje w wagoniku.
- **Void Chest:** przeniesienie rzeczy z shiftem nie oznaczało skrzyni do zapisu, więc po ponownym wczytaniu świata mógł wrócić stary stan. Teraz skrzynia się zapisuje.

## Smarter Contraption Storage 1.3.2 (`contraptionstorage`)

- **Szuflady ze Storage Drawers:** rzeczy zebrane do szuflady, która była pusta przy składaniu konstrukcji, znikały po rozłożeniu. Teraz zostają. Szuflada liczy też miejsce poprawnie dla przedmiotów w stosach po 16.
- **Szuflada kompaktująca:** na konstrukcji mieściła tylko 64 najmniejsze sztuki. Teraz ma pełną pojemność.
- **Magnes w plecaku z Sophisticated Backpacks:** gdy w magazynie mieściła się tylko część stosu, cały stos zostawał na ziemi i rzeczy się powielały. Teraz na ziemi zostaje tylko reszta.

Części dla szuflad i plecaków włączają się tylko wtedy, gdy są te mody.

## Ustawienie `AutoDumping`

Paczka ma w `config/Smarter_Contraption_Storage.toml` ustawienie `AutoDumping = false`. **Nie włączaj go.** Opróżnia ono wiadra zebrane przez konstrukcję. Gdy brakuje miejsca w zbiorniku, płyn przepada, a z 16 pustych wiader zostaje jedno. Łatka tego nie naprawia.
