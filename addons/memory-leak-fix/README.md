# Leak Fix

Mały własny mod dla Minecraft 1.19.2 i Forge. Naprawia wycieki pamięci i zawieszanie się gry przy ponownym wejściu do świata. Potrzebny graczowi i na serwerze, ale brak po jednej stronie nie blokuje wejścia na serwer.

## Co naprawia

- **Zamknięte światy.** Citadel, Alex's Mobs, Domestication Innovation, Create Crafts & Additions, AE2, AE2 Wireless Terminals, Bad Packets i liczniki osiągnięć (przez maszyny udające graczy) zapamiętują światy na stałe. Każdy świat otwarty bez wyłączania gry zostawał więc w pamięci, a w dużej bazie to ok. 1 GB na jedno wejście. Mod usuwa te wpisy, gdy świat jest już zapisany i zamknięty.
- **Modele gry.** Po ponownym wczytaniu zasobów (zmiana paczki zasobów lub F3+T) Tetra i Eureka trzymały poprzednią kopię wszystkich modeli gry, ok. 1,3 GB. Mod zwalnia ją, gdy nowe modele są gotowe.
- **Pociągi Create 0.5.1.** Na każdej stacji pociąg z rozkładem jazdy dopisuje do listy `ConditionContext` nowy wpis dla każdego warunku postoju i nigdy ich nie usuwa. Lista zapisuje się razem ze światem. W świecie z serwera dwa pociągi miały ponad 600 tysięcy wpisów, ok. 0,25 GB. Mod czyści listę przy każdym postoju, a nadmiar usuwa przy wczytaniu świata. Pociągi, rozkłady i postęp trwającego postoju się nie zmieniają.
- **Zawieszenie z Applied Energistics 2 12.10.0.** Po zamknięciu świata AE2 zostawia w kolejce zadania dla jego bloków. Następny świat otwarty bez wyłączania gry próbował je wykonać, czekał na zatrzymany serwer i zostawał na ekranie wczytywania (100%). Mod czyści kolejkę po zatrzymaniu świata.

Bez któregoś z tych modów odpowiednia część po prostu nie działa. Jeśli po aktualizacji moda poprawka przestanie pasować, w logu pojawi się ostrzeżenie `LeakFix` albo błąd `leakfix.mixins.json`. Mod jest nieoficjalny, na licencji MIT i nie zawiera kodu poprawianych modów.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
