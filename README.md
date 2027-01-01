# NetherPortalsPlus

A lightweight Paper plugin focused on reliable travel between the Overworld and the Nether.

## Features

- Tunes the portal search and portal creation radii for player travel.
- Applies the same search/creation settings to non-player entities.
- Configurable post-travel portal cooldown (zero by default).
- Only affects travel between worlds whose environments are NORMAL and NETHER.
- No client mod or resource pack required.

## Compatibility

- Paper 1.21.11
- Java 21
- No runtime dependencies

## Build

Requires JDK 21 and Gradle 8.10.2 or newer:

```bash
gradle build
```

The plugin JAR is generated in `build/libs/`.

## Configuration

The generated `config.yml` contains:

- `portal-search-radius`: radius used to find an existing destination portal.
- `portal-creation-radius`: radius used when looking for a safe location to create a portal.
- `allow-portal-creation`: whether the server may create a destination portal.
- `post-travel-cooldown-ticks`: cooldown applied after arriving in the other dimension.

## Important limitation

This plugin improves server-side portal handling. The dimension transition/loading effect and true see-through portal rendering are controlled by the Minecraft client and cannot be removed or recreated by a server plugin alone.
