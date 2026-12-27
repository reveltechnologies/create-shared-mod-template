# Create Shared Mod Template

A ready-to-use, pure Java 17 starter template for building a multi-version, cross-loader **Create** addon powered by **[Create Shared](https://github.com/reveltechnologies/Create-Shared)** and **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**.

## What's Included

- **Dual `ServiceLoader` entrypoints**: `ExampleRevelEntrypoint` (`RevelLibMod`) and `ExampleCreateEntrypoint` (`CreateSharedMod`)
- **Items & Creative Tab** (`ModItems`): Custom items and a sorted creative tab via Revel Lib
- **Kinetic Machine** (`ExampleKineticMillBlock` + `ExampleKineticMillBlockEntity`): Rotational block with stress impact, shaft faces, inline Wrench behavior, Engineer's Goggles tooltip, and NBT-backed kinetic ticking
- **Create Recipes** (`ModCreateRecipes`): Crushing, Pressing, Heated Mixing (with fluid input), and Sequenced Assembly
- **Integrations** (`ModCreateIntegrations`): Heat source, Display Link RPM source, Ponder tag, and Ponder storyboard
- **Loader Metadata**: `META-INF/neoforge.mods.toml`, `META-INF/mods.toml`, and `fabric.mod.json`
- **CI Workflow**: `.github/workflows/build.yml`

## Quick Start

1. Click **Use this template** on GitHub to create your own repository (or clone this repo).
2. Update `mod_id`, `mod_name`, `mod_group_id`, and `mod_authors` in `gradle.properties`.
3. Rename the package `com.example.createaddon`, update both files under `src/main/resources/META-INF/services/`, and rename `assets/example_create_addon/`.
4. Configure GitHub Packages credentials (`gpr.user` / `gpr.key` in `~/.gradle/gradle.properties`, or `GITHUB_ACTOR` / `GITHUB_TOKEN`).
5. Build:
   ```bash
   ./gradlew build
   ```

The universal JAR is output to `build/libs/<mod_id>-<version>-common.jar`.

## Testing in a Loader Client

Launch Minecraft directly with the matching **Create**, **Create Shared**, **Revel Lib**, and your built mod JAR staged into `run/mods/`:

```bash
./gradlew runclient neoforge 1.21.1
./gradlew runclient forge 1.20.1
./gradlew runclient fabric 1.21.1
```

Argument order is flexible (`./gradlew runclient 1.21.1 neoforge` or `-Ploader=neoforge -Pmc=1.21.1`). If you place custom JARs for Create, Create Shared, or Revel Lib in `run/mods/`, they are reused automatically. To build only the universal JAR:

```bash
./gradlew buildCommon
```

## Links

### Create Shared
- **Repository:** [reveltechnologies/Create-Shared](https://github.com/reveltechnologies/Create-Shared)
- **Wiki (Docs):** [Create Shared Wiki](https://github.com/reveltechnologies/Create-Shared/wiki)
- **Packages:** [GitHub Packages](https://github.com/reveltechnologies/Create-Shared/packages)
- **Modrinth:** [modrinth.com/mod/create-shared](https://modrinth.com/mod/create-shared)
- **CurseForge:** [curseforge.com/minecraft/mc-mods/create-shared](https://www.curseforge.com/minecraft/mc-mods/create-shared)
- **Issues:** [GitHub Issues](https://github.com/reveltechnologies/Create-Shared/issues)
- **Discord:** [Join our Discord](https://discord.gg/WE4vFTRwcV)

### Revel Lib
- **Repository:** [reveltechnologies/Revel-Lib](https://github.com/reveltechnologies/Revel-Lib)
- **Wiki (Docs):** [Revel Lib Wiki](https://github.com/reveltechnologies/Revel-Lib/wiki)
- **Modrinth:** [modrinth.com/mod/revel-lib](https://modrinth.com/mod/revel-lib)
- **CurseForge:** [curseforge.com/minecraft/mc-mods/revel-lib](https://www.curseforge.com/minecraft/mc-mods/revel-lib)
