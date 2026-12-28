# Serwer paczki

[English](README.md) | **Polski**

Serwer instaluje się z tej samej listy co klient (`pack.toml` w tym repozytorium), więc ma te same wersje modów i tę samą konfigurację. Mody tylko dla gracza są pomijane, a kilka modów instaluje się wyłącznie na serwerze.

Paczka powstała na podstawie [Valhelsia 5](https://www.curseforge.com/minecraft/modpacks/valhelsia-5) autorstwa ValhelsiaTeam.

Potrzebujesz Javy 17 i około 8 GB wolnej pamięci RAM dla samego serwera.

## Pierwsza instalacja

1. Skopiuj zawartość tego folderu do nowego, pustego folderu. Nie instaluj na wierzch starego serwera Valhelsia 5.
2. Pobierz [Galosphere Delight 1.1.0](https://www.curseforge.com/minecraft/mc-mods/galosphere-delight-a-farmers-delight-add-on/files/4458374) i włóż plik `galosphere_delight_1.1.0_forge_1.19.2.jar` do folderu `mods` (utwórz go). Ten sam plik jest w folderze `mods` starego serwera.
   Do tego samego folderu włóż `design_decor-0.4-1.19.2.jar` z [Design n' Decor 0.4.0](https://www.curseforge.com/minecraft/mc-mods/create-design-n-decor/files/5291629) i `Create-DnDesire-1.19.2-1.2c.Beta Mid-Dev.jar` z [Dreams & Desires 1.2c](https://www.curseforge.com/minecraft/mc-mods/create-dreams-desires/files/5790716). Autorzy tych trzech modów nie pozwalają pobierać ich automatycznie.
3. Uruchom `update.bat` (Windows) albo `./update.sh` (Linux). Skrypt pobierze Forge, mody i konfigurację.
4. Uruchom `start.bat` albo `./start.sh`. Za pierwszym razem serwer się zatrzyma: przeczytaj [EULA Minecrafta](https://aka.ms/MinecraftEULA) i jeśli się zgadzasz, wpisz `eula=true` w pliku `eula.txt`.
5. Uruchom serwer ponownie.

Pamięć ustawisz w `user_jvm_args.txt`, a port, liczbę graczy i resztę w `server.properties`.

Jeśli Java 17 nie jest domyślna, ustaw zmienną `JAVA`, na przykład `JAVA=/usr/lib/jvm/java-17-openjdk-amd64/bin/java ./start.sh`. W Windows: `set JAVA=C:\ścieżka\bin\java.exe` w tym samym oknie wiersza poleceń, bez cudzysłowów.

## Przeniesienie starego serwera

Zawsze pracuj na kopii. Świata otwartego w tej paczce nie da się bezpiecznie otworzyć z powrotem w oryginalnej Valhelsii 5.

Przed pierwszym uruchomieniem sprawdź, czy w `mods` jest `dryguy_essentials`. Bez niego znikną dzikie pałki i wysokie suche krzaki, w wodzie zostaną dziury, nowy teren nie będzie pasował do starego, a część bloków, przedmiotów i zawartości bloków przepadnie. Mod nie naprawi tego później.

Skopiuj ze starego serwera:

- `world` (razem z `world/serverconfig`, czyli ustawieniami działek i modów dla tego świata),
- `server.properties`, `ops.json`, `whitelist.json`, `banned-players.json`, `banned-ips.json`,
- `config/bluemap` i `config/create-track-map.json`: porty i wygląd map,
- `config/proxy_protocol_support.json`: adresy serwera pośredniczącego (patrz niżej),
- `config/leaky.json`.

Reszty folderu `config` ani `kubejs` nie kopiuj. Nadpisałyby konfigurację wspólną z klientem.

## Aktualizacja

Serwer i gracze muszą mieć tę samą wersję paczki, dlatego serwer nie aktualizuje się sam.

1. Wyłącz serwer i zrób kopię folderu `world`.
2. Uruchom `update.bat` albo `./update.sh`. Skrypt usuwa mody skreślone z listy i podmienia tylko to, co się zmieniło. Jeśli poda nazwę moda, którego nie może pobrać, włóż wskazany plik do `mods` i uruchom go ponownie.
3. Uruchom serwer i daj graczom plik paczki z tej samej wersji.

Domyślnie skrypt bierze najnowszą wersję z gałęzi `main`. Konkretną wersję wybierzesz zmienną `PACK_REF`, podając tag albo commit: `PACK_REF=<commit> ./update.sh`.

Pliki `config`, które są częścią paczki, aktualizacja może nadpisać. Ustawienia tylko dla tego serwera trzymaj w `world/serverconfig` albo zapisz sobie, co zmieniasz.

## Mody tylko na serwerze

Mają na liście `side = "server"`, więc gracze ich nie dostają i nie potrzebują.

| Mod | Co robi |
|---|---|
| BlueMap, FramedBlocks BlueMap Compat | mapa 3D w przeglądarce |
| Create Track Map | mapa torów i pociągów w przeglądarce |
| QuickHomes, QuickTeleports, QuickSpawns | komendy `/home`, `/tpa`, `/spawn` |
| Too Fast | wyłącza limit „moved too quickly”, który cofa szybkich graczy |
| Leaky | ostrzega o dużych skupiskach leżących przedmiotów |
| Proxy Protocol Support | prawdziwe adresy IP graczy, gdy serwer stoi za pośrednikiem |

Proxy Protocol Support jest domyślnie wyłączony w `config/proxy_protocol_support.json`. Włącz go tylko wtedy, gdy ruch idzie przez pośrednika (np. HAProxy), i wpisz adres pośrednika do `proxy-protocol-whitelisted-ips`. Z pustą listą mod przyjmie adres podany przez każdego, więc gracz mógłby udawać cudze IP.

BlueMap nie rysuje mapy, dopóki w `config/bluemap/core.conf` nie ustawisz `accept-download: true` (zgoda na pobranie plików gry od Mojang).

## Bezpieczeństwo

Komenda `/vs perf-test` z Valkyrien Skies potrafi utworzyć naraz tysiące statków, dlatego domyślnie mogą jej używać tylko operatorzy (poziom 2 lub wyższy). Wymagany poziom ustawia `perfTestCommandPerms` w pliku `serverconfig/valkyrienskies/valkyrienskies-server.toml` w folderze świata; nie zmieniaj go na 0.
