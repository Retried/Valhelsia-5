#!/usr/bin/env bash
# Builds build/fancymenufix-<version>.jar. Needs JDK 17 or newer and curl. On Windows run it in Git Bash.
set -euo pipefail
cd "$(dirname "$0")"

VERSION=1.0.0
MIXIN=sponge-mixin-0.12.5+mixin.0.8.5.jar
MIXIN_URL="https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.12.5+mixin.0.8.5/$MIXIN"

rm -rf build/stubs build/classes
mkdir -p build/lib build/stubs build/classes
[ -f "build/lib/$MIXIN" ] || curl -fL -o "build/lib/$MIXIN" "$MIXIN_URL"

case "$(uname -s)" in MINGW* | MSYS* | CYGWIN*) SEP=';' ;; *) SEP=':' ;; esac

javac --release 17 -d build/stubs stubs/net/minecraft/resources/ResourceLocation.java
javac --release 17 -proc:none -cp "build/stubs${SEP}build/lib/$MIXIN" -d build/classes \
  src/main/java/io/github/retried/fancymenufix/mixin/GuiGraphicsMixin.java
cp LICENSE build/classes/LICENSE_fancymenufix

printf 'MixinConfigs: fancymenufix.mixins.json\nImplementation-Version: %s\n' "$VERSION" > build/manifest.txt
jar --create --file "build/fancymenufix-$VERSION.jar" --manifest build/manifest.txt \
  -C build/classes . -C src/main/resources .
echo "build/fancymenufix-$VERSION.jar"
