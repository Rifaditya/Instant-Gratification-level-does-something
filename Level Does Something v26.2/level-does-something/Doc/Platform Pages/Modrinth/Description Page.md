<div align="center">
  <img src="../../Media/icon.png" width="128" alt="Level Does Something Icon">
</div>

<p align="center">
    <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
    <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
    <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-blue?style=for-the-badge&logo=modrinth" alt="Modrinth: Dasik Library"></a>
    <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java" alt="Java">
    <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL%20v1.0-blue?style=for-the-badge" alt="License DSRL v1.0"></a>
    <img src="https://img.shields.io/badge/Minecraft-26.1+-brightgreen?style=for-the-badge" alt="Minecraft 26.1+">
</p>

# 📈 Level Does Something!

**Active Version Policy:** I build **1 JAR for 1 Version**. I only update and maintain the latest active Minecraft version (e.g. when 26.3 is released, 26.2 is retired). No backports or legacy version maintenance. Please do not ask.

> **Stop hoarding levels for nothing. Make your experience level do something.**

**Level Does Something!** translates your experience level points into real passive power. Hoard experience to scale up your break speed, attack damage, movement speed, luck, and maximum health. Complete with custom scaling curves, ambient particle effects, and acoustic milestone chimes.

Part of the **Instant Gratification Collection** — mods that respect the player's time and enhance vanilla loops.

---

## ✨ Features

### 📊 Level-Based Passive Attribute Boosts
Accumulate experience to scale up 5 core player attributes:
- ⛏️ **Block Break Speed**: Mine and harvest blocks faster.
- 🗡️ **Attack Damage**: Strike harder with every melee hit.
- 🏃 **Movement Speed**: Traverse the land quicker.
- 🍀 **Luck**: Get better loot from chests and fishing.
- ❤️ **Max Health**: Earn up to several extra hearts dynamically!

### 📐 Three Scaling Curves
Server operators can select how attributes scale:
- **Smooth Logarithmic** (Default): Fast scaling in early levels, tapering off gracefully for high levels. Prevents players from becoming overly overpowered.
- **Exponential Steps**: Modifiers double at power-of-two milestones (`Level 2, 4, 8, 16, 32...`) up to a configurable max tier.
- **Simple Linear**: A flat, direct multiplier per level.

### 🌟 Ambient Visual Aura & Milestones
- **Ambient Particle Aura**: Reaching Level 30 or higher surrounds you with a swirling aura of gold and green sparkles, visible to everyone.
- **Triumphant Chimes**: Milestone chimes play globally when you cross levels 30, 60, and 100.
- **XP Pitch-Shifting**: Experience orb pickup sounds shift higher in pitch as your level increases.

---

## ⚙️ Configuration (Native Game Rules)


> [!IMPORTANT]
> **Config vs. In-Game GameRules:**
> The global configuration file only defines **default values for new worlds** at creation time.
> If you have **already created/opened a world**, changing the config file will have no effect. You must change the settings in-game using the **Edit Game Rules** UI screen or the /gamerule command.
No config files needed on the server. Everything is handled via the native **Edit Game Rules** screen or commands:

```sql
/gamerule leveldoessomething:levelPowerCurveType 1       → 0 = Exponential, 1 = Logarithmic, 2 = Linear
/gamerule leveldoessomething:levelPowerBaseMultiplier 10   → Base scaling factor in basis points (10 = 0.1% per level)
/gamerule leveldoessomething:levelPowerMaxTier 10          → Maximum tier limit for the exponential curve
/gamerule leveldoessomething:levelPowerEnableAura true     → Toggle the ambient visual particle aura
/gamerule leveldoessomething:levelPowerEnableSoundPitch true → Toggle the XP sound pitch-shifts and milestone chimes
```

*Players can locally toggle particle visuals and sound shifts using Cloth Config and ModMenu to accommodate client performance.*

---

### 💬 Join the Community & Get Support
Looking for help, want to test early beta builds, or vote on upcoming features? Join our official Discord community!
<p align="center">
  <a href="https://discord.gg/EV99bgAFqb">
    <img src="https://img.shields.io/badge/💬_Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Official Discord">
  </a>
</p>

---

## ☕ Support

If you enjoy the **Instant Gratification Collection**, consider fueling future updates!

<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>

> [!NOTE]
> **🇮🇩 Indonesian Users:** SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal/Ko-fi!

---

## 📜 Credits & Modpack Permissions

| Role / Property | Author / Link |
| :--- | :--- |
| **Creator / Author** | **Dasik** (Rifaditya) |
| **Community** | [Official Discord](https://discord.gg/EV99bgAFqb) |
| **Collection** | Instant Gratification |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html) |
| **Source Code** | [GitHub - Rifaditya/Instant-Gratification-level-does-something](https://github.com/Rifaditya/Instant-Gratification-level-does-something) |
| **Issue Tracker** | [GitHub Issues](https://github.com/Rifaditya/Instant-Gratification-level-does-something/issues) |
| **Documentation / Wiki** | [GitHub Wiki](https://github.com/Rifaditya/Instant-Gratification-level-does-something/wiki) |

> [!IMPORTANT]
> **📦 Modpack Permissions & Distribution:**<br>
> You are fully welcome to include this mod in any modpack on any platform! However, the mod file must be downloaded directly through official distribution channels (**Modrinth** or **CurseForge**). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is strictly prohibited.
> <br><br>
> **⚖️ License & Fork Guidelines (No Zero-Change Re-uploads):**<br>
> This project is licensed under the **[Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html)** (Copyleft, Source-on-Request). You are free to request the source code for inspection, learn from it, and build genuine, substantial modifications or community ports—provided your derivative remains licensed under DSRL v1.0 with proper attribution and source availability.<br>
> **However, straight 1:1 re-uploads, clone forks with no meaningful functional changes, or re-publishing identical builds under different project names (e.g. to farm downloads or rewards) are strictly forbidden.**

---

<div align="center">

**Made with ❤️ for the Minecraft community**

*Part of the Instant Gratification Collection*

</div>
