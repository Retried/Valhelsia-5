# Toolgun z VMod tylko w trybie kreatywnym

Dodatkowe zasady dla VMod 1.9.1 (`vmodsurvival`). Toolgun działa tylko w trybie kreatywnym. W survivalu odmawia każdemu, także operatorom, i pokazuje komunikat. Paczka nie ma na niego receptury, a statki w survivalu łączy się przez VS Hose Connectors.

Połączenia zrobione wcześniej zostają w świecie. Usunąć je Toolgunem może tylko gracz w trybie kreatywnym.

Reszta tego opisu dotyczy graczy w trybie kreatywnym.

## Co wolno

Listę trybów trzyma rola `default` w `config/VModData/role_data.json`, a limity są w `config/VModData/ServerLimits.json`. Oba pliki należą do paczki, a nie do tego moda.

| Tryb | Limit |
|---|---|
| Connection, Rope, Sync Rotation, Slider | długość ustawiona ręcznie najwyżej 32 bloki |
| Hydraulics | wysuw najwyżej 16 bloków, prędkość najwyżej 4 bloki na sekundę |
| Physics Rope | najwyżej 32 odcinki, promień 1 blok, masa 5000 |
| Strip i cofnięcie ostatniego połączenia | bez zmian |

Pozostałe tryby są zablokowane: silniki, czujniki, grawitacja, zderzenia, schematy, skalowanie, usuwanie statków, masa i edycja gotowych połączeń. Physgun i Simple Messager też nie mają receptur.

## Co dodaje ta część

VMod sprawdza tylko uprawnienie do trybu. Łatka sprawdza przy każdym kliknięciu na serwerze jeszcze:

- **zajęty teren:** Toolgun nie działa na blokach i statkach na cudzym terenie z Open Parties and Claims. Dla statku liczy się teren pod jego środkiem, tak jak w części `shipclaims`. Z tego samego powodu własny statek nad cudzym terenem też jest zablokowany.
- **odległość:** łączone punkty mogą być najwyżej 64 bloki od siebie, a tryb przyciągania (prawy przycisk) przenosi statek najwyżej o 32 bloki. Bez tego można było kliknąć statek, odejść i ściągnąć go przez cały świat.
- **Toolgun w ręce:** VMod sprawdza to tylko u gracza, więc zmodyfikowany klient mógł obejść się bez narzędzia.
- **wartość NaN:** menu Toolguna przyjmuje ją jako liczbę, a żaden limit jej nie zatrzymywał. Teraz zmienia się w -1, czyli wartość domyślną.

Operatorzy (poziom 4) w trybie kreatywnym omijają te cztery zasady i listę trybów, tak jak w samym VMod.

## O czym pamiętać

- Kanały hydrauliki są wspólne dla całego serwera. Dwie osoby z tą samą nazwą kanału sterują nawzajem swoją hydrauliką, a domyślna nazwa u wszystkich to `hydraulics`.
- Serwer dopisuje role graczy do `role_data.json`. Gdy paczka zmieni ten plik, aktualizacja go nadpisze.

## Przy aktualizacji VMod

`ServerRaycastAndActivateMixin` celuje w metodę wygenerowaną przez Kotlina (`serverRaycastAndActivate$lambda$3`), której nazwa może się zmienić. Dlatego łatka przyjmuje tylko VMod 1.9.1. Po aktualizacji sprawdź też, czy nowe tryby mają zostać zablokowane.
