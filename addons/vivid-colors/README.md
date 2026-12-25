# Vivid Colors

Mały dodatek dla Minecraft 1.19.2 i Forge, który wzmacnia kolory świata. Potrzebny tylko graczowi, serwer go nie używa.

## Jak działa

Po narysowaniu świata, a przed narysowaniem interfejsu, dodatek przelicza kolory gotowego obrazu. Blade kolory wzmacnia najmocniej, a już nasycone tylko trochę. Nie zmienia tekstur ani modeli, więc obejmuje też bloki i istoty z modów.

Pakiety zasobów w rodzaju Vibrant Vanilla mogą dodać taki efekt tylko w trybie grafiki Fabulous. Ten dodatek działa w każdym trybie i nie wymaga shaderów.

## Ustawienia

Suwak "Vivid Colors" (po polsku "Żywe kolory") jest w ustawieniach grafiki Embeddium, na stronie Quality. Domyślnie jest 25%. 0% wyłącza efekt. Ta sama wartość jest w pliku `config/vividcolors-client.toml`.

Dodatek jest na licencji MIT i nie zawiera kodu Vibrant Vanilla.

## Budowanie

JDK 17: `./gradlew build`. Gotowy plik pojawi się w `build/libs/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
