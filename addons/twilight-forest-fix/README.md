# Twilight Forest Fix

Mały własny mod dla Minecraft 1.19.2 i Forge. Przenosi do Twilight Forest 4.2.1518, ostatniej wersji dla 1.19.2, wybrane poprawki z wersji dla 1.20.1. Plik samego Twilight Forest się nie zmienia.

Musi być zainstalowany po obu stronach: u gracza i na serwerze. Nie dodaje bloków, przedmiotów ani niczego do generatora świata, więc nie wymaga nowych chunków.

## Co naprawia

- **Stół rozbierania, duplikowanie.** Przerobienie przedmiotu zużywa teraz materiały. Wcześniej stos w siatce się podwajał: z 10 sztuk robiło się 18.
- **Stół rozbierania, znikające składniki.** Przy przerabianiu, na przykład diamentowego kilofa na żelazny, składniki starego przedmiotu wracają do ekwipunku. Te, które stół oznacza jako stracone przez zużycie, nadal przepadają. Jeśli rozbieranie jest wyłączone w konfiguracji, nic nie wraca.
- **Stół rozbierania, zaklęcia.** Na przerobionym przedmiocie nie spotkają się już zaklęcia, które się wykluczają, na przykład Jedwabny dotyk i Szczęście.
- **Trofea i czaszki ze świecami.** Gra budowała ich modele od nowa dla każdego przedmiotu w każdej klatce. Teraz robi to raz.
- **Block and Chain.** Rzucony łańcuch pamięta swój przedmiot po zapisaniu świata. Wcześniej po wczytaniu gra wyłączała się przy pierwszym trafieniu.
- **Sorting Tree.** Rdzeń nie wkłada już przedmiotów do miejsc, które ich nie przyjmują, na przykład blaze powder do miejsca na butelki w stojaku alchemicznym.

## Co zmienia w walkach

**Naga**

- Czasem przygotowuje szarżę, której tarcza nie zatrzyma. Głowa robi się wtedy czerwona i widać nad nią gniewne cząsteczki. Szansa rośnie z poziomem trudności i utratą zdrowia.
- Taka szarża zadaje 4 obrażenia, zużywa tarczę o 10 i blokuje ją na 10 sekund.
- Zwykła szarża w tarczę nadal ją ogłusza, ale odbiera jej 2 zdrowia zamiast 4.
- Ogłuszenie kończy się po otrzymaniu ponad 15 obrażeń.
- Szarżuje raz, a nie dwa razy z rzędu.

**Knight Phantoms**

- Cała grupa ma jeden wspólny pasek zdrowia. Pamięta, ilu rycerzy było na początku, także po ponownym wczytaniu świata.

## Różnice względem wersji 1.20.1

To nie jest dokładna kopia tamtego kodu, bo oba wydania zbyt się różnią. Naga zachowuje prędkości z 1.19.2 i dotychczasowe tekstury. Składniki ze stołu wracają do ekwipunku, a nie do siatki, w której leżą materiały.

Źródła: commity [744ecc32e](https://github.com/TeamTwilight/twilightforest/commit/744ecc32e), [b07402395](https://github.com/TeamTwilight/twilightforest/commit/b07402395), [6b3e5fce8](https://github.com/TeamTwilight/twilightforest/commit/6b3e5fce8), [4a4b586e2](https://github.com/TeamTwilight/twilightforest/commit/4a4b586e2), [be0d81119](https://github.com/TeamTwilight/twilightforest/commit/be0d81119), [6a285b997](https://github.com/TeamTwilight/twilightforest/commit/6a285b997), [87dfada32](https://github.com/TeamTwilight/twilightforest/commit/87dfada32), [2fd41acab](https://github.com/TeamTwilight/twilightforest/commit/2fd41acab) i [84ae5d740](https://github.com/TeamTwilight/twilightforest/commit/84ae5d740). Licencja LGPL-2.1, taka sama jak Twilight Forest.

## Aktualizacja Twilight Forest

Dodatek działa tylko z wersją 4.2.1518. Z inną gra się nie uruchomi i pokaże komunikat o wymaganej wersji.

## Budowanie

JDK 17: `./gradlew build`. Gotowy plik pojawi się w `build/libs/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
