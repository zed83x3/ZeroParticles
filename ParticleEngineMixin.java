package io.github.zeroparticles.mixin;

import io.github.zeroparticles.ParticleFilter;
import io.github.zeroparticles.ParticleSettings;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The single gate into the engine, including other mods' particles. createParticle
 * is left alone on purpose: firework code uses its return value without a null check.
 */
@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$rejectParticle(Particle particle, CallbackInfo ci) {
        if (ParticleSettings.isSuppressing() && !ParticleFilter.mayEnterEngine(particle)) {
            ci.cancel();
        }
    }

    // Both overloads: the emitters behind critical hits, enchanted hits and totems.
    @Inject(method = "createTrackingEmitter", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$skipEmitter(CallbackInfo ci) {
        if (ParticleSettings.isSuppressing()) {
            ci.cancel();
        }
    }
}
