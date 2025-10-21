package net.orekhov.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.orekhov.network.NetworkHandler;

/**
 * GUI screen for sending messages to the server.
 * Opened by pressing 'M' key in-game.
 * 
 * @author MessageSender Mod
 * @version 1.0.0
 * @since 1.21.8
 */
public class MessageScreen extends Screen {
    /** Text input field for message content (max 256 characters) */
    private EditBox textField;
    /** Send button to submit the message */
    private Button sendButton;

    /**
     * Creates a new message screen.
     */
    public MessageScreen() {
        super(Component.literal("Send Message"));
    }

    /**
     * Initializes the screen components and layout.
     * Creates text field and send button in the center of the screen.
     */
    @Override
    protected void init() {
        super.init();
        
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.textField = new EditBox(this.font, centerX - 100, centerY - 20, 200, 20, Component.literal("Message"));
        this.textField.setMaxLength(256);
        this.addRenderableWidget(this.textField);

        this.sendButton = Button.builder(Component.literal("Send"), button -> {
            String text = this.textField.getValue().trim();
            if (!text.isEmpty()) {
                NetworkHandler.sendMessage(text);
                this.onClose();
            }
        }).bounds(centerX - 50, centerY + 10, 100, 20).build();
        
        this.addRenderableWidget(this.sendButton);
        this.setInitialFocus(this.textField);
    }

    /**
     * Renders the screen and its components.
     * 
     * @param guiGraphics the graphics context
     * @param mouseX mouse X position
     * @param mouseY mouse Y position
     * @param partialTick partial tick time
     */
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 50, 0xFFFFFF);
    }

    /**
     * Determines if the game should be paused when this screen is open.
     * 
     * @return false - game continues running
     */
    @Override
    public boolean isPauseScreen() {
        return false;
    }
}