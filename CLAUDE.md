# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**LegendaryVajara** is a Minecraft Forge mod for MC 1.20.1 (Forge 47.4.18). It adds a single legendary pickaxe — the Vajara — which insta-mines all blocks and has near-infinite durability. Built with Java 17 and ForgeGradle 6.

## Build & Run Commands

```bash
# Build the mod jar (output: build/libs/legendaryvajara-<version>.jar)
./gradlew build

# Launch Minecraft client in dev environment
./gradlew runClient

# Launch dedicated server
./gradlew runServer

# Run data generators (outputs to src/generated/resources/)
./gradlew runData
```

The `reobfJar` task runs automatically after `jar` to produce the distribution-ready jar at `build/reobfJar/output.jar`.

## Architecture

```
src/main/java/org/lawet/com/legendaryvajara/
├── Legendaryvajara.java        # @Mod entry point — registers item bus, adds to creative tab
├── Item/
│   ├── ModItems.java           # DeferredRegister<Item> — all item registrations live here
│   └── VajaraPickaxeItem.java  # Custom PickaxeItem with overridden behavior
└── misc/
    └── ModToolTiers.java       # Tier definition (durability, speed, level, repair ingredient)

src/main/resources/
├── META-INF/mods.toml          # Mod metadata and Forge dependency declarations
├── assets/legendaryvajara/
│   ├── lang/en_us.json         # Item display names
│   ├── models/item/vajara.json # Item model
│   └── textures/item/vajara.png
└── data/legendaryvajara/
    └── recipes/vajara.json     # Shaped crafting recipe
```

## Key Patterns

**Item registration**: All items go in `ModItems` using `DeferredRegister`. Register the `DeferredRegister` on the mod event bus in the `Legendaryvajara` constructor. Adding to creative tabs is done via `BuildCreativeModeTabContentsEvent` in `addCreative()`.

**Tool tier**: Defined as an anonymous `Tier` implementation in `ModToolTiers`. Repair ingredient is `minecraft:redstone_block`.

**VajaraPickaxeItem behavior**:
- `getDestroySpeed`: returns `Float.MAX_VALUE` (insta-mine) unless ≤10 durability remaining, in which case returns `0.0f`
- `canApplyAtEnchantingTable`: only Fortune and Silk Touch allowed
- `isCorrectToolForDrops`: always `true` (mines everything with proper drops)

## Versioning

`mod_version` in `gradle.properties` follows `YY.M.DD` format (e.g., `26.3.31` = year 26, month 3, day 31).
