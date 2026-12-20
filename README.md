# CC-Shops

A small addon that lets [CC: Tweaked](https://github.com/cc-tweaked/CC-Tweaked) computers and turtles
talk to the shops from the Simple Shops mod, through the peripheral system and a turtle-only `shop` API.

Targets Minecraft 1.21.1 on NeoForge 21.1.x (Java 21) and CC: Tweaked 1.120.x.

## What it adds

- A `shop` peripheral on every Simple Shops shop (stock, cost, gains, bar, owner, and a `buy_attempt` / `restocked` event).
- A command computer next to a shop also gets the write methods (`setStockItem`, `setCostItem`, and so on).
- A `shop` API on turtles: `buy`, `restock`, `changePrice`, `profit` and `recall`, each with `Up` and `Down` variants.

## Simple Shops dependency

Simple Shops is "All Rights Reserved" and its author has not published a 1.21.1 build, so this repository
contains none of its source or binaries. CC-Shops only needs it at compile time (as a mixin target and
for a few types), and at run time as a separate mod.

```mermaid
flowchart LR
    CC[CC: Tweaked 1.21.1] --> ccshops
    SS[Simple Shops jar, supplied locally] -.compile only.-> ccshops
    ccshops[CC-Shops jar] --> Game
    SS --> Game
    CC --> Game
```

To build, provide a Simple Shops jar built for 1.21.1 yourself, either with
`-Psimpleshops_jar=<path>` or by placing it at `libs/simpleshops.jar` (`libs/` is gitignored):

```sh
./gradlew build -Psimpleshops_jar=/path/to/simpleshops.jar
```

The result is `build/libs/ccshops-<version>.jar`. It contains no Simple Shops classes.

## Licence

MIT, see `LICENSE`.
