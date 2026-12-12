# Daffodil 26.4 port

This separate project carries the 26.3 Daffodil implementation forward to Minecraft 26.4. It targets NeoForge 26.4.0.21-beta, ModDevGradle 2.0.148, Gradle 9.2.1, and Java 25. NeoForge's 26.4 build is currently a beta.

## Build and launch

- Open `v26.4` as the Gradle project in IntelliJ IDEA.
- Run `gradlew build` to produce the mod jar.
- Run `gradlew runClient` for a local client, or `gradlew runServer` for a local server.
- Run `gradlew runData` to generate data resources.

The `v26.3` and historical `v1.20.1` projects remain separate and unchanged.

## Port changes

- Updated Minecraft and NeoForge dependency metadata for 26.4.
- NeoForge loads the mod resource/data pack directly; the 26.4 source tree has no standalone `pack.mcmeta`.
- Added `minecraft:ice_caves` to Permafrost geode placement and vanilla amethyst-geode removal.
- Added Ice Caves to both Permafrost-related abandoned-mineshaft loot modifier biome conditions.

All other mod content is carried forward from `v26.3`.