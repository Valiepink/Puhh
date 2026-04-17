package com.example.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class HudOverlay {
    private static final String HUD_TEXT = "Client Premium | 1.20.1";
    private static final int TEXT_COLOR = 0xFFFFFF;
    private static final int SHADOW_COLOR = 0x000000;

    public static void render(DrawContext context, float tickDelta) {
        int x = 10;
        int y = 10;
        MinecraftClient client = MinecraftClient.getInstance();

        context.drawText(client.textRenderer, Text.literal(HUD_TEXT), x + 1, y + 1, SHADOW_COLOR, false);
        context.drawText(client.textRenderer, Text.literal(HUD_TEXT), x, y, TEXT_COLOR, false);
    }
}
