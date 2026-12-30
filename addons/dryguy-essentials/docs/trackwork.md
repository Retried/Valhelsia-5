# Trackwork

Poprawka dla portu Trackwork 1.2.4.1 na 1.19.2 (`trackwork`). Działa tylko u gracza.

## Gąsienice po złożeniu pojazdu

Serwer tylko raz informuje gracza, że koło należy już do pojazdu. Tuż po złożeniu gra gracza mogła jeszcze nie mieć bloków pojazdu i wtedy część kół zostawała bez gąsienicy, aż do ponownego wczytania pojazdu. Teraz gra gracza sama to sprawdza.
