# BedWars Cosmetics Expansion Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Expand the local BedWars cosmetics system to include every reference option from `mush-kibe` at commit `1d224d3ad60124c12f7d0c85eb9a3629334311e1`, adapted to this project's Bukkit 1.8 code.

**Architecture:** Keep the current `BedCosmetic`, `BedMember`, menu, and `BedCollectible` model. Port new items and animations into the existing categories and event hooks, add an aura category and a safe recurring visual handler, and use the local arena ending phase for victory scenes.

**Tech Stack:** Java, Gradle, Bukkit/Spigot 1.8 (`v1_8_R3`), existing local particle/entity/scheduler helpers.

**Spec:** `docs/superpowers/specs/2026-11-15-bedwars-cosmetics-expansion-design.md`

## Global Constraints

- Preserve current cosmetic IDs so existing BedWars metadata continues to resolve.
- Keep all implementation compatible with the current Bukkit/Spigot 1.8 runtime.
- Use the existing local entitlement rules; do not add a credits system or database migration.
- Do not replace the local framework with the upstream framework.
- Keep current gameplay rules and non-cosmetic menus unchanged.
- Preserve current cosmetics while adding all options present in the pinned reference commit.

## Review Focus

- **Existing saved selections:** old metadata keys must still resolve to the same cosmetics.
- **Catalogs larger than one page:** every option must remain selectable and selected-state indicators must track across pages.
- **Missing or unowned selection:** menu rendering must handle absent IDs and selection must continue to respect current permissions.
- **Arena phase changes:** victory effects must run once in `ENDING`, and the existing random-firework fallback must remain when no victory cosmetic is selected.
- **Leaving players and worlds:** scheduled effects and spawned entities must stop or be removed when a scene ends, an arena resets, or a player/world is no longer valid.

---

### Task 1: Expand the cosmetic catalog and selectors

**Files:**
- Modify: `core/src/main/java/com/minecraft/core/member/list/bedwars/objects/metadata/objects/cosmetic/BedCosmetic.java`
- Modify: `core-bukkit/src/main/java/com/minecraft/core/bukkit/menu/server/arcade/mode/bedwars/cosmetic/BedCosmeticsMenu.java`
- Modify: `core-bukkit/src/main/java/com/minecraft/core/bukkit/menu/server/arcade/mode/bedwars/cosmetic/BedCosmeticSelectMenu.java`

**Interfaces:**
- Consumes: existing `BedMember.getCosmetic(Category)` and `setCosmetic(Category, BedCosmetic)`.
- Produces: categories and definitions for victory, aura, wood, kill messages, and trails; a paged selector that can display every definition.

- [x] Add reference options to existing categories while retaining every existing enum key; add `Category.AURA` and its reference options.
- [x] Add the aura category to `BedCosmeticsMenu` without moving or removing current categories.
- [x] Replace the fixed 13-item loop in `BedCosmeticSelectMenu` with the existing `Menu.buildPageItems` pattern used by `CollectibleMenu`; preserve ownership, selected marker, and return button behavior on every page.
- [x] Inspect enum IDs and current metadata lookup to confirm old IDs are unchanged and aura selections use the existing category-key persistence.

### Task 2: Port the full bed-destruction catalog

**Files:**
- Create or modify: `core/src/main/java/com/minecraft/core/member/list/bedwars/objects/metadata/objects/collectible/objects/list/bed/`
- Use: `core/src/main/java/com/minecraft/core/member/list/bedwars/objects/metadata/objects/collectible/objects/effect/BedFx.java`
- Integration point: `bedwars/src/main/java/com/minecraft/arcade/bedwars/listener/ArcadeListener.java#onPlayerBedBreak`

**Interfaces:**
- Consumes: `BedDestroyCollectible.execute(Location)` and existing bed-break trigger.
- Produces: one local collectible/animation for each bed-destruction option in the pinned reference, reusing equivalent local entries without duplicating IDs.

- [x] Compare reference bed-destruction IDs with local collectible names; record exact reuse mappings in code comments or the plan checklist.
- [x] Add missing collectible definitions with local 1.8 icons, names, permissions, and animation classes; use packet particles and `BedFx` helpers where possible.
- [x] Keep selection, random selection, and fallback to `Nenhuma` on the existing `onPlayerBedBreak` path; do not alter bed destruction rules or messages.
- [x] Inspect every new class to confirm its animation ends and removes any spawned entities.

### Task 3: Port final-kill effects

**Files:**
- Create or modify: `core/src/main/java/com/minecraft/core/member/list/bedwars/objects/metadata/objects/collectible/objects/list/kill/`
- Use: `core/src/main/java/com/minecraft/core/member/list/bedwars/objects/metadata/objects/collectible/objects/effect/BedFx.java`
- Integration point: `bedwars/src/main/java/com/minecraft/arcade/bedwars/arcade/Arcade.java#playFinalKillEffect`

**Interfaces:**
- Consumes: `FinalKillCollectible.execute(Location, String)` and existing final-kill trigger.
- Produces: local versions of every final-kill option in the pinned reference, preserving current collectible IDs.

- [x] Compare reference final-kill IDs with existing `FinalKillCollectible` implementations and map equivalent effects.
- [x] Add all missing options using the victim's final-kill location and name, with the existing collectible access rules.
- [x] Keep the trigger restricted to final kills and preserve current random/default selection behavior.
- [x] Inspect spawned entities/tasks for cleanup when their animation completes or the arena resets.

### Task 4: Complete victory cosmetics

**Files:**
- Modify: `bedwars/src/main/java/com/minecraft/arcade/bedwars/arcade/arena/context/phase/ArenaPhaseExecutor.java`
- Modify if needed: `bedwars/src/main/java/com/minecraft/arcade/bedwars/arcade/arena/Arena.java`
- Add local victory animation definitions in the BedWars cosmetic implementation package.

**Interfaces:**
- Consumes: `BedCosmetic.Category.VICTORY`, arena winner, and `RoomPhase.ENDING`.
- Produces: one selected winner effect triggered once at the start of `ENDING`, with arena players/spectators as viewers.

- [x] Use the existing `Arena.setPhase` transition hook (which calls `ArenaPhaseExecutor.execute` only when the phase changes) to read each winning player's selection and play the corresponding animation once, before arena reset; do not add a second repeating task or static one-shot registry.
- [x] When a winner has a selected effect, use it in place of the current random-firework fallback; keep the current fallback when no effect is selected.
- [x] Use the winning player(s) as scene actors and players/spectators still in the arena as viewers; clear scene resources on reset.
- [x] Inspect no-winner and player-disconnect paths to ensure they do not attempt to render a winner scene.

### Task 5: Add aura rendering and lifecycle

**Files:**
- Create: `bedwars/src/main/java/com/minecraft/arcade/bedwars/listener/BedAuraListener.java` (or an existing listener if its cadence is a better fit)
- Modify if needed: `bedwars/src/main/java/com/minecraft/arcade/bedwars/BedWars.java`
- Use: `BedCosmetic.Category.AURA` and local particle helpers.

**Interfaces:**
- Consumes: selected aura from `BedMember` and alive players in BedWars arenas.
- Produces: bounded periodic aura particles for the selected cosmetic, active only while the player is online and in a valid match.

- [x] Add a recurring handler with a bounded interval (at least 5 ticks) that visits only online BedWars users with an aura selected.
- [x] Emit the configured aura using the local 1.8 particle API and range; skip missing players, worlds, or cosmetic IDs safely.
- [x] Ensure scheduler/listener shutdown follows the plugin lifecycle and does not leave per-player tasks or entities after leaving a match.
- [x] Inspect that aura effects are cosmetic only and do not modify match state or damage players.

### Task 6: Complete category gameplay integrations

**Files:**
- Modify: `bedwars/src/main/java/com/minecraft/arcade/bedwars/listener/ItemListener.java`
- Modify: `bedwars/src/main/java/com/minecraft/arcade/bedwars/menu/shop/ShopMenu.java`
- Modify: `bedwars/src/main/java/com/minecraft/arcade/bedwars/arcade/Arcade.java`

**Interfaces:**
- Consumes: definitions from Task 1 and existing gameplay reads for `TRAIL`, `WOOD`, and `KILL_MESSAGE`.
- Produces: every reference option applied at the existing projectile, shop item, and kill-message hooks.

- [x] Expand projectile-trail definitions and keep trail dispatch on the current projectile launch path.
- [x] Add reference wood/plank/log variants and map each to the correct 1.8 material/data pair in shop delivery.
- [x] Add reference kill-message variants and keep formatting, final-kill markers, and victim/killer names intact.
- [x] Inspect each integration path to verify missing selections fall back to current defaults and cosmetic changes do not affect game rules.

### Task 7: Compile affected modules

**Files:**
- No source changes unless compilation reveals an issue in a task above.

**Interfaces:**
- Consumes: completed Tasks 1–6.
- Produces: compilation result for all affected production modules.

- [x] Compile from `D:\dunk-src` with the installed JDK 21: `:core:compileJava :core-bukkit:compileJava :bedwars:compileJava`.
- [x] Resolve compile failures in the owning task and repeat the same compile command until it succeeds.
- [x] Report the compile result and any remaining behavior that requires a live Minecraft server to verify.

