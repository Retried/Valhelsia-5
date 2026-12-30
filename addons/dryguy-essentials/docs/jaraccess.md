# Pliki modów po wyjściu ze świata

Łatka na awarię przy przeładowaniu zasobów (F3+T, zmiana paczki zasobów) po ponownym wejściu do świata (`jaraccess`).

**Co się działo.** Java zamyka plik, który czyta przerwany wątek (`Thread.interrupt()`). Jeśli wątek czyta akurat model, teksturę albo klasę z jara moda, cały ten jar jest nieczytelny aż do wyłączenia gry. Potem kończy się to awarią w przypadkowym miejscu, na przykład `Failed to load description for particle ae2:crafting_fx`, `Failed to load texture data` albo brakiem klasy.

- **Xaero's World Map 1.47.0** przerywa wątek mapy przy każdym wyjściu ze świata, żeby skończył szybciej. Ten wątek wczytuje modele bloków, więc jeśli mapa jeszcze się rysowała, ginął jar przypadkowego moda albo pliki samej gry. Teraz gra czeka, aż wątek mapy skończy sam (zwykle poniżej sekundy, najwyżej kilka). Przerywa go dopiero, gdy nie skończy w 15 sekund.
- **Open Parties and Claims 0.34.x** przerywał swój wątek zapisu przy każdym nowym zadaniu, także w trakcie czytania pliku. Teraz budzi go bez przerywania. Awarii z tego powodu nie widzieliśmy, ale błąd jest ten sam i dotyczy też serwera.

**Jak szukać kolejnych.** W logu widać wtedy `java.nio.channels.ClosedChannelException`, zwykle przy `Couldn't get pack info`. Winny jest mod, który chwilę wcześniej wywołał `Thread.interrupt()` albo `shutdownNow()` na wątku czytającym zasoby.
