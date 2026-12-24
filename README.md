
# Trailblazer

![](https://github.com/pcal43/trailblazer/blob/main/etc/trailblazer-movie.gif?raw=true)


Trailblazer is a mod for Minecraft 1.20.4 that changes blocks as players and mobs walk on them. It supports Fabric and NeoForge. Install the jar for your loader on the server, or in your client for singleplayer. The Fabric jar requires Fabric API.

By default, the mod enables two trailblazing effects:

* **Dirt Trails.**  As players and zombies walk on grass blocks, the grass will change to dirt and then to paths...*unless* you're going barefoot or wearing boots enchanted with Feather Falling.

* **Firewalker Boots.**  If you're wearing Netherite Boots enchanted with Fire Protection and Frost Walker, Lava blocks will change to cobblestone as you walk on them.

## Features
* Does NOT add any new blocks to your world.
* Does NOT have to be installed on the client
* Fully customizable.  Change the default effects or create your own.
* Mobs and players can leave trails
* Trails can be enabled or disabled depending on boots/enchants being worn
* Change any block to any other block
* Can work with boots and enchants from any other mod.

## Customization

To configure the mod, follow the instructions in the default config file:

[Default configuration](common/src/main/resources/trailblazer-default.json5)


## Building

Install a Java 17 JDK. The project selects it for the Gradle daemon even if your shell defaults to a newer Java version. Install a Java 21 JDK as well for NeoForge's build tools. Both mods target Java 17.

Run `just run-fabric` to launch the Fabric development client, or `just jar` to build both loader jars. The jars are written to `fabric/build/libs` and `neoforge/build/libs`.

## Legal

This mod is published under the [MIT License](LICENSE).

You're free to include this mod in your modpack provided you attribute it to pcal.net.


## Acknowledgements
Video by wormstweaker

## Questions?

If you have questions about this mod, please join the Discord server:

[https://discord.pcal.net](https://discord.pcal.net)

Comments have been disabled and I will **not** reply to private messages on Curseforge.
