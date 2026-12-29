# Poprawki błędów z logów

Pliki, które naprawiają błędy modów bez zmieniania samych modów. Po aktualizacji moda warto sprawdzić, czy dana poprawka jest jeszcze potrzebna.

- Słupki Every Compat, także te z drewna Ad Astra bez tekstury, naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/everycompat.md).
- `config/openloader/resources/Log Fixes`: brakujące lub błędne modele, tekstury i dźwięki.
  - Modele Interiors i Vintage Improvements są bez ścianek, które nie miały tekstury.
  - Cztery krótkie, ciche pliki zastępują brakujące dźwięki Iron's Spells i Supplementaries.
  - Wzory flag i ikony efektów, których nie dostarcza żaden mod, mają proste zastępcze obrazki. Wzory flag są przezroczyste, więc na fladze nie widać danego wzoru.
  - `assets/twilightdelight`: modele czterech kotłów z koktajlami, dopasowane do Neapolitan z paczki.
  - `assets/create/models/block`: puste modele `small_tire` i `belt`, do których odwołuje się Trackwork.
  - Sekcja `filter` w `pack.mcmeta` ukrywa błędne pliki czterech kotłów z koktajlami z Twilight's Flavors & Delight, bo gra czyta także przesłonięte wersje.
  - `assets/jei/textures/gui`: obrazki `gui_vanilla.png` i `slot.png` ze starszego Just Enough Items 11.16.0.1048 (autor mezz, licencja MIT). Nowsze JEI je usunęło, a Clayworks, Woodworks i Just Enough Breeding nadal rysują z nich tło swoich zakładek. Bez nich w EMI widać czarno-fioletowe pole.
  - `assets/betterjukebox`: własny obrazek płyty Defying Starlight z Blue Skies. Better Jukeboxes nie umie go zrobić sam, więc w szafie grającej płyta była czarno-fioletowa.
- Wymiany wieśniaków pomijane przez Just Enough Resources naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/tradelist.md).
- Maszyny Immersive Engineering, których EMI i JEI nie pokazywały przy grze na serwerze, naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/multiblocklist.md).
- `config/openloader/data/Log Fixes`: ukrywa tabele łupów, osiągnięcia i receptury, które odwołują się do nieistniejących przedmiotów (sekcja `filter` w `pack.mcmeta`), i poprawia tagi, których gra przez takie odwołania nie wczytywała w ogóle, na przykład `minecraft:rails`.
  - `create:fan_transparent`: Create Utilities wpisał swoje kraty Void Steel do złego tagu i ze złą nazwą. Tutaj są w dobrym, więc przepuszczają powietrze z wentylatora tak jak inne kraty.
  - Pozostałe tagi mają `replace: true`. Nowy mod, który dopisuje się do `minecraft:rails`, trzeba dopisać także tutaj.
- `config/simple-rpc/simple-rpc.toml`: status na Discordzie zapisany w układzie 27, którego wymaga Simple Discord RPC 4.1.4. Starszy układ mod kasował przy pierwszym starcie i wpisywał własne teksty bez nazwy paczki.
