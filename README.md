# Easier Recipes

A lightweight Paper/Purpur plugin that adds **7 toggleable, simplified crafting recipes** manageable via an in-game GUI or `config.yml`.

[![Modrinth](https://img.shields.io/badge/Modrinth-Easier%20Recipes-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/plugin/easierrecipes)
[![Author](https://img.shields.io/badge/Author-Hurky-2F3136?logo=modrinth&logoColor=00AF5C)](https://modrinth.com/user/Hurky)
[![Discord](https://img.shields.io/badge/Discord-Support-5865F2?logo=discord&logoColor=white)](https://discord.gg/twWdvamuXg)
[![Build](https://github.com/hurkyy/Easier-Recipes/actions/workflows/build.yml/badge.svg)](https://github.com/hurkyy/Easier-Recipes/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## Supported Versions & Branches

| Branch | Minecraft Version | Server Software | Java Version |
| --- | --- | --- | --- |
| `main` | `1.21.4 – 1.21.11` | Paper / Purpur | Java 21 |
| `26.x` | `26.1 – 26.4+` | Paper / Purpur | Java 25 |

## Recipes

| Config Key | Recipe | Pattern / Ingredients | Vanilla Recipe | Default |
| --- | --- | --- | --- | --- |
| `golden-apple` | **Golden Apple** | Cross of 4 Gold Ingots + 1 Apple in center → 1 Golden Apple | Replaced | `true` |
| `cobweb` | **Cobweb** | X-pattern of 5 Strings → 1 Cobweb | New recipe | `true` |
| `anvil` | **Anvil** | I-pattern of 7 Iron Ingots (`EEE` / ` E ` / `EEE`) → 1 Anvil | Replaced | `true` |
| `ender-chest` | **Ender Chest** | Cross of 4 Obsidian + 1 Ender Pearl in center → 1 Ender Chest | Replaced | `true` |
| `netherite-ingot` | **Netherite Ingot** | Shapeless: 2 Gold Ingots + 2 Netherite Scrap → 1 Netherite Ingot | Replaced | `false` |
| `shulker` | **Shulker Box** | 4 Diamond Blocks (corners) + 4 Obsidian (edges) + 1 Chest (center) → 1 Shulker Box | Remains active | `false` |
| `wind-charges` | **Wind Charges** | Shapeless: 1 Breeze Rod → 8 Wind Charges (vanilla: 4) | Replaced | `true` |

## Features

- **Instant in-game GUI toggle:** Open `/easierrecipes` to enable or disable any recipe with a single click—changes apply immediately with no restart or reload required.
- **Automatic recipe book sync:** Online and newly joining players automatically discover enabled custom recipes and have replaced vanilla recipes removed from their recipe book.
- **Clean vanilla restoration:** Disabling a recipe (or shutting down the server/plugin) restores the cached vanilla recipe cleanly.
- **Lightweight & configurable:** Customize recipe states and messages directly in `config.yml`.

## Installation

1. Download the latest JAR matching your Minecraft version from [Modrinth](https://modrinth.com/plugin/easierrecipes).
2. Place the JAR file into your server's `plugins/` folder.
3. Start or restart your server.
4. *(Optional)* Configure recipes in-game with `/easierrecipes` or edit `plugins/EasierRecipes/config.yml`.

## Commands & Permissions

| Command | Aliases | Description | Permission | Default |
| --- | --- | --- | --- | --- |
| `/easierrecipes` | `/er`, `/easierrecipies` | Opens the in-game recipe toggle GUI | `easierrecipes.admin` | `op` |
| `/easierrecipes reload` | `/er reload`, `/easierrecipies reload` | Reloads `config.yml` and reapplies recipe states | `easierrecipes.admin` | `op` |

## Configuration

The configuration file is automatically created at `plugins/EasierRecipes/config.yml` on first launch:

```yaml
# ========================================================
# Easier Recipes Configuration
# ========================================================
# Toggle each custom recipe on (true) or off (false).
# When disabled, the vanilla recipe is automatically restored
# (except Cobweb, which has no vanilla recipe).
# Default: All enabled except netherite-ingot and shulker.
# ========================================================

recipes:
  golden-apple: true
  cobweb: true
  anvil: true
  ender-chest: true
  netherite-ingot: false
  shulker: false
  wind-charges: true

# Chat messages sent to players/console
messages:
  no-permission: "&cYou do not have permission to use this command."
  reloaded: "&aConfiguration reloaded and recipes updated successfully."
  only-players: "&cThis command can only be used by players."
```

## Building from Source

Make sure you have the matching JDK installed:
- **Java 21** for the `main` branch (`1.21.x`)
- **Java 25** for the `26.x` branch (`26.x`)

```bash
# Linux / macOS
./gradlew build

# Windows (PowerShell / CMD)
.\gradlew.bat build
```

The compiled plugin JAR will be placed in `build/libs/`.

## Support & Links

- **Modrinth:** [modrinth.com/plugin/easierrecipes](https://modrinth.com/plugin/easierrecipes)
- **More by Hurky:** [modrinth.com/user/Hurky](https://modrinth.com/user/Hurky)
- **Discord:** [discord.gg/twWdvamuXg](https://discord.gg/twWdvamuXg)
- **Issues & Suggestions:** [GitHub Issues](https://github.com/hurkyy/Easier-Recipes/issues)

## License

This project is licensed under the [MIT License](LICENSE).
