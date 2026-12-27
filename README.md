# ZeroParticles

Client-side Fabric mod for Minecraft Java 26.3 that removes particle effects.

**Status: not yet compiled or tested in game.** It was written without access to the Minecraft or Fabric files. Java syntax, config files and the settings save/load code were checked. The Minecraft class and method names come from 26.3 porting notes and other mods' reports, not from the game jar. Treat it as untested until it builds and passes the checklist below.

## Requirements
- Minecraft Java 26.3
- Fabric Loader 0.19.5 or newer
- Fabric API for 26.3 (built against 0.170.0+26.3)
- Java 25

## Build the jar
On your computer: install JDK 25 and Gradle 9.6.0, then run `gradle build` in this folder. The mod is `build/libs/zeroparticles-1.0.0.jar`. The first build downloads Minecraft and takes a while.

Or on GitHub, with nothing installed: put the contents of this folder in the root of a new repository, including the hidden `.github` folder. Open Actions, run "build", and download the `zeroparticles-jar` artifact.

If the build fails, or the game crashes naming a `zeroparticles` mixin, send me the full error.

## Install
1. Install Fabric Loader for Minecraft 26.3.
2. Put Fabric API and `zeroparticles-1.0.0.jar` in your `mods` folder.
3. Start the game.

## Use
Press **F8** to toggle (rebind it under Options > Controls). The default is ON, the choice is saved in `config/zeroparticles.properties`, and no restart is needed. Particles already on screen are cleared when you switch ON.

## How it works
- `ClientLevel`: stops `addParticle` calls, block break and mining particles before anything is created.
- `ParticleEngine`: rejects anything else added to the engine (including other mods) and the critical hit and totem emitters.
- `SingleQuadParticle`: does not draw sprite particles that are still running.
- `WeatherEffectRenderer`: removes falling rain and snow. Rain splashes are covered by the first hook.

It is type-independent, so every vanilla particle type is covered without a list.

## Deliberately kept
- Firework, dripstone and honey drip **sounds**. Vanilla plays them from inside particles, so those particles run but are never drawn.
- The item (and XP orb) pickup flight. It is an animation that uses the particle engine, not a particle type.

## Not affected (not particles)
Block crack overlay, beacon beams, lightning, dragon death rays, totem item animation, fire, water and portal screen overlays, sky, clouds and fog.

## Compatibility and limitations
- Sodium and other rendering mods: not tested. The hooks are small injections with no overwrites, so conflicts are not expected.
- Mods that draw effects with their own renderer, outside `ParticleEngine`, are not affected.
- Mods that play sounds from inside their own particles will lose those sounds while ON.
- Mods that replace vanilla weather rendering may still show rain or snow.
- Built for 26.3 only, not 26.4.

## Test checklist
With the mod ON, then OFF (particles should return):

- [ ] Game starts and a world loads without mixin errors
- [ ] Place, mine and break blocks: no particles, hit and break sounds still play
- [ ] Overworld: `/weather thunder` (no rain, splashes or smoke; rain sound plays), snowy biome
- [ ] Nether: portal, ambient ash and spores, lava
- [ ] End: end rods, portal, dragon breath
- [ ] Mobs, villagers, breeding, critical hits, enchanted hits, elder guardian
- [ ] Potions, status effects, splash potions, XP
- [ ] TNT and creeper explosions
- [ ] Fireworks: no sparks or flash, bang and twinkle sounds play
- [ ] Dripstone and beehive honey: no drips, drip sounds play
- [ ] Water, bubbles, sculk, redstone, torches, campfires
- [ ] `/particle minecraft:heart ~ ~1 ~ 1 1 1 0 50 force`
- [ ] F8 shows the message; the choice survives a restart
- [ ] Repeat a few of these with Sodium installed
