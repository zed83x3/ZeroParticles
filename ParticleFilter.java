package io.github.zeroparticles;

import net.minecraft.client.particle.DripParticle;
import net.minecraft.client.particle.FireworkParticles;
import net.minecraft.client.particle.ItemPickupParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;

/**
 * The few things that must stay in the particle engine. None of them is drawn as a
 * particle: vanilla plays sounds from inside some of them, and the item pickup
 * flight is an animation that happens to use the engine.
 */
public final class ParticleFilter {
    private ParticleFilter() {
    }

    /** Dripstone and honey drips: the chain ends in a particle that plays the drip sound. */
    public static boolean leadsToSound(ParticleOptions options) {
        ParticleType<?> type = options.getType();
        return type == ParticleTypes.DRIPPING_DRIPSTONE_WATER
                || type == ParticleTypes.FALLING_DRIPSTONE_WATER
                || type == ParticleTypes.DRIPPING_DRIPSTONE_LAVA
                || type == ParticleTypes.FALLING_DRIPSTONE_LAVA
                || type == ParticleTypes.DRIPPING_HONEY
                || type == ParticleTypes.FALLING_HONEY;
    }

    public static boolean mayEnterEngine(Particle particle) {
        return particle instanceof FireworkParticles.Starter   // invisible, plays firework sounds
                || particle instanceof DripParticle            // hidden at render time
                || particle instanceof ItemPickupParticle;     // item flying to the player
    }
}
