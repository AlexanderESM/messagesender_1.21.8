package net.orekhov;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.orekhov.gui.MessageScreen;
import org.lwjgl.glfw.GLFW;

public class MessageSenderClient implements ClientModInitializer {
	private static KeyMapping openGuiKey;

	@Override
	public void onInitializeClient() {
		openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
			"key.messagesender.open_gui",
			GLFW.GLFW_KEY_M,
			"category.messagesender.general"
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openGuiKey.consumeClick()) {
				Minecraft.getInstance().setScreen(new MessageScreen());
			}
		});
	}
}