package com.example.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.render.RenderLayer;

public class HudOverlay {
    private static final String HUD_TEXT = "Client Premium | 1.20.1";
    private static final int TEXT_COLOR = 0xFFFFFF; // Blanc pur
    private static final int SHADOW_COLOR = 0x000000; // Noir pour l'ombre

    public static void render(GuiGraphics guiGraphics, float tickDelta) {
        // Position : coin supérieur gauche (10, 10)
        int x = 10;
        int y = 10;

        // Afficher l'ombre portée (décalage de 1 pixel)
        guiGraphics.drawString(
            net.minecraft.client.MinecraftClient.getInstance().textRenderer,
            HUD_TEXT,
            x + 1,
            y + 1,
            SHADOW_COLOR,
            false
        );

        // Afficher le texte principal en blanc
        guiGraphics.drawString(
            net.minecraft.client.MinecraftClient.getInstance().textRenderer,
            HUD_TEXT,
            x,
            y,
            TEXT_COLOR,
            false
        );
    }
}
