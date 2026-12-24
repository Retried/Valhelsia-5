#!/usr/bin/env bash
# Builds build/entitydataorder-<version>.jar. Needs JDK 17 or newer and curl. On Windows run it in Git Bash.
set -euo pipefail
cd "$(dirname "$0")"

VERSION=1.0.0
LIBS=(
  https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.12.5+mixin.0.8.5/sponge-mixin-0.12.5+mixin.0.8.5.jar
  https://maven.fabricmc.net/org/ow2/asm/asm/9.3/asm-9.3.jar
  https://maven.fabricmc.net/org/ow2/asm/asm-tree/9.3/asm-tree-9.3.jar
)

rm -rf build/classes
mkdir -p build/lib build/classes
for url in "${LIBS[@]}"; do
  jar="build/lib/${url##*/}"
  [ -f "$jar" ] || curl -fsSL --retry 5 -o "$jar" "$url"
done

javac --release 17 -proc:none -cp 'build/lib/*' -d build/classes $(find src/main/java -name '*.java')
cp LICENSE build/classes/LICENSE_entitydataorder

printf 'MixinConfigs: entitydataorder.mixins.json\nImplementation-Version: %s\n' "$VERSION" > build/manifest.txt
jar --create --file "build/entitydataorder-$VERSION.jar" --manifest build/manifest.txt \
  -C build/classes . -C src/main/resources .
echo "build/entitydataorder-$VERSION.jar"
