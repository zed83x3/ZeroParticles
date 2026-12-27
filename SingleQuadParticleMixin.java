package io.github.zeroparticles.mixin;

import io.github.zeroparticles.ParticleSettings;
import net.minecraft.client.particle.SingleQuadParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Render-side guard: hides sprite particles that are still ticking (silent drips). */
@Mixin(SingleQuadParticle.class)
public abstract class SingleQuadParticleMixin {
    @Inject(method = "extract", at = @At("HEAD"), cancellable = true)
    private void zeroparticles$hide(CallbackInfo ci) {
        if (ParticleSettings.isSuppressing()) {
            ci.cancel();
        }
    }
}
