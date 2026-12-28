# Rury Create Hypertube na statkach

Poprawka do Create Hypertube 0.6.0 i Valkyrien Skies 2 (`hypertubeships`). Działa tylko wtedy, gdy oba mody są w grze.

Na statku rury przewoziły gracza we właściwe miejsca, ale nie znały kierunku, w którym statek jest obrócony. Na każdym obróconym statku gracz patrzył w złą stronę, kamera pokazywała go z boku, a wylot wyrzucał go w bok, często poza pokład.

Teraz kierunek jazdy, kamera, wejście i wylot obracają się razem ze statkiem, także gdy statek płynie i skręca. Przyspieszacze i detektory na rurach porównują położenie gracza z blokami statku, więc działają też na pokładzie.

## Jak to działa

Create Hypertube ma w kodzie miejsca przygotowane na inny mod ze statkami (Sable), którego nie ma na 1.19.2. Łatka włącza te miejsca i podstawia w nich obliczenia z Valkyrien Skies 2.

## Czego łatka nie zmienia

- Wejście domyślnie wymaga kucania. Odblokowane wejście wciąga każdego, kto stanie tuż przed nim, także gracza, który właśnie z niego wyleciał.
- Przy małych obrotach gracz ląduje tuż przy wylocie, więc warto mieć pod nim podłogę.
