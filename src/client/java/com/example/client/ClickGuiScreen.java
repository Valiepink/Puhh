package com.example.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 280;
    private static final int PANEL_HEIGHT = 190;
    private static final int PANEL_ALPHA = (int) (255 * 0.7f);
    private static final int PANEL_COLOR = (PANEL_ALPHA << 24) | 0x000000;
    private static final int BORDER_COLOR = 0xFFFFFFFF;
    private static final int BUTTON_HEIGHT = 24;
    private static final int BUTTON_SPACING = 10;

    private int panelX;
    private int panelY;

    public ClickGuiScreen() {
        super(Text.literal("MENU DE COMMANDE").styled(style -> style.withBold(true)));
    }

    @Override
    protected void init() {
        panelX = (width - PANEL_WIDTH) / 2;
        panelY = (height - PANEL_HEIGHT) / 2;

        int buttonX = panelX + 20;
        int buttonY = panelY + 50;
        int buttonWidth = PANEL_WIDTH - 40;

        addDrawableChild(ButtonWidget.builder(Text.literal("Flight"), button -> onButtonPressed("Flight"))
                .position(buttonX, buttonY)
                .size(buttonWidth, BUTTON_HEIGHT)
                .build());

        buttonY += BUTTON_HEIGHT + BUTTON_SPACING;

        addDrawableChild(ButtonWidget.builder(Text.literal("Fullbright"), button -> onButtonPressed("Fullbright"))
                .position(buttonX, buttonY)
                .size(buttonWidth, BUTTON_HEIGHT)
                .build());

        buttonY += BUTTON_HEIGHT + BUTTON_SPACING;

        addDrawableChild(ButtonWidget.builder(Text.literal("Speed"), button -> onButtonPressed("Speed"))
                .position(buttonX, buttonY)
                .size(buttonWidth, BUTTON_HEIGHT)
                .build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float tickDelta) {
        renderBackground(context);
        renderPanel(context);
        super.render(context, mouseX, mouseY, tickDelta);
    }

    private void renderPanel(DrawContext context) {
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, PANEL_COLOR);
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + 1, BORDER_COLOR);
        context.fill(panelX, panelY + PANEL_HEIGHT - 1, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, BORDER_COLOR);
        context.fill(panelX, panelY, panelX + 1, panelY + PANEL_HEIGHT, BORDER_COLOR);
        context.fill(panelX + PANEL_WIDTH - 1, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, BORDER_COLOR);

        Text titleText = getTitle();
        int titleWidth = client.textRenderer.getWidth(titleText);
        context.drawText(client.textRenderer, titleText, panelX + (PANEL_WIDTH - titleWidth) / 2, panelY + 12, 0xFFFFFF, true);
    }

    private void onButtonPressed(String moduleName) {
        if (client != null && client.player != null) {
            client.player.sendMessage(Text.literal("[Client] Toggle " + moduleName), false);
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
