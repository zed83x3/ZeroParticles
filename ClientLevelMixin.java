package io.github.zeroparticles.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.zeroparticles.ParticleFilter;
import io.github.zeroparticles.ParticleSettings;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Stops particles before they are created. Sounds in the calling code still run. */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    // Every addParticle call ends here: blocks, mobs, weather splashes, server packets, /particle.
    @Inject(method = "doAddParticle", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$skipParticle(CallbackInfo ci, @Local(argsOnly = true) ParticleOptions options) {
        if (ParticleSettings.isSuppressing() && !ParticleFilter.leadsToSound(options)) {
            ci.cancel();
        }
    }

    @Inject(method = "addDestroyBlockEffect", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$skipBreakParticles(CallbackInfo ci) {
        if (ParticleSettings.isSuppressing()) {
            ci.cancel();
        }
    }

    // Only the particle half of the mining effect; the hit sound is a separate method.
    @Inject(method = "addBreakingParticles", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$skipMiningParticles(CallbackInfo ci) {
        if (ParticleSettings.isSuppressing()) {
            ci.cancel();
        }
    }
}
