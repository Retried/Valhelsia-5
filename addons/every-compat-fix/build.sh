#!/usr/bin/env bash
# Builds build/everycompfix-<version>.jar. Needs JDK 17 or newer and curl. On Windows run it in Git Bash.
set -euo pipefail
cd "$(dirname "$0")"

VERSION=1.0.0
LIBS=(
  https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.12.5+mixin.0.8.5/sponge-mixin-0.12.5+mixin.0.8.5.jar
  https://cdn.modrinth.com/data/eiktJyw1/versions/frSRyqhI/everycomp-1.19.2-2.5.37.jar
  https://mediafilez.forgecdn.net/files/5567/102/moonlight-1.19.2-2.3.7-forge.jar
)

rm -rf build/classes build/stubs
mkdir -p build/lib build/classes build/stubs
for url in "${LIBS[@]}"; do
  jar="build/lib/${url##*/}"
  [ -f "$jar" ] || curl -fsSL --retry 5 -o "$jar" "$url"
done

# Minecraft classes are only named in signatures, so empty stubs are enough to compile. They are not packaged.
javac --release 17 -proc:none -d build/stubs $(find stubs -name '*.java')
javac --release 17 -proc:none -cp 'build/lib/*:build/stubs' -d build/classes $(find src/main/java -name '*.java')
cp LICENSE build/classes/LICENSE_everycompfix

printf 'MixinConfigs: everycompfix.mixins.json\nImplementation-Version: %s\n' "$VERSION" > build/manifest.txt
jar --create --file "build/everycompfix-$VERSION.jar" --manifest build/manifest.txt \
  -C build/classes . -C src/main/resources .
echo "build/everycompfix-$VERSION.jar"
