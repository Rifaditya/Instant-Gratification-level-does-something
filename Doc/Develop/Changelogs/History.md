# Design Changelog History

All conceptual changes and design refinements for **Level Does Something** are recorded below.

---

## [1.0.12+A-26.1.2 / 1.0.11+26.2 / 1.0.11+26.3] - 2026-12-02
### Fixed
- **`[BL-LDS-008]` Client Class Annotations (`@Environment(EnvType.CLIENT)`) & Static Mixin Refmap Hygiene**:
  - **Added `@Environment(EnvType.CLIENT)` & GPLv3 Headers**: Annotated `ClientPacketListenerMixin` (`26.1.2`, `26.2`, `26.3`) and `ClothConfigScreenHelper` (`26.1.2`) with `@Environment(EnvType.CLIENT)` and single-line `// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3` headers, and added `@Environment(EnvType.CLIENT)` to `YaclScreenHelper` and `ModMenuIntegration` (`26.2`, `26.3`) for 3-anchor parity (`ClientPacketListenerMixin` sound pitch math, `PlayerMixin`, and `26.1.2` Cloth Config left strictly untouched).
  - **Static Empty Refmap & Parchment Alignment**: Added `src/main/resources/level-does-something-refmap.json` (`{"mappings": {}, "data": {}}`) across all 3 anchors (`[ERR-20261030-002]`) and aligned `v26.3/gradle.properties` `parchment_minecraft_version=26.3`.
  - **Pillar 5 Regression Tests**: Added `testRefmapIntegrity()` and bytecode `.class` inspection `testClientClassesOutsideClientPackageCarryEnvironmentAnnotation()` (`RuntimeInvisibleAnnotations`, because `@Environment` uses `RetentionPolicy.CLASS`) to `SidednessContractTest` across all 3 anchors.
  - **Verification**: Passed `12/12` (`26.1.2`), `8/8` (`26.2` via ephemeral `[ERR-20261126-001]` LWJGL init-script), and `8/8` (`26.3`) clean builds/tests; `code_auditor.py` reported `0` CRITICAL across all 3 anchors (`--check-profiles` exit `0`); 4-point SHA256 JAR parity verified (`c8dd5ca`, `1dc0ddf`).

---

## [1.0.11+A-26.1.2] - 2026-12-01
### Fixed
- **`[BL-LDS-007]` Optional Cloth Config Screen Factory Guard (`MC 26.1.2` `1.0.11+A-26.1.2`)**:
  - **Guarded `ModMenuIntegration`**: Added `@Environment(EnvType.CLIENT)`, single-line GPLv3 header, exception/null-safe `isClothConfigLoaded()` (`"cloth-config"` / `"cloth-config2"`), and lazy `resolveConfigScreenFactory(boolean, Supplier<ConfigScreenFactory<?>>)` catching `LinkageError | RuntimeException` so ModMenu without Cloth Config returns `parent -> null` with zero `NoClassDefFoundError` (`v26.2` and `v26.3` already safe via `GuiHelper.getOptionalYaclFactory`).
  - **Verification**: Added `testImplementation` ModMenu and 4 JUnit 5 tests in `config/ModMenuIntegrationTest` (direct headless, custom blocking `ClassLoader` rejecting `me.shedaniel.*` & `ClothConfigScreenHelper`, dual-polarity + `LinkageError` shield, and bytecode constant-pool check). Passed `10/10` JUnit tests (`8e12f37`), `0` findings on touched files, `--check-profiles` clean, and byte-identical 4-point JAR distribution (`cc8a890`).

---

## [1.0.10] - 2026-11-27
### Fixed
- **`[BL-LDS-006]` Vanilla-Client Compatibility & Dual-Delivery Aura Sync (`MC 26.1.2` `1.0.10+A-26.1.2`, `MC 26.2` `1.0.10+26.2`, `MC 26.3` `1.0.10+26.3`)**:
  - **Removed `SynchedEntityData.defineId` from `PlayerMixin`**: Eliminated `leveldoessomething$DATA_AURA_LEVEL` and `@Inject(method = "defineSynchedData", ...)` across all three active anchors (`26.1.2`, `26.2`, `26.3`), preserving 100% vanilla `Player` entity tracker ID parity so unmodded vanilla clients join without decoder mismatches or disconnects.
  - **Dual-Delivery Networking (`LevelAuraSyncPayload` + `LevelAuraNetworking`)**: Registered optional S2C `CustomPacketPayload` (`leveldoessomething:aura_sync`) with `ServerPlayNetworking.canSend` detection and `ServerPlayConnectionEvents.JOIN` state sync for modded clients (`ClientPlayNetworking.registerGlobalReceiver` updating `LevelAuraTracker`), paired with a 4-tick throttled (`(tickCount & 3) == 0`) `ServerLevel.sendParticles(ServerPlayer, ...)` fallback for nearby unmodded vanilla clients.
  - **Live `RULE_ENABLE_AURA` Tick Reactivity**: Updated `PlayerMixin#onTick` to react immediately to runtime `/gamerule` toggles regardless of XP level changes and guard `isSpectator() || isInvisible()`.
  - **Verification**: Passed `18/18` JUnit tests per anchor, `code_auditor.py --check-vanilla-compat --scan-jars` (Suite 12 clean with `0` CRITICAL findings across `26.1.2`, `26.2`, and `26.3`), and live unmodded vanilla-client server join verification.

---

## [1.0.8]
### Fixed
- **ClientPacketListenerMixin Superclass Shadow Fix**: Removed invalid `@Shadow protected Minecraft minecraft;` in `ClientPacketListenerMixin`. The `minecraft` field is declared on `ClientCommonPacketListenerImpl` (superclass), which caused SpongePowered Mixin to crash during startup with an `InvalidMixinException`. Now accesses `Minecraft.getInstance().player` directly.

---

## [1.0.7]
### Fixed
- **GameRule Identifier Path Compliance**: Converted GameRule registration keys from CamelCase (`levelPowerCurveType`, etc.) to lower snake_case (`level_power_curve_type`, etc.) to comply with Minecraft's `[a-z0-9/._-]` `Identifier` path validation, preventing an `IdentifierException` during startup.

---

## [1.0.6]
### Fixed
- **Mixin Startup Crash**: Removed redundant `@Shadow getEntityData()` in `PlayerMixin`. Since `PlayerMixin` extends `LivingEntity` (and `Entity`), `getEntityData()` is natively inherited. The explicit shadow declaration caused an `InvalidMixinException` on game startup.

---

## [1.0.4+A-26.1.2] - 2026-05-22
### Fixed
- **Mixin Prefixing**: Prefixed `@Unique` fields and methods in `PlayerMixin` with `leveldoessomething$` to prevent namespace collisions.
- **Unused Imports**: Cleaned up unused imports across Java classes to satisfy the Sanitary Verification audit checklist.

### Changed
- **Mixin Configuration**: Configured missing `refmap` property inside `level-does-something.mixins.json` pointing to `level-does-something-refmap.json`.
- **Mod Metadata**: Added suggested dependencies for Cloth Config and ModMenu inside `fabric.mod.json`.
- **Documentation**: Generated the root `README.md`, `Doc/Players/guide.md`, and CurseForge/Modrinth platform description pages following the Standard Alignment standard.

## [1.0.3+A-26.1.2] - 2026-05-22
### Changed
- **Build Configuration**: Switched GUI dependencies to use `compileOnly` and `runtimeOnly` configurations, and commented out official Mojang mappings to resolve compile issues in non-obfuscated environments.

## [1.0.2+A-26.1.2] - 2026-05-22
### Changed
- **Build Configuration**: Restored mapping resolution in `build.gradle` by uncommenting `mappings loom.officialMojangMappings()`.

## [1.0.1+A-26.1.2] - 2026-05-22
### Added
- **Client Sound Pitch Shift Mixin**: Implemented `ClientPacketListenerMixin` to intercept experience pickup sounds and shift pitch higher based on level.
- **Localization File**: Created standard `en_us.json` language assets defining spaces-based GameRule names, detailed tooltips, and client config options.
- **Config & Build Verification**: Completed build preparations and resolved critical `getBoolean`/`getInt` GameRule lookup methods to use Mojang-mapped `.get(...)` calls.

### Changed
- **Removed Unused Mixin**: Cleaned up the mixins config JSON by removing the empty `ExperienceOrbMixin`.

---

## [1.0.0-draft.2] - 2026-05-22
### Added
- **Logarithmic Scaling Default**: Shifted the default progression curve from Step-wise Exponential to a Smooth Logarithmic Curve (`Curve 1`) for more balanced, early-game friendly progression.
- **Extended Passive Buffs**: Added passive scaling for `Attributes.LUCK` and `Attributes.MAX_HEALTH` to make higher level hoarding even more satisfying.
- **Out of Scope & Exclusions Section**: Formally excluded Knockback Resistance, Armor/Armor Toughness, Attack Speed, and Flight Speed/Gravity with documented design and technical reasoning.
- **Dual-Layer Visual Toggles**:
  - Added server-side `levelPowerEnableAura` GameRule toggle.
  - Added client-side config file (`level-does-something-client.json`) with `enableClientAuraParticles` and `enableClientSoundPitch` properties to allow players to disable graphics/sounds locally.
- **Architecture Overview**: Created `architecture.md` detailing the visual aura synchronization flow using native DataTrackers.

### Changed
- Re-aligned all documentation files to follow standard core guidelines, removing internal codename references.

---

## [1.0.0-draft.1] - 2026-05-22
### Added
- **Initial Concept**: Outlined the core idea of giving players statistical buffs based on accumulated experience levels.
- **Exponential Step Curve**: Proposed power-of-two level thresholds (2, 4, 8, 16, 32...) that double base modifiers.
- **Initial Attributes**: Planned boosts for block break speed, attack damage, and movement speed.
- **Aesthetic Ideas**: Suggested faint golden experience particles and sound pitch modifications for high-level players.
