package dev.totallylegit.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class TotallyLegitClient implements ClientModInitializer {
    private boolean gWasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(MinecraftClient client) {
        if (client.getWindow() == null) return;

        boolean gDown = GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_G)
                == GLFW.GLFW_PRESS;

        if (gDown && !gWasDown && client.currentScreen == null) {
            client.setScreen(new TotallyLegitScreen());
        }

        gWasDown = gDown;
    }
}
