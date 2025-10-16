package com.example;

import com.example.ui.MessageScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class ExampleModClient implements ClientModInitializer {
	private boolean openPressed;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
            long win = client.getWindow().getWindow();
			boolean pressed = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_M) == GLFW.GLFW_PRESS;
			if (pressed && !openPressed) {
				openPressed = true;
				if (Minecraft.getInstance().screen == null) {
					Minecraft.getInstance().setScreen(new MessageScreen());
				}
			} else if (!pressed) {
				openPressed = false;
			}
		});
	}
}