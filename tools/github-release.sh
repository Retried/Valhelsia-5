#!/usr/bin/env bash
# Publikuje na GitHubie wydanie wersji zapisanej w pack.toml, z plikiem dla gracza i dla serwera.
# Istniejącego wydania ani taga nie zmienia. Uruchamia go .github/workflows/release.yml.
#
# Użycie: tools/github-release.sh [--dry-run] [FOLDER_Z_WYDANĄ_PACZKĄ]
# --dry-run tylko tworzy pliki i opis.
set -euo pipefail

dry_run=false
if [ "${1:-}" = --dry-run ]; then dry_run=true; shift; fi
here=$(cd "$(dirname "$0")/.." && pwd)
pack=$(cd "${1:-$here}" && pwd)

read -r version minecraft forge < <(python3 - "$pack/pack.toml" <<'PY'
import sys, tomllib
with open(sys.argv[1], "rb") as file:
    pack = tomllib.load(file)
print(pack["version"], pack["versions"]["minecraft"], pack["versions"]["forge"])
PY
)
if ! [[ $version =~ ^[0-9]+(\.[0-9]+)+$ ]]; then
  echo "Numer wersji w pack.toml nie wygląda na wydanie: $version" >&2
  exit 1
fi
tag="v$version"

if ! $dry_run; then
  tags=$(gh api --paginate "repos/$GITHUB_REPOSITORY/releases" --jq '.[].tag_name')
  if grep -qxF "$tag" <<<"$tags"; then
    echo "Wydanie $tag już istnieje, niczego nie zmieniam."
    exit 0
  fi
fi

out=$(mktemp -d)
# Nazwa pliku staje się nazwą instancji w Prism.
python3 "$pack/tools/export-prism.py" "$out/Youngwilcy ModPack.zip" release
mv "$out/Youngwilcy ModPack.zip" "$out/Youngwilcy-ModPack.zip"
(cd "$pack/server" && zip -qr -X "$out/Youngwilcy-ModPack-Server.zip" .)
sed -e "s/@VERSION@/$version/g" -e "s/@MINECRAFT@/$minecraft/g" -e "s/@FORGE@/$forge/g" \
  "$here/.github/release-notes.md" > "$out/notes.md"

for name in Youngwilcy-ModPack.zip Youngwilcy-ModPack-Server.zip; do
  echo "== $name"
  unzip -l "$out/$name"
done

if $dry_run; then
  echo "Próba: wydanie $tag nie zostało opublikowane. Pliki: $out"
  exit 0
fi

# Wydanie pojawia się publicznie dopiero po wysłaniu obu plików.
gh release create "$tag" \
  "$out/Youngwilcy-ModPack.zip" "$out/Youngwilcy-ModPack-Server.zip" \
  --repo "$GITHUB_REPOSITORY" \
  --target "$(git -C "$pack" rev-parse HEAD)" \
  --title "Youngwilcy ModPack $version" \
  --notes-file "$out/notes.md" \
  --latest
