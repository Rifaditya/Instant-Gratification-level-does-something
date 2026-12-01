# 🎫 [BL-LDS-008] Annotate Client Classes (`@Environment(EnvType.CLIENT)`) & Static Mixin Refmap Hygiene

- **Ticket ID**: `[BL-LDS-008]`
- **Category**: `[TECH_DEBT]`
- **Priority**: `[MEDIUM]`
- **Scope**: `MC 26.1.2 (Root), MC 26.2, MC 26.3`
- **Status**: `✅ RESOLVED`
- **Target Repository / Root**: `Instant Gratification Collection/Level Does Something`
- **Discovered By**: Step 0 `code_auditor.py` Baseline Audit (`BL-LDS-006` pipeline)
- **Grilling Status**: `✅ PASSED` (Verified against `ClientPacketListenerMixin.java`, `ClothConfigScreenHelper.java`, `YaclScreenHelper.java`, `level-does-something.mixins.json`, and `v26.3/gradle.properties`)

---

## 🎯 1. Goal & Definition of Done (The 4-Pillar Objective Architecture)

1. **North Star Objective**: Add `@Environment(EnvType.CLIENT)` annotations to client-importing classes outside `client/` (`ClientPacketListenerMixin.java`, `ClothConfigScreenHelper.java`, `YaclScreenHelper.java`), supply static `src/main/resources/level-does-something-refmap.json` (`ERR-20261030-002`), and clean stale `parchment_minecraft_version=26.3-snapshot-6` from `v26.3/gradle.properties` so `code_auditor.py` Suites 2 and 4 pass with `0` CRITICAL findings.
2. **In-Game Experience (Before vs. After)**:
   - *Before*: `code_auditor.py` flags 4 Suite 2 CRITICAL errors per anchor and 1 Suite 4 CRITICAL refmap error per anchor + snapshot warning on `v26.3`.
   - *After*: All client-only classes outside `client/` are annotated `@Environment(EnvType.CLIENT)` and packaged JARs include `level-does-something-refmap.json` (`Suites 1–13` clean).
3. **🚫 Anti-Goals (Off-Limits / Do Not Touch)**:
   - ❌ Do not modify `ClientPacketListenerMixin` sound pitch math.
   - ❌ Do not alter `PlayerMixin` networking or attribute scaling.
   - ❌ Do not migrate `26.1.2` from Cloth Config to YACL.
4. **✅ Definition of Done (Binary Verification Checklist)**:
   - [x] `@Environment(EnvType.CLIENT)` added to `ClientPacketListenerMixin.java` (`26.1.2`, `26.2`, `26.3`), `ClothConfigScreenHelper.java` (`26.1.2`), and `YaclScreenHelper.java` (`26.2`, `26.3`).
   - [x] Static empty-mapping `src/main/resources/level-does-something-refmap.json` added across all 3 anchors (`ERR-20261030-002`), and `parchment_minecraft_version` removed/aligned in `v26.3/gradle.properties`.
   - [x] `code_auditor.py --path "Instant Gratification Collection/Level Does Something"` passes Suites 2 and 4 with `0` CRITICAL findings.

---

## 🔬 2. Architectural Blueprint & Blast Radius

| Surface | Risk | Mitigation |
| :--- | :--- | :--- |
| **Vanilla Contraptions / Entities** | None | Annotation and refmap metadata only |
| **World Saves** | None | Zero NBT/GameRule change |
| **Redstone / Timing** | None | Zero tick logic change |
| **Multiplayer Exploits** | Prevents accidental dedicated-server loading of client screen/listener classes | `@Environment(EnvType.CLIENT)` strips client-only classes on dedicated server |

---

## ✅ 3. Resolution & Verification Receipt (2026-12-02)

- **Resolved Versions**: `1.0.12+A-26.1.2` (`MC 26.1.2`), `1.0.11+26.2` (`MC 26.2`), `1.0.11+26.3` (`MC 26.3`)
- **Gradle Clean Test & Build**:
  - `26.1.2`: `12/12` passed (`LevelAuraDualDeliveryTest` 4, `ModMenuIntegrationTest` 4, `SidednessContractTest` 4)
  - `26.2`: `8/8` passed (`LevelAuraDualDeliveryTest` 4, `SidednessContractTest` 4) via ephemeral `[ERR-20261126-001]` LWJGL init-script
  - `26.3`: `8/8` passed (`LevelAuraDualDeliveryTest` 4, `SidednessContractTest` 4)
- **Audits**: `code_auditor.py` reported `0` CRITICAL across all 3 anchors (Suites 2–4 & 6–13 clean); `--check-profiles` exited `0`; ZIP inspection verified single `level-does-something-refmap.json` (`{"mappings": {}, "data": {}}`) in every built JAR.
- **4-Point JAR Parity (SHA256)**:
  - `1.0.12+A-26.1.2`: `e860278c7c40d5f18586af3e873a839b8ce92fc7f30ad3d99705268843ea55e9` (`664,489` B)
  - `1.0.11+26.2`: `0dd3f3af42cb18e9f407bb38af6f8b3245c50459bd446eef68cea9a107dc839d` (`652,174` B)
  - `1.0.11+26.3`: `23d90c1180680da118b0942bcf93d11e678558bf801ba34cda7a6918b3ad3580` (`651,441` B)
- **Commits**: `c8dd5ca` (`Level Does Something` `origin/main`), `1dc0ddf` (`minecraft-mod-release-hub` `origin/main`)
