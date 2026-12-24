# Poprawki błędów z logów

Pliki, które naprawiają błędy modów bez zmieniania samych modów. Po aktualizacji moda warto sprawdzić, czy dana poprawka jest jeszcze potrzebna.

- `kubejs/client_scripts/cut_post_models.js`: tekstury słupków z drewna Ad Astra, których Every Compat nie potrafi zrobić. Pozostałe słupki naprawia dodatek [`everycompfix`](../addons/every-compat-fix/README.md).
- `config/openloader/resources/Log Fixes`: brakujące lub błędne modele, tekstury i dźwięki.
  - Wzory flag i ikony efektów, których nie dostarcza żaden mod, mają proste zastępcze obrazki. Wzory flag są przezroczyste, więc na fladze nie widać danego wzoru.
- `config/openloader/data/Log Fixes`: ukrywa tabele łupów, osiągnięcia i receptury, które odwołują się do nieistniejących przedmiotów (sekcja `filter` w `pack.mcmeta`), i poprawia tagi, których gra przez takie odwołania nie wczytywała w ogóle, na przykład `minecraft:rails`.
  - Te tagi mają `replace: true`. Nowy mod, który dopisuje się do `minecraft:rails`, trzeba dopisać także tutaj.
- `config/reforgium-renderer.properties`: `ambient-occlusion-mode=vanilla` omija awarię gry przy rysowaniu spadającego żwiru i piasku (`NoSuchMethodError: LightDataAccess.get`). Reforgium 1.0.12a nie zna zmienionej funkcji światła z Embeddium 0.3.42. Usunąć, gdy Reforgium zostanie dostosowane.
