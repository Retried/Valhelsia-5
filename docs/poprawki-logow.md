# Poprawki błędów z logów

Pliki, które naprawiają błędy modów bez zmieniania samych modów. Po aktualizacji moda warto sprawdzić, czy dana poprawka jest jeszcze potrzebna.

- `kubejs/startup_scripts/new_world_tag_fix.js`: zapobiega awarii przy tworzeniu nowego świata. Valkyrien Sails 0.3.2 po starcie serwera wczytuje tagi przez `TagLoader`, a to czyści tagi używane przez KubeJS. Składniki receptur robią się wtedy puste i Immersive Engineering przerywa grę błędem `Empty array?`. Skrypt można usunąć, gdy fork Valkyrien Sails przestanie używać `TagLoader` w `WindDataReloadListener`.
- `kubejs/client_scripts/cut_post_models.js`: tekstury słupków z drewna Ad Astra, których Every Compat nie potrafi zrobić. Pozostałe słupki naprawia dodatek [`everycompfix`](../addons/every-compat-fix/README.md).
- `config/openloader/resources/Log Fixes`: brakujące lub błędne modele, tekstury i dźwięki.
  - Wzory flag i ikony efektów, których nie dostarcza żaden mod, mają proste zastępcze obrazki. Wzory flag są przezroczyste, więc na fladze nie widać danego wzoru.
- `config/openloader/data/Log Fixes`: ukrywa tabele łupów, osiągnięcia i receptury, które odwołują się do nieistniejących przedmiotów (sekcja `filter` w `pack.mcmeta`), i poprawia tagi, których gra przez takie odwołania nie wczytywała w ogóle, na przykład `minecraft:rails`.
  - Te tagi mają `replace: true`. Nowy mod, który dopisuje się do `minecraft:rails`, trzeba dopisać także tutaj.
