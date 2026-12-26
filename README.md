# LazySave

**LazySave** is an experimental Minecraft mod for **NeoForge 1.21.1**.

The project explores a different approach to world storage:

- Chunks that have never changed should not need to be written to disk.
- Unchanged chunks can be generated again when the world loads.
- Chunks that changed, or that have been visited by a player, should be persisted.

A correct implementation must account for more than direct player edits. Block and fluid ticks, crop growth, block entities, scheduled updates, entities, and other world simulation changes can all affect whether a chunk is safe to regenerate. Preventing data loss is the primary requirement.

## Development

- Minecraft: 1.21.1
- Mod loader: NeoForge
- Java: 21
- Build system: Gradle

Build the project with:

```bash
gradle build
```

The built mod jar will be placed in `build/libs/`.

## Status

Early project scaffold. The chunk persistence and regeneration system has **not** been implemented yet. Do not use this build for important worlds.
