# FerriteCore

FerriteCore zmniejsza zużycie pamięci. Oficjalne wydanie 5.0.3 jest ostatnie dla 1.19.2, a ta część dodaje do niego zmiany z nowszych wersji:

- gdy jakiś mod ustawi właściwość bloku na wartość złego typu, gra zgłasza zwykły błąd, zamiast po cichu wziąć zły blok;
- modele bloków wczytują się sprawniej, gdy wiele z nich ma prawie takie same dane;
- modele dwóch bloków nie dzielą już warunków tylko dlatego, że ich właściwości wyglądają tak samo;
- bloki z jednym stanem nie mają zbędnych tabel, a stany bloków i proste modele współdzielą dane.

Zmiany opracował malte0811, autor FerriteCore, a pomysł na współdzielenie pełnych ścian bloków dał KJP12. Licencja MIT (`LICENSE-FERRITECORE`).

Zastępuje osobny build 5.0.4. Nie ma w nim jednej rzeczy z tamtego buildu: inne mody nie mogą wyłączać opcji FerriteCore. Żaden mod w paczce z tego nie korzystał.
