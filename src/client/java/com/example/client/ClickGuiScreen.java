package com.example.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 300;
    private static final int PANEL_HEIGHT = 250;
    private static final int PANEL_ALPHA = (int) (255 * 0.7f); // 70% transparence
    private static final int PANEL_COLOR = (PANEL_ALPHA << 24) | 0x000000; // Noir semi-transparent
    private static final int BORDER_COLOR = 0xFFFFFFFF; // Blanc pour la bordure
    private static final int BUTTON_HEIGHT = 30;
    private static final int BUTTON_SPACING = 10;

    private int panelX;
    private int panelY;

    public ClickGuiScreen() {
        super(Text.literal("Click GUI"));
    }

    @Override
    protected void init() {
        super.init();

        // Centrer le panneau sur l'écran
        panelX = (this.width - PANEL_WIDTH) / 2;
        panelY = (this.height - PANEL_HEIGHT) / 2;

        int buttonY = panelY + 40; // Offset pour le titre

        // Bouton Flight
        this.addRenderableWidget(ButtonWidget.builder(
            Text.literal("Flight"),
            button -> onButtonPressed("Flight")
        )
            .position(panelX + 10, buttonY)
            .size(PANEL_WIDTH - 20, BUTTON_HEIGHT)
            .build());

        buttonY += BUTTON_HEIGHT + BUTTON_SPACING;

        // Bouton Fullbright
        this.addRenderableWidget(ButtonWidget.builder(
            Text.literal("Fullbright"),
            button -> onButtonPressed("Fullbright")
        )
            .position(panelX + 10, buttonY)
            .size(PANEL_WIDTH - 20, BUTTON_HEIGHT)
            .build());

        buttonY += BUTTON_HEIGHT + BUTTON_SPACING;

        // Bouton Speed
        this.addRenderableWidget(ButtonWidget.builder(
            Text.literal("Speed"),
            button -> onButtonPressed("Speed")
        )
            .position(panelX + 10, buttonY)
            .size(PANEL_WIDTH - 20, BUTTON_HEIGHT)
            .build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        // Rendre un fond transparent à tout l'écran
        guiGraphics.fill(0, 0, this.width, this.height, 0x00000000);

        // Rendre le panneau du menu
        renderPanel(guiGraphics);

        // Rendre les widgets (boutons)
        super.render(guiGraphics, mouseX, mouseY, tickDelta);
    }

    private void renderPanel(GuiGraphics guiGraphics) {
        // Remplir le panneau avec la couleur semi-transparente
        guiGraphics.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, PANEL_COLOR);

        // Dessiner la bordure fine (1 pixel)
        guiGraphics.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + 1, BORDER_COLOR); // Haut
        guiGraphics.fill(panelX, panelY + PANEL_HEIGHT - 1, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, BORDER_COLOR); // Bas
        guiGraphics.fill(panelX, panelY, panelX + 1, panelY + PANEL_HEIGHT, BORDER_COLOR); // Gauche
        guiGraphics.fill(panelX + PANEL_WIDTH - 1, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, BORDER_COLOR); // Droite

        // Afficher le titre en gras
        String title = "MENU DE COMMANDE";
        int titleX = panelX + (PANEL_WIDTH - this.client.textRenderer.getWidth(title)) / 2;
        int titleY = panelY + 10;
        guiGraphics.drawString(
            this.client.textRenderer,
            title,
            titleX,
            titleY,
            0xFFFFFF,
            true // Gras
        );
    }

    private void onButtonPressed(String moduleName) {
        if (this.client != null && this.client.player != null) {
            // Afficher le message dans le chat
            this.client.player.sendMessage(
                Text.literal("§7[§cClient§7] Toggle §e" + moduleName),
                false
            );
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true; // Fermer le menu en appuyant sur Échap
    }

    @Override
    public boolean isPauseScreen() {
        return false; // Ne pas mettre en pause le jeu
    }
}
