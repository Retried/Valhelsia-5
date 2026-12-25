# Backup Chunk Fix

Mały dodatek do Simple Backups dla Minecraft 1.19.2 i Forge. Działa tam, gdzie powstają kopie: w grze jednoosobowej i na serwerze.

## Co naprawia

Przed kopią Simple Backups zapisuje świat, ale nie prosi o pełny zapis chunków. Smooth Chunk Save taki zapis pomija. W kopii bloki i skrzynie mogły być więc o około 5 minut starsze niż ekwipunek graczy, a po jej przywróceniu przedmioty mogły zniknąć lub się zdublować.

Dodatek zmienia to jedno wywołanie na pełny zapis. Gra czeka wtedy, aż wszystkie zmienione chunki trafią na dysk, więc przy starcie kopii możliwe jest krótkie zacięcie.

Działa z Simple Backups 1.19.1-2.1.15. Po zmianie wersji tego moda trzeba go sprawdzić.

Dodatek jest nieoficjalny, na licencji MIT i nie zawiera kodu Simple Backups.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
