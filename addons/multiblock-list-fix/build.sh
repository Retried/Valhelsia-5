#!/usr/bin/env bash
# Builds build/multiblocklistfix-<version>.jar. Needs JDK 17 or newer and curl. On Windows run it in Git Bash.
set -euo pipefail
cd "$(dirname "$0")"

VERSION=1.0.0
LIBS=(
  https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.12.5+mixin.0.8.5/sponge-mixin-0.12.5+mixin.0.8.5.jar
  https://mediafilez.forgecdn.net/files/5222/176/ImmersiveEngineering-1.19.2-9.2.4-170.jar
  https://maven.minecraftforge.net/net/minecraftforge/fmlcore/1.19.2-43.5.2/fmlcore-1.19.2-43.5.2.jar
  https://maven.minecraftforge.net/net/minecraftforge/forgespi/6.0.0/forgespi-6.0.0.jar
)

rm -rf build/classes build/stubs
mkdir -p build/lib build/classes build/stubs
for url in "${LIBS[@]}"; do
  jar="build/lib/${url##*/}"
  [ -f "$jar" ] || curl -fsSL --retry 5 -o "$jar" "$url"
done

# Only the few Minecraft members used here are declared, under their in-game names. The stubs are not packaged.
javac --release 17 -proc:none -d build/stubs $(find stubs -name '*.java')
javac --release 17 -proc:none -cp 'build/lib/*:build/stubs' -d build/classes $(find src/main/java -name '*.java')
cp LICENSE build/classes/LICENSE_multiblocklistfix

printf 'MixinConfigs: multiblocklistfix.mixins.json\nImplementation-Version: %s\n' "$VERSION" > build/manifest.txt
jar --create --file "build/multiblocklistfix-$VERSION.jar" --manifest build/manifest.txt \
  -C build/classes . -C src/main/resources .
echo "build/multiblocklistfix-$VERSION.jar"
