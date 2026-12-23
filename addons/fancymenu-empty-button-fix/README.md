# FancyMenu Empty Button Fix

Mały dodatek do oficjalnego FancyMenu dla Minecraft 1.19.2 i Forge. Zapobiega awarii gry (`/ by zero` w `GuiGraphics.slices`), gdy FancyMenu rysuje przycisk o szerokości 0 lub 1 piksela, na przykład w terminalach AE2 Wireless Terminals. Błąd jest zgłoszony autorowi: [Keksuccino/FancyMenu#1951](https://github.com/Keksuccino/FancyMenu/issues/1951). Po oficjalnej poprawce dodatek można usunąć.

Dodatek nie zawiera kodu ani plików FancyMenu. Dokłada tylko sprawdzenie rozmiaru na początku metody `blitRepeating`. Jest nieoficjalny, na licencji MIT.

Budowanie (JDK 17 lub nowszy): `./build.sh`. Gotowy plik pojawi się w `build/`. Po zmianie skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.

Sprawdzone w grze z FancyMenu 3.10.0 (Wireless Crafting Terminal otwiera się bez awarii) oraz poza grą na klasach z oficjalnych plików 3.10.0 i 3.11.2: bez dodatku metoda kończy się dzieleniem przez zero, z dodatkiem wraca bez błędu. FancyMenu 3.11.0–3.11.2 nie uruchamia się na 1.19.2 z innego powodu, którego ten dodatek nie naprawia.
