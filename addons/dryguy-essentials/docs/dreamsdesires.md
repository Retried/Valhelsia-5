# Create: Dreams & Desires

Poprawki do wersji 1.2c dla 1.19.2 (`dreamsdesires`). To niedokończona beta, a nowszej wersji dla 1.19.2 nie ma. Bez poprawek nie nadaje się na serwer. Mod i łatka są potrzebne po obu stronach.

## Bez nich gra się psuje

- **Niszczenie bloków na serwerze:** żaden gracz nie mógł rozbić żadnego bloku, niczym. Wiertło i piła próbowały wysłać pakiet gracza z serwera.
- **Giant Gear na granicy chunków:** serwer potrafił zawiesić się na zawsze przy wczytywaniu świata, bo światło i wczytywanie chunków czekały na siebie nawzajem.
- **Brass Gearbox:** wyłączał grę każdemu, kto go zobaczył.
- **Szukanie w creative:** wpisanie czegokolwiek w wyszukiwarkę trybu kreatywnego wyłączało grę, bo opis plecaka odrzutowego wymagał wczytanego świata, a wyszukiwarka go nie podaje.
- **Siekiery:** mod psuł w całej grze listę bloków dla siekiery, więc drewno rąbało się jak ręką. To naprawia skrypt `kubejs/server_scripts/tags/block_tags_remove.js`, nie łatka.

## Maszyny

- **Wiertło modułowe, głowica przetapiająca:** po zabraniu wyniku receptura pieca dawała nic, aż do przeładowania serwera.
- **Wiertło modułowe, głowica z zaklęciami:** nie działała, a zaklęcia trafiały do pustego przedmiotu wspólnego dla całej gry. Teraz Fortune i Silk Touch działają.
- **Wiertło modułowe, głowica krusząca:** kasowała bloki, których nie da się skruszyć, na przykład skrzynie. Teraz wypadają normalnie.
- **Wiertło modułowe, wygląd:** w modzie brakowało pliku i blok był fioletowo-czarny.
- **Prasa hydrauliczna:** wyłączała grę, gdy inny mod pytał ją o zbiornik bez podania strony.
- **Giant Gear:** wypadał tylko w trybie kreatywnym, a w survivalu znikał.

## Narzędzia

- **Excavation Drill i Deforester Saw:** działają na serwerze, także opcja odwracająca Shift, osobno dla każdego gracza.
- **Handheld Block Zapper:** drugi i trzeci poziom twardości były nieosiągalne, a pierwszy darmowy.
- **Clockwork Crossbow:** nie wyłącza gry w rękach moba.
- **Plecak odrzutowy:** nie zabiera lotu, który dał inny mod. Postawiony jako blok zachowuje powietrze, zaklęcia i zużycie.
- **Item Stockpile:** przy dokładaniu całej warstwy mod sprawdza teraz właściwe miejsce i liczy właściwą liczbę sztuk.

## Ustawienia paczki

- `config/create_dd-common.toml`: opcja `disableWorldGen` w tej wersji **nie działa**. Kamienie wyłącza dopiero `frequency = 0.0` przy każdym złożu.
- Gabbro powstaje z granitu w piecu, dolomit z diorytu, a zwietrzały wapień przy płukaniu wapienia. Brekcja nie miała żadnej receptury, więc dodaje ją KubeJS: gabbro i żwir dają dwie sztuki.
- `config/create_dd-client.toml`: przycisk moda w menu jest wyłączony, bo nachodził na menu paczki. Opcja piły `invertDeforesterSawFunction` jest włączona, żeby piła działała tak, jak mówi jej opis: ścina całe drzewo bez Shiftu.

## Co zostaje

- Ster statku (Helm) nie ma receptury i po rozbiciu nic z niego nie wypada.
