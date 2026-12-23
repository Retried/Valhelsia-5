#!/bin/sh
# Uruchamia serwer. Pamięć ustawisz w user_jvm_args.txt.
set -eu
cd "$(dirname "$0")"

JAVA="${JAVA:-java}"

[ -f .installer/forge-version.txt ] || { echo "Najpierw uruchom ./update.sh" >&2; exit 1; }
exec "$JAVA" @user_jvm_args.txt "@libraries/net/minecraftforge/forge/$(cat .installer/forge-version.txt)/unix_args.txt" nogui
