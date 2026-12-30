# Moving from Valhelsia 5

**English** | [Polski](migration.pl.md)

The script in the `migracja` folder moves worlds, settings and other player data from the old instance to this pack. It only copies: the old instance stays as it is. It runs on Windows 10 and 11, and its messages are in Polish.

## How to use it

1. Start the new pack once, wait for the main menu and close the game. Close the old one too.
2. In Prism, right-click the new instance and choose `Folder`. Open `minecraft`, then `migracja`.
3. Double-click `Przenies-z-Valhelsii-5.bat`.
4. Pick the number of the old instance and the worlds. Pressing Enter picks the first instance on the list and all worlds.

The script looks for instances in Prism, CurseForge, ATLauncher and the Modrinth app. If it finds none, it opens a folder picker.

## What is moved

| Moved | Kept from the new pack |
|---|---|
| worlds | mods and their gameplay settings |
| Xaero maps and waypoints, also from servers | Embeddium graphics settings |
| server list | settings the player never changed |
| screenshots, Create schematics, MineColonies blueprints, music sheets | |
| key bindings and game options the player changed | |
| look and comfort settings of mods (`client` files), if the player changed them | |
| the player's own resource packs, enabled as before | |

JEI bookmarks, shaders, world backups and mods added by the player are not moved. The script lists such mods, because without them their blocks disappear from the world.

## Good to know

- A world opened in this pack can no longer be opened safely in Valhelsia 5. The original stays in the old instance.
- If a world with the same name is already here, the moved one gets `(stara paczka)` added to its folder name.
- The script can be run again. It then moves only what is missing, and asks about settings.
- Earlier versions of changed files are in `migracja/kopie`, and the log is in `migracja/raport.txt`.

## For pack developers

- `migracja/ustawienia-5.3.0.json` holds the default settings of the original, so the script can tell what the player changed. `tools/migration-baseline.py` creates it.
- The script must work in Windows PowerShell 5.1, so `przenies.ps1` is saved as UTF-8 with BOM.
- After a change, run `powershell -ExecutionPolicy Bypass -File tools\test-migracja.ps1` on Windows, then `packwiz refresh`.
- `przenies.ps1 -Probnie` shows what it would do and writes nothing.
