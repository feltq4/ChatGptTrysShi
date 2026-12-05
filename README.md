# PocketBoost
Client-only Fabric helper for Minecraft Java 26.2, intended for low-end devices and Android launchers such as PojavLauncher.

## Current implementation
- Client-only initialization and tick callback.
- Samples 100 client ticks at a time.
- If the estimated client tick rate stays below 17 ticks/second, attempts to set particles to MINIMAL.
- If it recovers above 19 ticks/second, attempts to restore the particle setting captured before the change.
- Uses reflective option lookup so a mapped accessor rename does not prevent compilation.

## Important limitations
This is an initial lightweight implementation, **not the full feature-rich concept**. The rate estimate is based on client tick timing, not rendered FPS. Particle reduction may reduce rendering work, but it cannot guarantee a higher FPS. It does not yet include a settings GUI, Mod Menu integration, touch controls, configurable thresholds, render-distance/entity optimizations, or saved configuration.

The runtime option lookup and Pojav compatibility have not yet been verified in-game. The JAR has not been confirmed to compile yet; check the GitHub Actions build before installing it.

## Build
Requires Java 25 and Gradle 9.5.1. Run `gradle build`. The JAR is in `build/libs/`.
