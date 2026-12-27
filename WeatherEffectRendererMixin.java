package io.github.zeroparticles.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.zeroparticles.ParticleSettings;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Removes falling rain and snow. Rain sound and sky darkening are untouched. */
@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherEffectRendererMixin {
    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void zeroparticles$clearPrecipitation(CallbackInfo ci, @Local(argsOnly = true) WeatherRenderState state) {
        if (ParticleSettings.isSuppressing()) {
            state.rainColumns.clear();
            state.snowColumns.clear();
        }
    }
}
