<p align="center"><img src="modrinth/icon.png" width="128" alt="Wither Death icon"></p>

# Wither Death

A Minecraft **1.21.11** Fabric mod and data pack that make death hurt.

## Fabric mod (`src/`)

Server-side only. When a player dies:

- every player within ~64 blocks hears the **Wither spawn roar**
- the player is **banned for 10 minutes** by name and IP (local IPs such as `127.0.0.1` are skipped), then kicked 3 seconds later
- the ban expires on its own

The **tab list is hidden** for everyone; players stay visible in the world.

Requires Fabric Loader 0.20.1+ and Fabric API.

```sh
./gradlew build   # -> build/libs/witherdeath-1.0.0.jar
```

## Data pack (`datapack/`)

For hosts that don't allow custom mods (e.g. Aternos). When a player dies:

- the **Wither roar** plays for nearby players
- the player respawns as a **frozen spectator** for 10 minutes and sees "ТЫ УМЕР" once
- they return to Survival afterwards

Zip the *contents* of `datapack/` and drop the zip into `world/datapacks/`.

Admin commands:

| Command | Effect |
|---|---|
| `/function witherdeath:set_spawn` | hold dead players at your current spot |
| `/execute as <player> run function witherdeath:release` | release early |
| `/scoreboard players set #duration wd.timer <ticks>` | change the penalty length |

## Authors

- [zxzerooooo](https://github.com/zxzerooooo)
- [Claude](https://claude.com/claude-code) (Anthropic)

## License

CC0-1.0
