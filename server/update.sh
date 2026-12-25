#!/bin/sh
# Instaluje albo aktualizuje serwer paczki: Forge, mody i konfigurację.
# Uruchamiaj przy wyłączonym serwerze. Świat, server.properties i user_jvm_args.txt zostają bez zmian.
set -eu
cd "$(dirname "$0")"

# Java 17. Możesz podać pełną ścieżkę, np. /usr/lib/jvm/java-17-openjdk-amd64/bin/java
JAVA="${JAVA:-java}"
# Wersja paczki: gałąź, tag albo commit. Musi odpowiadać wersji, którą mają gracze.
PACK_REF="${PACK_REF:-main}"
PACK_URL="${PACK_URL:-https://raw.githubusercontent.com/Retried/Valhelsia-5/$PACK_REF/pack.toml}"

BOOTSTRAP_URL="https://github.com/packwiz/packwiz-installer-bootstrap/releases/download/v0.0.3/packwiz-installer-bootstrap.jar"
BOOTSTRAP_SHA256="a8fbb24dc604278e97f4688e82d3d91a318b98efc08d5dbfcbcbcab6443d116c"
INSTALLER_URL="https://github.com/packwiz/packwiz-installer/releases/download/v0.5.14/packwiz-installer.jar"
INSTALLER_SHA256="c9f646908d340d84773948a9a7d98bc1dae250d35e1016dc6e2b8459760b5598"

fail() { echo "BŁĄD: $*" >&2; exit 1; }

# fetch <adres> <plik>
fetch() { curl -fsSL --retry 3 -o "$2.part" "$1" && mv "$2.part" "$2" || fail "Nie udało się pobrać $1"; }

# fetch_checked <adres> <plik> <sha256>
fetch_checked() {
    [ -f "$2" ] || fetch "$1" "$2"
    echo "$3  $2" | sha256sum -c --quiet - || { rm -f "$2"; fail "Zła suma kontrolna pliku $2. Uruchom skrypt ponownie."; }
}

command -v curl >/dev/null || fail "Brakuje programu curl."
"$JAVA" -version 2>&1 | grep -q 'version "17\.' || fail "Potrzebna jest Java 17. Ustaw zmienną JAVA na jej ścieżkę."

mkdir -p .installer
fetch "$PACK_URL" .installer/pack.toml
FORGE="$(sed -n 's/^minecraft *= *"\(.*\)".*/\1/p' .installer/pack.toml)-$(sed -n 's/^forge *= *"\(.*\)".*/\1/p' .installer/pack.toml)"
echo "$FORGE" | grep -Eq '^[0-9.]+-[0-9.]+$' || fail "Nie znam wersji Forge z $PACK_URL"

if [ ! -f "libraries/net/minecraftforge/forge/$FORGE/unix_args.txt" ]; then
    echo "Instaluję Forge $FORGE"
    fetch "https://maven.minecraftforge.net/net/minecraftforge/forge/$FORGE/forge-$FORGE-installer.jar" .installer/forge-installer.jar
    "$JAVA" -jar .installer/forge-installer.jar --installServer . > .installer/forge.log 2>&1 || fail "Instalacja Forge nie powiodła się, zobacz .installer/forge.log"
    rm -f .installer/forge-installer.jar forge-installer.jar.log run.sh run.bat
fi

fetch_checked "$BOOTSTRAP_URL" .installer/packwiz-installer-bootstrap.jar "$BOOTSTRAP_SHA256"
fetch_checked "$INSTALLER_URL" .installer/packwiz-installer.jar "$INSTALLER_SHA256"

echo "Pobieram mody i konfigurację ($PACK_REF)"
"$JAVA" -jar .installer/packwiz-installer-bootstrap.jar --bootstrap-no-update --bootstrap-main-jar .installer/packwiz-installer.jar \
    -g -s server "$PACK_URL" || fail "Instalacja nie powiodła się.
Jeśli wyżej jest napis \"must be downloaded manually\", pobierz plik z podanego adresu, włóż go do folderu mods i uruchom skrypt ponownie."

# Zwykły plik na liście packwiz nie może mieć strony "client", a te dodatki działają tylko u gracza.
rm -f mods/fancymenufix-*.jar mods/tradelistfix-*.jar mods/multiblocklistfix-*.jar mods/vividcolors-*.jar

echo "$FORGE" > .installer/forge-version.txt
echo "Gotowe. Uruchom serwer: ./start.sh"
