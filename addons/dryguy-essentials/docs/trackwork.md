# Trackwork

Dwie rzeczy dla portu Trackwork 1.2.4 na 1.19.2 (`trackwork`). Obie działają tylko u gracza.

## Tekstury, modele i dźwięki

Kod Trackwork jest na licencji MIT, ale jego folder `assets/trackwork` ma zastrzeżone wszystkie prawa. Dlatego plik `mods/trackwork-*-code.jar` zawiera tylko kod, a tekstury, modele i dźwięki pochodzą z oryginalnego Trackwork 1.2.3 na 1.20.1. Instalator pobiera go ze strony autora na Modrinth do `trackwork/trackwork-assets.jar`, a ta część dołącza go do gry jako paczkę zasobów. Gra nie uruchamia kodu z tego pliku.

Jeśli pliku brakuje, w logu jest `Missing ... trackwork-assets.jar`, a bloki Trackwork są czarno-fioletowe.

Oryginał nie ma opisu wyglądu dwóch większych kół napędowych, więc używają one opisu małego koła.

## Gąsienice po złożeniu pojazdu

Serwer tylko raz informuje gracza, że koło należy już do pojazdu. Tuż po złożeniu gra gracza mogła jeszcze nie mieć bloków pojazdu i wtedy część kół zostawała bez gąsienicy, aż do ponownego wczytania pojazdu. Teraz gra gracza sama to sprawdza.
