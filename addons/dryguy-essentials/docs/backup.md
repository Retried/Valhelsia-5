# Kopie zapasowe

Przed kopią Simple Backups zapisuje świat, ale nie prosi o pełny zapis chunków. Smooth Chunk Save taki zapis pomija. W kopii bloki i skrzynie mogły być więc o około 5 minut starsze niż ekwipunek graczy, a po jej przywróceniu przedmioty mogły zniknąć lub się zdublować.

Dodatek zmienia to jedno wywołanie na pełny zapis. Gra czeka wtedy, aż wszystkie zmienione chunki trafią na dysk, więc przy starcie kopii możliwe jest krótkie zacięcie.

## Kopia w toku a ponowne wejście do świata

Kopia dużego świata trwa kilka minut i nie przerywa się po wyjściu do menu. Jej wątek trzymał przez ten czas cały zamknięty świat. Ponowne wejście wymagało więc pamięci na dwa światy naraz i gra mogła się wyłączyć z błędem `OutOfMemoryError`.

Po zamknięciu świata dodatek odłącza go od wątku kopii. Kopia robi się dalej do końca, bo potrzebuje już tylko plików. Nie wyświetla się jedynie wiadomość o jej końcu, a wpis w logu zostaje.

Działa z Simple Backups 1.19.1-2.1.15. Po zmianie wersji tego moda trzeba go sprawdzić.
