package io.github.zeroparticles;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public final class ZeroParticlesClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("zeroparticles");

    @Override
    public void onInitializeClient() {
        try {
            ParticleSettings.load(FabricLoader.getInstance().getConfigDir().resolve("zeroparticles.properties"));
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.warn("Could not read the settings file, particle removal stays ON", e);
        }

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("zeroparticles", "main"));
        KeyMapping toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.zeroparticles.toggle", InputConstants.Type.KEYBOARD, InputConstants.KEY_F8, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                toggle(client);
            }
        });
    }

    private static void toggle(Minecraft client) {
        boolean suppressing = ParticleSettings.toggle();
        if (suppressing && client.level != null) {
            client.particleEngine.clearParticles();
        }
        try {
            ParticleSettings.save();
        } catch (IOException e) {
            LOGGER.warn("Could not save the settings file", e);
        }
        if (client.player != null) {
            client.player.sendOverlayMessage(Component.translatable(
                    suppressing ? "message.zeroparticles.on" : "message.zeroparticles.off"));
        }
    }
}
