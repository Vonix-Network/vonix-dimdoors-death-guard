# Vonix DimensionalDoors Death Guard

A server-side companion patch for **DimensionalDoors 6.2.2** on Minecraft 1.21.1 / NeoForge.

## What it fixes

DimensionalDoors 6.2.2's death-to-Limbo route can call its teleport utility
(`org.dimdev.dimdoors.api.util.TeleportUtil`) with a null entity during a body-replacement
death chain. The teleport utility expects a live entity and the null call crashes the server.
This companion skips only those null-entity teleport calls. Death-to-Limbo stays enabled and
normal entity teleports are untouched.

## How the fix works

`TeleportUtilMixin` injects at the head of `TeleportUtil.teleport` and `TeleportUtil.teleportRandom`
and returns `null` immediately when the supplied entity is `null`. No other teleport path is
changed and no Boogaloo configuration is disabled.

## Compatibility

| | |
| --- | --- |
| Mod id | `vonixdimdoorsdeathguard` |
| Version | 0.1.0 |
| Artifact | `vonix_dimdoors_death_guard-0.1.0.jar` |
| Minecraft | 1.21.1 |
| Loader | NeoForge 21.1.x |
| Host mod | DimensionalDoors 6.2.2 (required, never bundled) |
| Side | Server-side only — clients do not install it |

## Download

- **GitHub release:** https://github.com/Vonix-Network/vonix-dimdoors-death-guard/releases/tag/v0.1.0
- **Artifact:** `vonix_dimdoors_death_guard-0.1.0.jar`
- **SHA-256:** `4add7a9f3e380b5e683caec388cc7232bc080d7a059c9a99f93695a4131423f9`

Source code, full details and checksums are on the GitHub release page.

## Deployed

Already running on the **Integrated Boogaloo** server (server-side only).

## Install

1. Keep DimensionalDoors 6.2.2 installed; do not edit or replace its jar.
2. Drop `vonix_dimdoors_death_guard-0.1.0.jar` in the server's `mods/` folder.
3. Restart the server. Clients do not need the jar.

## Build

```bash
./gradlew build --no-daemon
```

The primary artifact is `build/libs/vonix_dimdoors_death_guard-0.1.0.jar`.
