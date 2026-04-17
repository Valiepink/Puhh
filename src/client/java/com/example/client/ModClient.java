package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModClient implements ClientModInitializer {
    // KeyBinding pour ouvrir le menu
    public static KeyBinding MENU_KEY;

    @Override
    public void onInitializeClient() {
        // Enregistrer la touche 'Y' pour ouvrir le menu
        MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.modid.open_menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_Y,
            "category.modid.general"
        ));

        // Enregistrer le rendu HUD
        HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
            HudOverlay.render(guiGraphics, tickDelta);
        });

        // Enregistrer l'événement de tick client pour gérer le KeyBinding
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (MENU_KEY.wasPressed()) {
                if (client.currentScreen == null) {
                    MinecraftClient.getInstance().setScreen(new ClickGuiScreen());
                }
            }
        });
    }
}
