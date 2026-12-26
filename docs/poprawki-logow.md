# Poprawki błędów z logów

Pliki, które naprawiają błędy modów bez zmieniania samych modów. Po aktualizacji moda warto sprawdzić, czy dana poprawka jest jeszcze potrzebna.

- `kubejs/client_scripts/cut_post_models.js`: tekstury słupków z drewna Ad Astra, których Every Compat nie potrafi zrobić. Pozostałe słupki naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/everycompat.md).
- `config/openloader/resources/Log Fixes`: brakujące lub błędne modele, tekstury i dźwięki.
  - Modele Interiors i Vintage Improvements są bez ścianek, które nie miały tekstury.
  - Cztery krótkie, ciche pliki zastępują brakujące dźwięki Iron's Spells i Supplementaries.
  - Wzory flag i ikony efektów, których nie dostarcza żaden mod, mają proste zastępcze obrazki. Wzory flag są przezroczyste, więc na fladze nie widać danego wzoru.
  - `assets/twilightdelight`: modele czterech kotłów z koktajlami, dopasowane do Neapolitan z paczki.
  - `assets/jei/textures/gui`: obrazki `gui_vanilla.png` i `slot.png` ze starszego Just Enough Items 11.16.0.1048 (autor mezz, licencja MIT). Nowsze JEI je usunęło, a Clayworks, Woodworks i Just Enough Breeding nadal rysują z nich tło swoich zakładek. Bez nich w EMI widać czarno-fioletowe pole.
- Wymiany wieśniaków pomijane przez Just Enough Resources naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/tradelist.md).
- Maszyny Immersive Engineering, których EMI i JEI nie pokazywały przy grze na serwerze, naprawia [Dryguy Essentials](../addons/dryguy-essentials/docs/multiblocklist.md).
- `config/openloader/data/Log Fixes`: ukrywa tabele łupów, osiągnięcia i receptury, które odwołują się do nieistniejących przedmiotów (sekcja `filter` w `pack.mcmeta`), i poprawia tagi, których gra przez takie odwołania nie wczytywała w ogóle, na przykład `minecraft:rails`.
  - Te tagi mają `replace: true`. Nowy mod, który dopisuje się do `minecraft:rails`, trzeba dopisać także tutaj.
