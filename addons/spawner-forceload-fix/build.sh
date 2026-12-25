#!/usr/bin/env bash
# Builds build/spawnerfix-<version>.jar. Needs JDK 17 or newer and curl. On Windows run it in Git Bash.
set -euo pipefail
cd "$(dirname "$0")"

VERSION=1.0.0
# Open Parties and Claims is only compiled against, not packaged.
LIBS=(
  https://cdn.modrinth.com/data/gF3BGWvG/versions/fZdY5Ubz/open-parties-and-claims-forge-1.19.2-0.34.1.jar
  https://libraries.minecraft.net/it/unimi/dsi/fastutil/8.5.6/fastutil-8.5.6.jar
  https://libraries.minecraft.net/org/slf4j/slf4j-api/1.8.0-beta4/slf4j-api-1.8.0-beta4.jar
)

rm -rf build/classes build/stubs
mkdir -p build/lib build/classes build/stubs
for url in "${LIBS[@]}"; do
  jar="build/lib/${url##*/}"
  [ -f "$jar" ] || curl -fsSL --retry 5 -o "$jar" "$url"
done

# Only the few members of Minecraft and Forge used here are declared, under their in-game names. The stubs are not packaged.
javac --release 17 -proc:none -cp 'build/lib/*' -d build/stubs $(find stubs -name '*.java')
javac --release 17 -proc:none -cp 'build/lib/*:build/stubs' -d build/classes $(find src/main/java -name '*.java')
cp LICENSE build/classes/LICENSE_spawnerfix

printf 'Implementation-Version: %s\n' "$VERSION" > build/manifest.txt
jar --create --file "build/spawnerfix-$VERSION.jar" --manifest build/manifest.txt \
  -C build/classes . -C src/main/resources .
echo "build/spawnerfix-$VERSION.jar"
