# Youngwilcy ModPack

**English** | [Polski](README.pl.md)

A modpack for Minecraft 1.19.2 (Forge).

## Credits

This modpack is based on [Valhelsia 5](https://www.curseforge.com/minecraft/modpacks/valhelsia-5) by **ValhelsiaTeam**. The team agreed to it being shared on two conditions: we give them credit, and we do not use their name or logo. ValhelsiaTeam does not make or support this version, so please do not send them questions or bug reports about it.

The full notice for players is in [`CREDITS.txt`](CREDITS.txt), which is included in every copy of the pack.

## Rules for using the Valhelsia name

- The Valhelsia name and logo may only appear in the credits.
- The exceptions are ValhelsiaTeam's own mods (Valhelsia Core, Structures, Furniture, Tweaks) and technical identifiers such as `valhelsia:crafting/...` in recipe names. Changing those could break existing worlds, for example saved AE2 patterns.
- Do not remove the author headers in the `kubejs` scripts.

## Renaming the pack

```
python3 tools/set-name.py "New name"
packwiz refresh
```

The script writes the name to `pack.toml`, the game window title, the Discord status, item tooltips, the welcome message and Better Compatibility Checker.

You can add your own graphics later:

- window icon: `kubejs/config/packicon.png` (a square PNG),
- menu logo: the `title_screen_logo` element in `config/fancymenu/customization/main_menu.txt` is currently the regular Minecraft logo.

The heading and large image of the Discord status depend on the application set as `applicationID` in `config/simple-rpc/simple-rpc.toml`. It is currently the default application of the Simple Discord RPC mod. To show your own name and logo there, create your own application in the [Discord Developer Portal](https://discord.com/developers/applications).

## Documentation

- [Mod list](docs/mod-list.md)
- [Server](server/README.md)
- [Automatic updates in Prism](docs/auto-update.md)
- [Quest book](docs/questbook.md)
