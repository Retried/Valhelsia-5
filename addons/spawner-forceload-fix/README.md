# Spawner Forceload Fix

Mały dodatek do Open Parties and Claims dla Minecraft 1.19.2 i Forge. Działa na serwerze i w grze jednoosobowej. Gracz nie musi go mieć, żeby wejść na serwer.

## Co naprawia

**Znikające moby.** Gdy najbliższy gracz w wymiarze jest dalej niż 128 bloków, gra usuwa potwora zaraz po pojawieniu się. Soul Cage poziomu 4, Loonium i spawner z Life Imbuerem działają wtedy na forceloadowanym chunku, ale farma nic nie zbiera. Z dodatkiem mob ze spawnera na takim chunku zostaje przez 2 minuty swojego działania. Później obowiązują zwykłe zasady, żeby niezabijane moby się nie gromadziły.

Dotyczy chunków oznaczonych do forceloadu w Open Parties and Claims i komendą `/forceload`.

**Forceload po restarcie serwera.** Open Parties and Claims 0.34.1 wczytuje działki, zanim powstaną wymiary, więc nie może załadować chunków. Robi to dopiero, gdy właściciel się zaloguje. Dodatek odświeża je zaraz po starcie. Nadal decydują ustawienia działek: chunki gracza offline ładują się tylko z włączonym `offlineForceload`.

## Czego nie zmienia

- Zwykły spawner potrzebuje gracza w odległości 16 bloków, a Soul Cage poziomów 1, 2 i 3 w odległości 16, 24 i 32 bloków.
- Sygnał redstone wyłącza Soul Cage poziomu 4.
- Soul Cage poziomu 4 tworzy moby do 11 bloków od siebie. Moby w sąsiednim, nieforceloadowanym chunku stoją w miejscu i blokują klatkę, dlatego forceload powinien obejmować 3×3 chunki.

Działa z Open Parties and Claims 0.34.x od 0.34.1. Używa jego wewnętrznego kodu, więc po zmianie wersji trzeba go sprawdzić.

Dodatek jest nieoficjalny, na licencji MIT i nie zawiera kodu Open Parties and Claims.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
