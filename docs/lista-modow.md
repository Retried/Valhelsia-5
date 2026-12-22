# Lista modów

Lista jest zapisana w formacie [packwiz](https://packwiz.infra.link/). Każdy mod ma jeden plik `mods/<nazwa>.pw.toml` z dokładną wersją, sumą kontrolną i numerem pliku na CurseForge albo Modrinth. Samych plików jar w repozytorium nie ma.

- `pack.toml`: nazwa robocza i wersja paczki, Minecraft 1.19.2, Forge 43.5.2.
- `mods/`: 320 modów z CurseForge i Modrinth.
- `resourcepacks/` i `shaderpacks/`: trzy paczki zasobów xali i dwa shadery Complementary, które były już w oryginalnej Valhelsii 5.
- `index.toml`: spis wszystkich plików paczki. Tworzy go packwiz, nie edytuj go ręcznie.

## Mody, których nie ma na liście

Osiem plików to własne buildy, przeniesione na Forge 1.19.2 lub poprawione. Nie da się ich pobrać z CurseForge ani Modrinth, więc packwiz ich nie zainstaluje. **Do czasu ich udostępnienia trzeba dodać je do folderu `mods` ręcznie.**

| Mod | Plik | Licencja | Strona | Kod źródłowy | SHA-256 |
|---|---|---|---|---|---|
| Chunky | `Chunky-Forge-1.5.122.jar` | GPL-3.0 | klient i serwer | [Retried/Chunky@d2f341b](https://github.com/Retried/Chunky/tree/d2f341b) | `1ffd8e03f0c23c46b985f2a2276ee221f894abcad277bd9b1fdb9039442b29d8` |
| Embeddium | `embeddium-0.3.42+mc1.19.2.jar` | LGPL-3.0 | klient | [Retried/embeddium@360196a](https://github.com/Retried/embeddium/tree/360196a1) | `ec84386806d8dfbea03aa9885f5939149f9f62814240e5cde5af4eee4bdfb0b5` |
| EntityCulling | `entityculling-forge-1.12.3-mc1.19.2.jar` | tr7zw Protective License | klient | [Retried/EntityCulling@3e1d099](https://github.com/Retried/EntityCulling/tree/3e1d099) | `1c6fa5abfe689d86505e9af0656542370e690b949b4d163ed651c4f424b4c935` |
| FerriteCore | `ferritecore-5.0.4-forge.jar` | MIT | klient i serwer | [Retried/FerriteCore@0d30277](https://github.com/Retried/FerriteCore/tree/0d30277) | `19693a693ede84ca808a4e3f6ec31f0678aba843580f405521a20a7015475a29` |
| ImmediatelyFast | `ImmediatelyFast-Forge-1.4.1+1.19.2.jar` | LGPL-3.0 | klient | [Retried/ImmediatelyFast@4c842f5](https://github.com/Retried/ImmediatelyFast/tree/4c842f58) | `5e180ff27f47c08cc284e9969d3e5ba7c4965f36e7e15d94dcc3b18a1e277007` |
| Nvidium | `nvidium-0.3.1-forge.2+mc1.19.2.jar` | LGPL-3.0 | klient | [Retried/nvidium@28a394a](https://github.com/Retried/nvidium/tree/28a394a) | `7a28ba8471c479228377e182acda592758b8a7541ea8017afec70673c3f09213` |
| Sodium Dynamic Lights | `sodium_dynamic_lights-2.0.2+1.19.2-forge.jar` | MIT | klient | [Retried/SodiumDynamicLights@754f951](https://github.com/Retried/SodiumDynamicLights/tree/754f951) | `7ed4fbce07b9e75b71a0eb49863f0df1cc8a8f4f81f878545aef8fbe072b50de` |
| Sodium Extras | `sodium_extras-2.1.1+1.19.2-forge.jar` | LGPL-3.0 | klient | [Retried/SodiumExtras@5fe55cc](https://github.com/Retried/SodiumExtras/tree/5fe55cc) | `b780c604bd2dd68e3800012b1f0d864a11c099b5369ee2633895224cb7bccc75` |

Commity dobrano na podstawie dat, listy klas i plików zasobów w jarach. Nie potwierdzono ich ponowną kompilacją.

- **Siedem modów na GPL, LGPL i MIT** wolno udostępniać razem z licencją i informacją o autorach, a przy GPL i LGPL także z kodem źródłowym dokładnie tej wersji.
- **EntityCulling**: pliku nie wolno rozdawać. Autor pozwala używać moda w paczkach na CurseForge i Modrinth, ale zabrania umieszczania plików jar gdziekolwiek indziej. Najnowsze oficjalne wydanie dla Forge 1.19.2 to 1.6.1.
- **Nvidium**: ten plik nie zawiera poprawki suwaka „Max gpu memory” (`3cf82a8`), która jest już w gałęzi `19.2/forge`.

## FancyMenu

Na liście jest oficjalne FancyMenu 3.10.0 z CurseForge. Zmienionego pliku jar nie wolno przekazywać nikomu, dlatego poprawka awarii jest w osobnym dodatku: [`addons/fancymenu-empty-button-fix`](../addons/fancymenu-empty-button-fix/README.md). Gotowego pliku dodatku nie ma jeszcze na liście. Bez niego gra może się wyłączyć, na przykład przy otwieraniu terminala AE2 Wireless Terminals.

Nie aktualizuj FancyMenu do 3.11.0–3.11.2, bo te wersje nie uruchamiają się na 1.19.2. Wpis musi wskazywać CurseForge, a nie Modrinth. Inaczej eksport do formatu CurseForge dołączy plik jar do paczki, czego licencja zabrania.

Poza listą są też Saturn (w instancji jest wyłączony) i Oculus (w instancji go nie ma, więc shadery na razie się nie włączą).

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
