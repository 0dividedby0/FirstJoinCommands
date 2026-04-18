# First Join Commands

Forge mod for Minecraft 1.20.1 that executes configurable server commands exactly once per player, the first time that player joins the world.

## Example Use Case

Automatically grant a starter kit:

- starterkit give <player> default

## Configuration

The server config file is created at:

- config/firstjoincommands-common.toml

Default values:

- enabled = true
- commands = ["starterkit give <player> default"]
- nonHostCommands = []

Placeholders:

- <player> -> player name
- <uuid> -> player UUID

Host filtering:

- commands runs for everyone
- nonHostCommands skips the integrated-server host in singleplayer/LAN
- on dedicated servers, every player is treated as non-host

## Compatibility

- Minecraft: 1.20.1
- Forge: 47.4.10+
- Java: 17

## Build

- ./gradlew build

Built jar output:

- build/libs/firstjoincommands-1.0.0.jar
