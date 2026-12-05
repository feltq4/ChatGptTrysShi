# PocketBoost
Client-only Fabric helper for Minecraft Java 26.2, intended for low-end devices and Android launchers such as PojavLauncher.

## Implemented
- Client-only initialization and tick callback.
- Samples 100 client ticks at a time.
- When the estimated client tick rate remains below 35 ticks/second, attempts to set particles to MINIMAL.
- When it recovers above 48 ticks/second, attempts to restore the particle setting captured before the change.
- Uses reflective option lookup to avoid depending on a particular mapped accessor name.

## Limitations
This is an initial lightweight implementation, not the full feature-rich concept. The rate estimate is based on client tick timing, **not true rendered FPS**. It does not yet include a settings GUI, Mod Menu integration, touch controls, configurable thresholds, render-distance/entity optimizations, or saved configuration. The runtime option lookup and Pojav compatibility must be tested on an actual 26.2 client; if the lookup is unavailable it safely does nothing.

## Build
Requires Java 25 and Gradle 9.5.1. Run `gradle build`. The mod JAR is in `build/libs/`.
