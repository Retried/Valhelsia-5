# Automatic updates in Prism

**English** | [Polski](auto-update.pl.md)

An instance made with `tools/export-prism.py` compares itself with the mod list in this repository on every start and downloads only what has changed. There is no need to import a new file after every change. It works in Prism Launcher, but not in the CurseForge app.

## Installation

1. In Prism choose `Add Instance`, then `Import`, and select the zip file.
2. Start the instance. The first start downloads the whole pack, about 1 GB.
3. A `Failed file downloads` window appears with Galosphere Delight, the only mod you have to download by hand. Click `Open missing mods`, save the file in the `minecraft/mods` folder of this instance and click `Continue`. This step is needed only once.

Without internet access an error window appears. `Continue without updating` starts the game in the version that is already on the disk.

## What an update keeps

| Kept | Changed |
|---|---|
| worlds, screenshots, Xaero maps, server list | mods on the list: new versions, added and removed mods |
| `options.txt`, key bindings, graphics settings | `config` and `kubejs` files that changed in the pack |
| mods and resource packs you added yourself | Forge version, after you confirm it in a window |
| settings marked `preserve = true` in `index.toml` | |

If a player changes a file that the pack has not touched, their change stays. If the pack changes the same file too, the pack's version wins. The exception is files with `preserve = true`, for example the minimap, Jade and visual settings: the pack writes them only when they are missing. Changes to these files therefore do not reach players who already have the pack.

To mark another file, add `preserve = true` under its entry in `index.toml`. `packwiz refresh` keeps the mark.

## Creating the zip file

```
python3 tools/export-prism.py "Instance name.zip" [branch or tag]
```

By default the instance follows `main`, so it gets every merged change on the next start. **The server does not update itself.** Anyone who starts the game after a mod change is merged may be unable to join the server until you run `update.bat` on it. Give players an instance that follows a separate branch, and move that branch together with the server update (`PACK_REF`).
