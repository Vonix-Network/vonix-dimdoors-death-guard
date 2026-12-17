# Vonix DimensionalDoors Death Guard 0.1.0

Server-side companion fix for DimensionalDoors 6.2.2 on Minecraft 1.21.1 / NeoForge.

## Fixed

- Server crash when DimensionalDoors 6.2.2's death-to-Limbo body-replacement death chain calls `TeleportUtil.teleport` / `TeleportUtil.teleportRandom` with a null entity. The guard skips only null-entity teleport calls; death-to-Limbo remains enabled and normal teleports are unchanged.

## How it works

`TeleportUtilMixin` injects at the head of both teleport utility methods and returns early when the entity argument is null.

## Requirements

- Minecraft 1.21.1, NeoForge 21.1.x, Java 21
- DimensionalDoors 6.2.2
- Server-side only; clients do not need it

## Deployed

Live on **Integrated Boogaloo** since 2026-12-14.

## Artifact

`vonix_dimdoors_death_guard-0.1.0.jar`

SHA-256: `4add7a9f3e380b5e683caec388cc7232bc080d7a059c9a99f93695a4131423f9`
