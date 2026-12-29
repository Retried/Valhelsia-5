# Pack name and branding

**English** | [Polski](pack-name.pl.md)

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
- README banner: `docs/images/banner.png`. The script does not change the name in this picture.
- main menu logo: `kubejs/assets/custom-menu/textures/gui/youngwilcy.png`, drawn by `python3 tools/menu-art.py` together with the two square link buttons. The script does not follow `set-name.py`, so change the word in `WORD` by hand. If the picture size changes, also change the `image` element in `config/fancymenu/customization/main_menu.txt`.

The heading and large image of the Discord status depend on the application set as `applicationID` in `config/simple-rpc/simple-rpc.toml`. It is currently the default application of the Simple Discord RPC mod. To show your own name and logo there, create your own application in the [Discord Developer Portal](https://discord.com/developers/applications).
