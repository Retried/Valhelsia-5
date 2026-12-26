# Kopie zapasowe

Przed kopią Simple Backups zapisuje świat, ale nie prosi o pełny zapis chunków. Smooth Chunk Save taki zapis pomija. W kopii bloki i skrzynie mogły być więc o około 5 minut starsze niż ekwipunek graczy, a po jej przywróceniu przedmioty mogły zniknąć lub się zdublować.

Dodatek zmienia to jedno wywołanie na pełny zapis. Gra czeka wtedy, aż wszystkie zmienione chunki trafią na dysk, więc przy starcie kopii możliwe jest krótkie zacięcie.

Działa z Simple Backups 1.19.1-2.1.15. Po zmianie wersji tego moda trzeba go sprawdzić.
