# Environmental Fix

Mały własny mod dla Minecraft 1.19.2 i Forge. Potrzebny tam, gdzie jest świat: na serwerze albo u gracza w grze jednoosobowej. Gracz bez niego wejdzie na serwer.

## Co naprawia

Nowsze Environmental nie ma już kilku roślin, które stoją w starych światach. Gra zamienia je na powietrze, a po pałkach rosnących w wodzie zostają dziury w wodzie. Dodatek przy wczytywaniu starego terenu zamienia je na obecne odpowiedniki:

| Było | Jest |
|---|---|
| wysoka pałka, dół | łodyga pałki, z wodą, jeśli stała w wodzie |
| wysoka pałka, góra | pałka, w pełni wyrośnięta |
| młoda pałka (`cattail_sprouts`) | młoda pałka (`cattail_sprout`) |
| wysoki suchy krzak | zwykły suchy krzak, o blok niższy |

Zamienia też przedmioty: pałkę, nasiona pałki, wysoki suchy krzak i szarlotkę (na tę z Farmer's Delight).

Skrzynkę trufli, worek nasion pałki, purée i ciasto z trufli, mikstury witalności oraz byty `fennec_fox` i `zombie_deer` zamienia dodatek `oldworldfix`.

## Kiedy musi być w paczce

**Przed pierwszym otwarciem starego świata.** Bez dodatku gra przy zapisie gubi informację, która część rośliny była dołem i czy stała w wodzie. Późniejsza instalacja nie przywróci więc wody.

Teren jest zamieniany dopiero wtedy, gdy gra go wczyta, dlatego dodatek musi zostać w paczce na stałe. Terenu bez tych roślin nie zmienia.

## Budowanie

JDK 17: `./gradlew build`. Gotowy plik pojawi się w `build/libs/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
