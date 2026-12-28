# Modpack server

**English** | [Polski](README.pl.md)

The server installs from the same list as the client (`pack.toml` in this repository), so it has the same mod versions and the same configuration. Client-only mods are skipped, and a few mods are installed only on the server.

The pack is based on [Valhelsia 5](https://www.curseforge.com/minecraft/modpacks/valhelsia-5) by ValhelsiaTeam.

You need Java 17 and about 8 GB of free RAM for the server alone.

## First installation

1. Copy the contents of this folder to a new, empty folder. Do not install over an old Valhelsia 5 server.
2. Download [Galosphere Delight 1.1.0](https://www.curseforge.com/minecraft/mc-mods/galosphere-delight-a-farmers-delight-add-on/files/4458374) and put the file `galosphere_delight_1.1.0_forge_1.19.2.jar` in the `mods` folder (create it). The same file is in the `mods` folder of the old server.
   Put `design_decor-0.4-1.19.2.jar` from [Design n' Decor 0.4.0](https://www.curseforge.com/minecraft/mc-mods/create-design-n-decor/files/5291629) and `Create-DnDesire-1.19.2-1.2c.Beta Mid-Dev.jar` from [Dreams & Desires 1.2c](https://www.curseforge.com/minecraft/mc-mods/create-dreams-desires/files/5790716) in the same folder. The authors of these three mods do not allow them to be downloaded automatically.
3. Run `update.bat` (Windows) or `./update.sh` (Linux). The script downloads Forge, the mods and the configuration.
4. Run `start.bat` or `./start.sh`. The server stops the first time: read the [Minecraft EULA](https://aka.ms/MinecraftEULA) and, if you agree, set `eula=true` in `eula.txt`.
5. Start the server again.

Set the memory in `user_jvm_args.txt`, and the port, number of players and everything else in `server.properties`.

If Java 17 is not your default version, set the `JAVA` variable, for example `JAVA=/usr/lib/jvm/java-17-openjdk-amd64/bin/java ./start.sh`. On Windows: `set JAVA=C:\path\bin\java.exe` in the same command prompt window, without quotation marks.

## Moving an old server

Always work on a copy. A world that has been opened in this pack cannot be safely opened in the original Valhelsia 5 again.

Before the first start, check that `dryguy_essentials` is in `mods`. Without it, wild cattails and tall dead bushes will disappear, holes will be left in water, new terrain will not match the old, and some blocks, items and block contents will be lost. The mod cannot repair this later.

Copy from the old server:

- `world` (including `world/serverconfig`, which holds the claim and mod settings for that world),
- `server.properties`, `ops.json`, `whitelist.json`, `banned-players.json`, `banned-ips.json`,
- `config/bluemap` and `config/create-track-map.json`: map ports and appearance,
- `config/proxy_protocol_support.json`: proxy server addresses (see below),
- `config/leaky.json`.

Do not copy the rest of the `config` folder or `kubejs`. They would overwrite the configuration shared with the client.

## Updating

The server and the players must have the same version of the pack, so the server does not update itself.

1. Stop the server and back up the `world` folder.
2. Run `update.bat` or `./update.sh`. The script removes mods that were taken off the list and replaces only what has changed. If it names a mod it cannot download, put that file in `mods` and run the script again.
3. Start the server and give players the pack file from the same version.

By default the script uses the newest version from the `main` branch. To choose a specific version, set the `PACK_REF` variable to a tag or commit: `PACK_REF=<commit> ./update.sh`.

An update may overwrite `config` files that are part of the pack. Keep settings meant only for this server in `world/serverconfig`, or write down what you change.

## Server-only mods

They are marked `side = "server"` on the list, so players do not get them and do not need them.

| Mod | What it does |
|---|---|
| BlueMap, FramedBlocks BlueMap Compat | 3D map in the browser |
| Create Track Map | map of tracks and trains in the browser |
| QuickHomes, QuickTeleports, QuickSpawns | the `/home`, `/tpa` and `/spawn` commands |
| Too Fast | turns off the "moved too quickly" limit, which pulls fast players back |
| Leaky | warns about large piles of dropped items |
| Proxy Protocol Support | players' real IP addresses when the server is behind a proxy |

Proxy Protocol Support is disabled by default in `config/proxy_protocol_support.json`. Enable it only if traffic goes through a proxy (such as HAProxy), and add the proxy's address to `proxy-protocol-whitelisted-ips`. With an empty list the mod accepts an address given by anyone, so a player could pretend to have someone else's IP.

BlueMap does not render the map until you set `accept-download: true` in `config/bluemap/core.conf` (consent to download game files from Mojang).

## Security

The `/vs perf-test` command from Valkyrien Skies can create thousands of ships at once, so by default only operators (level 2 or higher) can use it. The required level is set by `perfTestCommandPerms` in `serverconfig/valkyrienskies/valkyrienskies-server.toml` in the world folder; do not change it to 0.
