# Lista modów

[English](mod-list.md) | **Polski**

Lista jest zapisana w formacie [packwiz](https://packwiz.infra.link/). Każdy mod ma jeden plik `mods/<nazwa>.pw.toml` z dokładną wersją, sumą kontrolną i numerem pliku na CurseForge albo Modrinth. W repozytorium jest jeden plik jar: nasz mod Dryguy Essentials.

- `pack.toml`: nazwa i wersja paczki, Minecraft 1.19.2, Forge 43.5.2.
- `mods/`: 373 mody z listy (w tym dziewięć tylko na serwer), z czego dwadzieścia cztery to własne buildy pobierane z wydań na GitHubie. Reszta pochodzi z CurseForge i Modrinth.
- `resourcepacks/`: trzy paczki zasobów xali, które były już w oryginalnej Valhelsii 5.
- `resourcepacks/Old Sounds.zip`: stare dźwięki obrażeń, wybuchów i drzwi z [Vanilla Tweaks](https://vanillatweaks.net/). Domyślnie wyłączony. Gracz włącza go w Opcje, Paczki zasobów.
- `config/openloader/resources/`: paczki zasobów włączone zawsze, także w instancjach, które mają już własny `options.txt`. Vanilla Details to wybór ośmiu tweaków z Vanilla Tweaks. Chibi Spirits pobiera się z [CurseForge](https://www.curseforge.com/minecraft/texture-packs/chibi-spirits), bo licencja nie pozwala kopiować go do tego repozytorium. Aplikacja CurseForge wkłada go do `resourcepacks/`, dlatego jest włączony także w `config/defaultoptions/options.txt`.
- `index.toml`: spis wszystkich plików paczki. Tworzy go packwiz, nie edytuj go ręcznie.

## Własne buildy

To mody przeniesione na Forge 1.19.2 lub poprawione, na licencjach GPL, LGPL, MIT i Apache. Wolno je udostępniać razem z licencją i informacją o autorach, a przy GPL i LGPL także z kodem źródłowym dokładnie tej wersji.

Na liście, pobierane z wydań na GitHubie:

| Mod | Licencja | Strona | Wydanie |
|---|---|---|---|
| Applied Energistics 2 12.10.0 | LGPL-3.0, tekstury i modele CC BY-NC-SA 3.0 | klient i serwer | [forge/v12.10.0](https://github.com/Retried/Applied-Energistics-2/releases/tag/forge/v12.10.0) |
| BlueMap 5.31-25 | MIT | serwer | [bluemap-5.31-25](https://github.com/Retried/BlueMap/releases/tag/bluemap-5.31-25) |
| Carry On 2.1.6 | LGPL-3.0 | klient i serwer | [v2.1.6-1.19.2](https://github.com/Retried/CarryOn/releases/tag/v2.1.6-1.19.2) |
| Chunky 1.5.122 | GPL-3.0 | klient i serwer | [1.5.122-forge-1.19.2](https://github.com/Retried/Chunky/releases/tag/1.5.122-forge-1.19.2) |
| Create Ore Excavation 1.5.3 | MIT | klient i serwer | [1.19.2-1.5.3](https://github.com/Retried/Create-Ore-Excavation/releases/tag/1.19.2-1.5.3) |
| Create Hypertube 0.6.0 | Apache-2.0 | klient i serwer | [1.19.2-0.6.0](https://github.com/Retried/CreateHypertubes/releases/tag/1.19.2-0.6.0) |
| Create: Sound of Steam 0.5.2 | MIT | klient i serwer | [1.19.2-0.5.2](https://github.com/Retried/SoundOfSteam/releases/tag/1.19.2-0.5.2) |
| Embeddium 0.3.44 | LGPL-3.0 | klient | [0.3.44-mc1.19.2](https://github.com/Retried/embeddium/releases/tag/0.3.44-mc1.19.2) |
| EMI 1.1.27 | MIT | klient i serwer | [1.1.27+1.19.2](https://github.com/Retried/emi/releases/tag/1.1.27%2B1.19.2) |
| Eureka 1.7.0 | Apache-2.0 | klient i serwer | [1.19.2-1.7.0+8709cf13a7](https://github.com/Retried/Eureka/releases/tag/1.19.2-1.7.0%2B8709cf13a7) |
| FastSuite 7.0.0 | MIT | klient i serwer | [7.0.0-mc1.19.2](https://github.com/Retried/FastSuite/releases/tag/7.0.0-mc1.19.2) |
| FramedBlocks BlueMap Compat 2.0.2 | MIT | serwer | [v2.0.2-build.8](https://github.com/Retried/fb-bluemap-compat/releases/tag/v2.0.2-build.8) |
| Galospheric Delight 6.42.2 | MIT | klient i serwer | [1.19.2-6.42.2](https://github.com/Retried/Galospheric-Delight/releases/tag/1.19.2-6.42.2) |
| ImmediatelyFast 1.4.1 | LGPL-3.0 | klient | [v1.4.1](https://github.com/Retried/ImmediatelyFast/releases/tag/v1.4.1) |
| ModernFix 5.28.3 | LGPL-3.0 | klient i serwer | [5.28.3+mc1.19.2](https://github.com/Retried/ModernFix/releases/tag/5.28.3%2Bmc1.19.2) |
| Nvidium 0.3.1-forge.4 | LGPL-3.0 | klient | [0.3.1-forge.4-mc1.19.2](https://github.com/Retried/nvidium/releases/tag/0.3.1-forge.4-mc1.19.2) |
| Sodium Dynamic Lights 2.0.3 | MIT | klient | [2.0.3-mc1.19.2](https://github.com/Retried/SodiumDynamicLights/releases/tag/2.0.3-mc1.19.2) |
| Sodium Extras 2.1.2 | LGPL-3.0 | klient | [2.1.2-mc1.19.2](https://github.com/Retried/SodiumExtras/releases/tag/2.1.2-mc1.19.2) |
| spark 1.10.208 | GPL-3.0 | klient i serwer | [forge-1.19.2-v1.10.208](https://github.com/Retried/spark/releases/tag/forge-1.19.2-v1.10.208) |
| Swiftboot 0.5.39 | LGPL-3.0 | klient | [0.5.39-forge.1.19.2](https://github.com/Retried/swiftboot/releases/tag/0.5.39-forge.1.19.2) |
| Trackwork 1.2.4.1 | MIT, część zasobów CC BY 4.0 | klient i serwer | [1.19.2-1.2.4.1](https://github.com/Retried/trackwork/releases/tag/1.19.2-1.2.4.1) |
| Valkyrien Sails 0.3.2 | LGPL-3.0 (plik `LICENSE`; metadane moda podają MIT) | klient i serwer | [1.19.2-0.3.2+f4670d9abb](https://github.com/Retried/valkyrien-sails/releases/tag/1.19.2-0.3.2%2Bf4670d9abb) |
| Valkyrien Skies 2 2.4.12 | LGPL-3.0 | klient i serwer | [1.19.2-2.4.12+fd9c4e70c0](https://github.com/Retried/Valkyrien-Skies-2/releases/tag/1.19.2-2.4.12%2Bfd9c4e70c0) |
| VMod 1.9.1 | MIT | klient i serwer | [1.19.2-1.9.1+a6c0f78439](https://github.com/Retried/VMod/releases/tag/1.19.2-1.9.1%2Ba6c0f78439) |
| VS Hose Connectors 0.2.4 | MIT | klient i serwer | [1.19.2-0.2.4](https://github.com/Retried/VS_Hose_Connectors/releases/tag/1.19.2-0.2.4) |

AE2, Carry On, Create Hypertube, Create Ore Excavation, Create: Sound of Steam, FastSuite, ModernFix, Valkyrien Skies 2 i dodatki do niego (Eureka, Valkyrien Sails, VMod, VS Hose Connectors) muszą być w tej samej wersji u graczy i na serwerze. AE2, FastSuite i Valkyrien Skies 2 wymagają też Forge 43.5.2 lub nowszego.

Nie podmieniaj pliku w istniejącym wydaniu. Lista zawiera jego sumę kontrolną, więc instalacja przestałaby działać. Nowy build to nowe wydanie i zmiana wpisu w `mods/`.

## Valkyrien Skies 2

To backport wersji 2.4 z 1.20.1. Dodatki do Valkyrien Skies wydane na 1.19.2 powstały dla starego 2.1.2 i w większości odwołują się do kodu, którego w 2.4 już nie ma. Dotyczy to między innymi oficjalnej Eureki na 1.19.2, Clockwork, CC: VS, KubeVS i Create: Interactive. Nie dodawaj ich, choć launcher nie zgłosi braku zależności.

Wydanie moda nie zawiera silnika fizyki (vs-core i Krunch), bo silnik jest zamknięty i nie ma licencji, która pozwala go rozdawać. Wpisy w `valkyrienskies-engine/` pobierają jego sześć plików z [serwera autorów](https://maven.valkyrienskies.org). Przy starcie mod łączy je ze swoim kodem i zapisuje wynik w `valkyrienskies-engine/cache`. Gdy pliku brakuje albo jest uszkodzony, gra lub serwer się nie uruchomi i poda jego nazwę.

- **Nie dawaj nikomu tych sześciu plików ani folderu `cache`.** Nie dodawaj ich do zipa ani do tego repozytorium. `.gitignore` je pomija.
- Instancje Prism z automatycznymi aktualizacjami i `server/update` pobierają silnik same.
- `tools/export-client.py` nie wkłada silnika do zipa. Kto instaluje paczkę z takiego zipa, musi pobrać pliki wymienione w `valkyrienskies-engine/POBIERZ-DOWNLOAD.txt`. Samo `packwiz curseforge export` włożyłoby silnik do zipa.
- Przy zmianie wersji moda porównaj sześć wpisów z plikiem `META-INF/valkyrienskies/engine.txt` w nowym jarze.

Eureka, Valkyrien Sails i VMod na liście to osobne backporty z 1.20.1, zbudowane dla Valkyrien Skies 2.4.12. Eureka i VMod nie przyjmą wersji 2.4.13 ani nowszej, więc przy takiej aktualizacji trzeba zbudować je od nowa. VMod sam nie ma receptur. Toolgun działa tylko w trybie kreatywnym ([Dryguy Essentials](../addons/dryguy-essentials/docs/vmodsurvival.md)). W survivalu statki łączy VS Hose Connectors.

Wyjątkiem jest Jade VS 1.0.0 z Modrinth, sprawdzony z tym backportem na kliencie i serwerze. Bez niego Jade pokazuje przy blokach na statku zawartość poprzednio oglądanego bloku.

## Create Ore Excavation

To backport wersji 1.5.3 z 1.20.1. Żyły zapisane już w świecie przez wersję 1.2.3 zostają. Chunki, których nikt jeszcze nie sprawdził, używają nowego generatora, a ten rozmieszcza żyły znacznie rzadziej.

W tej wersji żyły są oddzielone od receptur wiercenia, więc skrypty KubeJS i paczki danych napisane dla 1.2.x nie zadziałają. Nowy format opisuje [README moda](https://github.com/Retried/Create-Ore-Excavation/tree/1.19.2-1.5.3#kubejs).

## Mody pobierane z Modrinth

Design n' Decor, Dreams & Desires, EntityCulling i Not Enough Animations nie pobierają się automatycznie z CurseForge, bo wyłączyli to ich autorzy. Ci sami autorzy udostępniają identyczne pliki na Modrinth, więc wpisy w `mods/` mają dwa źródła:

- `[download]`: adres z Modrinth, z którego korzysta packwiz-installer (serwer i instancja z automatycznymi aktualizacjami),
- `[update.curseforge]`: numer pliku na CurseForge, którego używa eksport `tools/export-client.py`.

**Nie usuwaj `[update.curseforge]`.** Bez niego eksport włożyłby pliki jar do zipa, a na to licencje tych modów nie pozwalają. Po zmianie wersji przez packwiz adres trzeba wpisać na nowo i sprawdzić, że suma SHA-1 na obu stronach jest taka sama.

Przy imporcie zwykłego pliku zip Prism nadal poprosi o ręczne pobranie tych czterech modów z CurseForge.

## EntityCulling

Na liście jest oficjalne wydanie 1.6.1 z CurseForge, najnowsze dla Forge 1.19.2. Własnego buildu 1.12.3 nie wolno rozdawać: autor pozwala używać moda w paczkach na CurseForge i Modrinth, ale zabrania umieszczania plików jar gdziekolwiek indziej. Wpis musi zachować numer pliku z CurseForge, zobacz [Mody pobierane z Modrinth](#mody-pobierane-z-modrinth).

## FancyMenu

Na liście jest oficjalne FancyMenu 3.10.0 z CurseForge. Zmienionego pliku jar nie wolno przekazywać nikomu, dlatego poprawka awarii jest w naszym modzie [Dryguy Essentials](../addons/dryguy-essentials/docs/fancymenu.md). Bez niego gra może się wyłączyć, na przykład przy otwieraniu terminala AE2 Wireless Terminals.

Nie aktualizuj FancyMenu do 3.11.0–3.11.2, bo te wersje nie uruchamiają się na 1.19.2. Wpis musi wskazywać CurseForge, a nie Modrinth. Inaczej eksport do formatu CurseForge dołączy plik jar do paczki, czego licencja zabrania.

Poza listą są też Saturn (w instancji jest wyłączony) i Oculus. Paczka nie obsługuje shaderów, więc nie ma w niej żadnych paczek shaderów.

## Effortless Building

Na liście jest oficjalna wersja 3.5, ostatnia dla 1.19.2. Sama w trybie budowania wyłącza grę przy części bloków, na przykład Spiral Bricks z Twilight Forest. Naprawia to [Dryguy Essentials](../addons/dryguy-essentials/docs/effortlessbuilding.md), więc osobny build 3.5.1 nie jest już potrzebny.

## FerriteCore

Na liście jest oficjalna wersja 5.0.3, ostatnia dla 1.19.2. Zmiany z nowszych wersji, które wcześniej były w osobnym buildzie 5.0.4, dodaje [Dryguy Essentials](../addons/dryguy-essentials/docs/ferritecore.md).

## EMI, JEI i Polymorph

Przepisy w grze pokazuje EMI, a JEI dostarcza mu dane z modów, które nie wspierają EMI bezpośrednio. EMI 1.1.27 to własny build zgodny z nowym API JEI: gdy JEI jest zainstalowane, wymaga wersji 11.81.0 lub nowszej. Polymorph 0.46.7 wymaga JEI 11.63 lub nowszego.

Te trzy mody zmieniaj razem. Oficjalne EMI 1.1.24, ostatnie dla 1.19.2, działa tylko ze starszym JEI (sprawdzone z 11.16.0.1048 i Polymorph 0.46.6).

## Design n' Decor, Create Utilities i Smarter Contraption Storage

To najnowsze wersje dla 1.19.2. Żaden z tych modów nie dodaje niczego do generowania świata. Create Utilities i Smarter Contraption Storage potrzebują [łatek z Dryguy Essentials](../addons/dryguy-essentials/docs/contraptionstorage.md), bo bez nich można stracić albo powielić przedmioty.

W `config/Smarter_Contraption_Storage.toml` ustawienie `AutoDumping` ma zostać wyłączone. Włączone potrafi skasować płyn i puste wiadra.

Plik pobiera się sam, zobacz [Mody pobierane z Modrinth](#mody-pobierane-z-modrinth).

## Dreams & Desires

Beta 1.2c, ostatnia dla 1.19.2. Potrzebuje [łatek z Dryguy Essentials](../addons/dryguy-essentials/docs/dreamsdesires.md): bez nich na serwerze nikt nie rozbije żadnego bloku, a świat może się w ogóle nie wczytać.

Mod nie dodaje niczego do generowania świata. W `config/create_dd-common.toml` każde złoże ma `frequency = 0.0`, bo sama opcja `disableWorldGen` w tej wersji nie działa. Nie kasuj tego pliku.

Plik pobiera się sam, zobacz [Mody pobierane z Modrinth](#mody-pobierane-z-modrinth).

## Create Hypertube

Szklane rury, którymi gracze i moby szybko podróżują. To nasz port wersji 0.6.0 na 1.19.2. Mod nie dodaje niczego do generowania świata.

Rury działają też na statkach Valkyrien Skies 2, ale na obróconym statku potrzebują [łatki z Dryguy Essentials](../addons/dryguy-essentials/docs/hypertubeships.md).

## Trackwork

Koła i gąsienice do pojazdów Valkyrien Skies 2, napędzane przez Create. Autorem jest Endalion, a [port wersji 1.2.4.1 na 1.19.2](https://github.com/Retried/trackwork/tree/1.19.2-1.2.4.1) jest nasz. Mod nie dodaje niczego do generowania świata.

Kod jest na licencji MIT. Obecne tekstury, modele i dźwięki autora mają zastrzeżone wszystkie prawa, dlatego port używa tych sprzed 2025-12-05, które były wolne: MIT, a pliki Kipti CC BY 4.0. Klaksonu i amortyzatora kół podwozia (oleo) wtedy nie było, więc port ma własne. Autorzy i licencje są w pliku `assets/trackwork/LICENSE.txt` w jarze. **Nie kopiuj zasobów z nowszych wydań Trackwork.**

Trackwork i Dryguy Essentials muszą być w tej samej wersji u graczy i na serwerze.

## VS Hose Connectors

Złącza, które przesyłają płyny, przedmioty, energię (FE) i obroty Create między statkami Valkyrien Skies 2 albo między statkiem a lądem. Autorem jest M_K2525, a [port wersji 0.2.4 na 1.19.2](https://github.com/Retried/VS_Hose_Connectors/tree/1.19.2-0.2.4) jest nasz. Mod nie dodaje niczego do generowania świata.

- Zwykłe złącza łączy się ręcznie, klikając oba po kolei. Magnetyczne łączą się same, gdy stoją naprzeciw siebie w odległości do 5 bloków.
- Połączenie zrywa się powyżej 10 bloków. Zwykłe trzeba potem połączyć ponownie. Odległości zmienia się w `serverconfig/vsfluidlink-server.toml` w folderze świata.
- Złącza na jednej budowli rozłączają się, gdy zamienia się ona w statek. Łącz je dopiero po złożeniu statku.

## Create: Sound of Steam

Piszczałki organowe do Create: siedem głosów w pięciu rozmiarach, zasilanych parą z kotła albo powietrzem z wiatrownicy (Windchest) i wentylatora. Autorem jest FinchyMcFinch, a [port wersji 0.5.1 na 1.19.2 z poprawkami](https://github.com/Retried/SoundOfSteam/tree/1.19.2-0.5.2) jest nasz. Nagrania pochodzą od Piotra Grabowskiego, który zgodził się na ich użycie w modzie. Mod nie dodaje niczego do generowania świata.

- Każda piszczałka potrzebuje własnego sygnału redstone. Piszczałka na wiatrownicy gra tylko wtedy, gdy sygnał ma też główna wiatrownica (Windchest Controller), a wentylator dmucha w jej stronę.
- Organy działają na statkach Valkyrien Skies 2. Wiatrownice, które wersja 0.5.1 źle ustawiła po rozłożeniu obróconego statku, trzeba zburzyć i postawić ponownie.
- Piccolo robi się z kłody namorzynowej, bo w 1.19.2 nie ma wiśni.

## Galospheric Delight

Dodatek do Farmer's Delight z daniami i narzędziami z Galosphere. Autorami są Nub5s, Cucuber i Rofoo, a [port wersji 6.42 na 1.19.2](https://github.com/Retried/Galospheric-Delight/tree/1.19.2-6.42.2) jest nasz. Zastępuje Galosphere Delight, który trzeba było pobierać ręcznie. Mod nie dodaje niczego do generowania świata.

- Przedmioty i bloki z Galosphere Delight zamieniają się w starym świecie na odpowiedniki z tego moda. Nie instaluj obu naraz, bo wtedy zamiana się nie włączy.
- Srebrny, allurytowy i lumierowy nóż dodaliśmy sami, żeby stare noże miały odpowiedniki.
- Galosphere na 1.19.2 nie ma różowej soli, więc robi się ją z soli i różowego barwnika. Zamiast membrany używa się błony fantoma.

## Estrogen, Biomancy i Create: Broken Bad

Ostatnie wersje dla 1.19.2 (Estrogen 4.1.1, Biomancy 2.3.2.0, Broken Bad 2.4.1). Żaden z tych modów nie dodaje niczego do generowania świata, więc wszystko da się zdobyć także w starym świecie. Muszą być u graczy i na serwerze.

- **Estrogen** na 1.19.2 ma część dla Create w środku. Osobny mod Create: Estrogen zaczyna się od 1.20.1, nie dodawaj go. Efekt nałożony na moba powodowałby błąd bez [łatki z Dryguy Essentials](../addons/dryguy-essentials/docs/smallfixes.md).
- **Biomancy**: złośliwe mięso rośnie wokół kołyski (Primordial Cradle) dopiero po złożeniu ofiary i staje, gdy skończy się energia. W teście jedna ofiara dała zasięg ok. 14 bloków, a energia 25 ofiar ok. 55. Zamienia ziemię, piasek, żwir, liście i naturalne pnie; deski, kamień i skrzynie zostają. Mocniej ogranicza to `primalEnergySupplyOfCradle = "NONE"` w `serverconfig/biomancy-server.toml` w folderze świata (zmieniać przy wyłączonym serwerze).
- **Broken Bad**: przęśl (Ephedra) kupuje się od farmera. Farmer, który ma już ustalone oferty, jej nie doda, więc potrzebny jest nowy.

## Create Railways Navigator

Na liście jest beta 0.8.4, najnowsza dla 1.19.2. Wymagana biblioteka DragonLib 2.2.24 jest wbudowana w plik moda, więc nie trzeba jej dodawać osobno. To inna biblioteka niż Create: Dragon Lib (`create_dragon_lib`), którą dołącza Create Enchantment Industry.

## Exposure

Aparat na kliszę, na liście jest 1.6.0, najnowsze wydanie dla 1.19.2. Zdjęcia zapisują się w folderze świata (`data/exposures`), osobny plik na każdą klatkę, więc kopia zapasowa świata je obejmuje. Gdy gracz ogląda własne zdjęcie, gra zapisuje je też jako PNG w folderze `exposures` jego instancji; wyłącza to `SavePhotographs` w `config/exposure-client.toml`.

## Jedzenie i ME Requester

Create: Central Kitchen 1.3.11.c używa w recepturach przedmiotu `seasonals:roasted_pumpkin`, którego nowsze Seasonals nie ma. Sześć poprawionych receptur z `seasonals:pumpkin_puree` jest w `kubejs/data/create_central_kitchen` i `kubejs/data/seasonals`.

Twilight's Flavors & Delight powstało dla innej wersji Neapolitan, więc jego cztery kotły z koktajlami nie miały modeli. Poprawione pliki są w `config/openloader/resources/Log Fixes/assets/twilightdelight`.

ME Requester działa z własnym buildem AE2 12.10.0. `packwiz curseforge add` przy modach do AE2 potrafi podmienić ten build na oficjalne AE2 12.9.12, więc po dodaniu takiego moda przywróć `mods/applied-energistics-2.pw.toml`.

## Książka z questami

FTB Quests wymaga FTB Library, FTB Teams i Item Filters. FTB XMod Compat łączy książkę z JEI i EMI, żeby kliknięcie przedmiotu w zadaniu pokazywało recepturę. Wszystkie pięć musi być u graczy i na serwerze. Są na licencji All Rights Reserved, więc wpisy muszą wskazywać CurseForge.

FTB Teams działa obok drużyn z Open Parties and Claims. Nie wyłączaj ich (`enabled` w `[serverConfig.parties]`), bo członkowie starych drużyn straciliby dostęp do swoich działek. Kto jest w drużynie FTB z danym graczem, ma dostęp także do jego działek. Nie dodawaj FTB Chunks, bo to drugi system działek.

Treść książki: [questbook.pl.md](questbook.pl.md).

## Klient i serwer

Pole `side` mówi, gdzie mod jest potrzebny:

- `client`: tylko klient. Serwer go pominie.
- `both`: klient i serwer, także wtedy, gdy nie było pewności.
- `server`: tylko serwer. Gracze go nie dostaną, także w grze jednoosobowej.

Niektóre strony oznaczają jako serwerowe na przykład NetherPortalFix czy Let Me Despawn. Tutaj zostają jako `both`, bo są potrzebne w grze jednoosobowej. `server` mają tylko dodatki do serwera, takie jak BlueMap czy komendy `/home` i `/tpa`.

Po dodaniu moda sprawdź pole `side`. packwiz przepisuje je ze strony moda, a tam bywa błędne. Mod z blokami, przedmiotami, mobami lub recepturami musi mieć `both`, bo inaczej gracze nie wejdą na serwer.

Własny mod [Dryguy Essentials](../addons/dryguy-essentials/README.md) (`mods/dryguy_essentials-*.jar`) musi być po obu stronach, w tej samej wersji. Zbiera wszystkie łatki paczki: przywraca bloki Every Compat, pilnuje starych światów, usuwa wycieki pamięci i tak dalej. Bez niego gracz nie wejdzie na serwer, a stary świat otwarty choć raz bez niego straci część bloków i przedmiotów.

Łatki pasują do konkretnych wersji modów, między innymi Twilight Forest 4.2.1518, Blueprint 6.2.0, TerraBlender 2.0.1.166, Simple Backups 2.1.15, PneumaticCraft 4.3.15, Mekanism 10.3.9, Effortless Building 3.5, FerriteCore 5.0.3, AE2WTLib 12.9.7, ME Requester 1.1.4, Farmer's Delight 1.2.4, Immersive Aircraft 0.7.11, FramedBlocks 6.8.6, Ensorcellation 4.3.1 i Open Parties and Claims 0.34.x. Po zmianie takiej wersji gra może zatrzymać się przy starcie i podać, której oczekuje. Trzeba wtedy sprawdzić łatkę. Pełna tabela jest w opisie moda.

Instalacja i aktualizacja serwera: [server/README.pl.md](../server/README.pl.md).

## Mody wydajnościowe

DoesPotatoTick zatrzymuje stworzenia dalej niż 4 chunki od gracza (2 w pionie). `config/doespotatotick-common.toml` dodaje do wyjątków MineColonies, Little Logistics, More Minecarts, Steam 'n' Rails, Create Big Cannons, Immersive Aircraft, Man of Many Planes i zwykłe wagoniki, bo inaczej mieszkańcy kolonii i transport stają, gdy gracz odejdzie. Nowy mod z pojazdami lub pracującymi mobami trzeba tam dopisać. `config/defaultoptions/extra/config/doespotatotick-client.toml` wyłącza ukrywanie zatrzymanych stworzeń.

Alternate Current przelicza pył redstone po swojemu. Układy, które zależą od kolejności aktualizacji, mogą działać inaczej niż w zwykłym Minecrafcie.

Swiftboot przyspiesza uruchamianie gry, od drugiego startu. To port samej części ładującej oryginalnego moda. Po zmianie listy modów następny start jest wolniejszy, bo pamięć podręczna buduje się od nowa. Żeby uruchomić grę bez niego, dodaj `-Dswiftboot.disable=true` do argumentów Javy.

Nie dodawaj z powrotem LazyDFU (ModernFix robi to samo) ani FPS Reducer (Dynamic FPS już ogranicza FPS w tle). Noisium i Put a Plug in It nadpisują te same metody co ModernFix i FerriteCore.

## Domyślne ustawienia grafiki

Default Options kopiuje ustawienia startowe do nowej instancji. `config/defaultoptions/options.txt` staje się plikiem `options.txt`, a pliki z `config/defaultoptions/extra/` trafiają pod tę samą ścieżkę w folderze gry, na przykład `extra/config/embeddium-options.json` do `config/embeddium-options.json`. Plik, który gracz już ma, nie jest zmieniany.

[Dryguy Essentials](../addons/dryguy-essentials/docs/vividcolors.md) wzmacnia kolory świata w każdym trybie grafiki, domyślnie o 25%. Suwak jest w ustawieniach grafiki, na stronie Quality. Zastępuje pakiety w rodzaju Vibrant Vanilla, które wymagają trybu Fabulous. Działa tylko u gracza.

`extra/config/sodiumdynamiclights-client.toml` ustawia tryb `FAST` (światła odświeżane co 250 ms) i włącza światło stworzeń, przedmiotów, TNT i creeperów. Domyślny `REALTIME` (co 50 ms) przebudowuje teren około dwa razy częściej i powoduje zacięcia przy rzuconych pochodniach i odpalonym TNT.

`extra/config/sodiumextras-client.toml` wyłącza opcję Sodium Extras „Hide JEI and EMI Until Searching”. Domyślnie zostawia ona listę EMI po prawej pustą, dopóki nic nie wpisano w wyszukiwarkę. Pozostałe ustawienia Sodium Extras dopisuje samo.

Nie dodawaj `config/embeddium-options.json`, `config/sodiumdynamiclights-client.toml` ani `options.txt` bezpośrednio do paczki, bo aktualizacja nadpisałaby ustawienia graczy.

## Pamięć RAM

| | Wartość | Gdzie jest ustawiona |
|---|---|---|
| Minimum | 6 GB | `required_ram` w `config/valhelsia_tweaks-client.toml`. Poniżej tej wartości gra pokazuje przy starcie ostrzeżenie, które można pominąć. |
| Zalecane | 8 GB | `recommended_ram` w tym samym pliku (treść ostrzeżenia) oraz `RECOMMENDED_RAM_MB` w `tools/export-client.py`. |
| Maksimum | 10 GB | `MAX_MEMORY_GB` w `kubejs/client_scripts/memory_notice.js`. Powyżej tej wartości gracz dostaje wiadomość na czacie po wejściu do świata. Liczba jest też w tekstach w `kubejs/assets/valhelsia/lang` i `kubejs/assets/valhelsia_tweaks/lang`. |

Modele bloków i przedmiotów wczytują się dopiero, gdy trzeba je narysować (`mixin.perf.dynamic_resources=true` w `config/modernfix-mixins.properties`). To ok. 1,3 GB mniej pamięci. Opcja wymaga [łatki w Dryguy Essentials](../addons/dryguy-essentials/docs/dynamicmodels.md), bo bez niej znikają łączone tekstury i strzałki na windach. Po dodaniu moda, który zmienia modele, sprawdź jego bloki w grze.

Paczka tylko ostrzega. Pamięć przydziela launcher. Prism przy imporcie nowej instancji ustawia zalecaną wartość z pliku zip (najwyżej 90% pamięci komputera), a przy aktualizacji istniejącej instancji jej nie zmienia.

Plik dla graczy twórz poleceniem `python3 tools/export-client.py PLIK.zip`. Samo `packwiz curseforge export` nie zapisuje zalecanej pamięci.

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
