# Lista modów

Lista jest zapisana w formacie [packwiz](https://packwiz.infra.link/). Każdy mod ma jeden plik `mods/<nazwa>.pw.toml` z dokładną wersją, sumą kontrolną i numerem pliku na CurseForge albo Modrinth. W repozytorium jest tylko jeden plik jar: własny dodatek `fancymenufix`.

- `pack.toml`: nazwa robocza i wersja paczki, Minecraft 1.19.2, Forge 43.5.2.
- `mods/`: 335 modów, w tym trzynaście własnych buildów pobieranych z wydań na GitHubie. Reszta pochodzi z CurseForge i Modrinth.
- `resourcepacks/` i `shaderpacks/`: trzy paczki zasobów xali i dwa shadery Complementary, które były już w oryginalnej Valhelsii 5.
- `index.toml`: spis wszystkich plików paczki. Tworzy go packwiz, nie edytuj go ręcznie.

## Własne buildy

To mody przeniesione na Forge 1.19.2 lub poprawione, na licencjach GPL, LGPL i MIT. Wolno je udostępniać razem z licencją i informacją o autorach, a przy GPL i LGPL także z kodem źródłowym dokładnie tej wersji.

Na liście, pobierane z wydań na GitHubie:

| Mod | Licencja | Strona | Wydanie |
|---|---|---|---|
| Applied Energistics 2 12.10.0 | LGPL-3.0, tekstury i modele CC BY-NC-SA 3.0 | klient i serwer | [forge/v12.10.0](https://github.com/Retried/Applied-Energistics-2/releases/tag/forge/v12.10.0) |
| Carry On 2.1.6 | LGPL-3.0 | klient i serwer | [v2.1.6-1.19.2](https://github.com/Retried/CarryOn/releases/tag/v2.1.6-1.19.2) |
| Chunky 1.5.122 | GPL-3.0 | klient i serwer | [1.5.122-forge-1.19.2](https://github.com/Retried/Chunky/releases/tag/1.5.122-forge-1.19.2) |
| Embeddium 0.3.42 | LGPL-3.0 | klient | [0.3.42-mc1.19.2](https://github.com/Retried/embeddium/releases/tag/0.3.42-mc1.19.2) |
| FastSuite 7.0.0 | MIT | klient i serwer | [7.0.0-mc1.19.2](https://github.com/Retried/FastSuite/releases/tag/7.0.0-mc1.19.2) |
| FerriteCore 5.0.4 | MIT | klient i serwer | [build-5.0.4](https://github.com/Retried/FerriteCore/releases/tag/build-5.0.4) |
| ImmediatelyFast 1.4.1 | LGPL-3.0 | klient | [v1.4.1](https://github.com/Retried/ImmediatelyFast/releases/tag/v1.4.1) |
| ModernFix 5.28.3 | LGPL-3.0 | klient i serwer | [5.28.3+mc1.19.2](https://github.com/Retried/ModernFix/releases/tag/5.28.3%2Bmc1.19.2) |
| Nvidium 0.3.1-forge.3 | LGPL-3.0 | klient | [0.3.1-forge.3-mc1.19.2](https://github.com/Retried/nvidium/releases/tag/0.3.1-forge.3-mc1.19.2) |
| Sodium Dynamic Lights 2.0.2 | MIT | klient | [2.0.2-mc1.19.2](https://github.com/Retried/SodiumDynamicLights/releases/tag/2.0.2-mc1.19.2) |
| Sodium Extras 2.1.1 | LGPL-3.0 | klient | [2.1.1-mc1.19.2](https://github.com/Retried/SodiumExtras/releases/tag/2.1.1-mc1.19.2) |
| spark 1.10.208 | GPL-3.0 | klient i serwer | [forge-1.19.2-v1.10.208](https://github.com/Retried/spark/releases/tag/forge-1.19.2-v1.10.208) |
| Valkyrien Skies 2 2.4.12 | LGPL-3.0 | klient i serwer | [1.19.2-2.4.12+55fce2b753](https://github.com/Retried/Valkyrien-Skies-2/releases/tag/1.19.2-2.4.12%2B55fce2b753) |

Plik Sodium Dynamic Lights zawiera jeszcze jedną poprawkę spoza taga wydania ([754f951](https://github.com/Retried/SodiumDynamicLights/commit/754f951), jest w `main`).

AE2, Carry On, FastSuite, ModernFix i Valkyrien Skies 2 muszą być w tej samej wersji u graczy i na serwerze. AE2, FastSuite i Valkyrien Skies 2 wymagają też Forge 43.5.2 lub nowszego.

Nie podmieniaj pliku w istniejącym wydaniu. Lista zawiera jego sumę kontrolną, więc instalacja przestałaby działać. Nowy build to nowe wydanie i zmiana wpisu w `mods/`.

## Valkyrien Skies 2

To backport wersji 2.4 z 1.20.1. Dodatki do Valkyrien Skies wydane na 1.19.2 powstały dla starego 2.1.2 i w większości odwołują się do kodu, którego w 2.4 już nie ma. Dotyczy to między innymi Eureki, Clockwork, CC: VS, KubeVS i Create: Interactive. Nie dodawaj ich, choć launcher nie zgłosi braku zależności.

Wyjątkiem jest Jade VS 1.0.0 z Modrinth, sprawdzony z tym backportem na kliencie i serwerze. Bez niego Jade pokazuje przy blokach na statku zawartość poprzednio oglądanego bloku.

## EntityCulling

Na liście jest oficjalne wydanie 1.6.1 z CurseForge, najnowsze dla Forge 1.19.2. Własnego buildu 1.12.3 nie wolno rozdawać: autor pozwala używać moda w paczkach na CurseForge i Modrinth, ale zabrania umieszczania plików jar gdziekolwiek indziej. Wpis musi wskazywać CurseForge.

## FancyMenu

Na liście jest oficjalne FancyMenu 3.10.0 z CurseForge. Zmienionego pliku jar nie wolno przekazywać nikomu, dlatego poprawka awarii jest w osobnym dodatku: [`addons/fancymenu-empty-button-fix`](../addons/fancymenu-empty-button-fix/README.md). Gotowy plik to `mods/fancymenufix-1.0.0.jar`, instalowany razem z paczką. Bez niego gra może się wyłączyć, na przykład przy otwieraniu terminala AE2 Wireless Terminals.

Nie aktualizuj FancyMenu do 3.11.0–3.11.2, bo te wersje nie uruchamiają się na 1.19.2. Wpis musi wskazywać CurseForge, a nie Modrinth. Inaczej eksport do formatu CurseForge dołączy plik jar do paczki, czego licencja zabrania.

Poza listą są też Saturn (w instancji jest wyłączony) i Oculus (w instancji go nie ma, więc shadery na razie się nie włączą).

## EMI, JEI i Polymorph

Przepisy w grze pokazuje EMI, a JEI dostarcza mu dane z modów, które nie wspierają EMI bezpośrednio. Dlatego JEI jest celowo zatrzymane na 11.16.0.1048. To najnowsza sprawdzona wersja zgodna z EMI 1.1.24, ostatnim wydaniem dla 1.19.2. Nowsze JEI ma zmienione API i EMI gubi wtedy część przepisów.

Polymorph zostaje na 0.46.6, bo 0.46.7 wymaga JEI 11.63 lub nowszego.

Nie aktualizuj JEI ani Polymorph, dopóki nie wyjdzie EMI zgodne z nowszym JEI.

## Klient i serwer

Pole `side` mówi, gdzie mod jest potrzebny:

- `client`: tylko klient. Serwer go pominie.
- `both`: klient i serwer, także wtedy, gdy nie było pewności.

Wartości `server` nie używamy, choć niektóre strony tak oznaczają na przykład NetherPortalFix czy Let Me Despawn. Launcher pominąłby wtedy taki mod u gracza, a jest on potrzebny w grze jednoosobowej. Przed zbudowaniem serwera trzeba sprawdzić podział, uruchamiając serwer.

## Praca z listą

Polecenia uruchamiaj w głównym folderze repozytorium.

| Co chcesz zrobić | Polecenie |
|---|---|
| Dodać mod z CurseForge | `packwiz curseforge add <nazwa lub link>` |
| Dodać mod z Modrinth | `packwiz modrinth add <nazwa lub link>` |
| Zaktualizować jeden mod | `packwiz update <nazwa>` |
| Usunąć mod | `packwiz remove <nazwa>` |
| Wyświetlić listę | `packwiz list` |
| Odświeżyć spis plików | `packwiz refresh` |

Po każdej zmianie w `config`, `kubejs` lub innych plikach paczki uruchom `packwiz refresh` i dołącz `index.toml` oraz `pack.toml` do tego samego commita. Bez tego sumy kontrolne się nie zgodzą i instalacja się nie uda.

Zmiana modów w Prism nie zmienia tej listy. Aktualizację trzeba wpisać także tutaj.
