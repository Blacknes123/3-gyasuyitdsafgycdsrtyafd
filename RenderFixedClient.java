package com.renderfixed;

import com.renderfixed.config.RenderFixedConfig;
import com.renderfixed.swap.SpearSwapController;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RenderFixedClient implements ClientModInitializer {
	public static final String MOD_ID = "renderfixed";
	public static final String MOD_NAME = "RenderFixed";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static RenderFixedConfig config;
	private static KeyBinding spearSwapKeyBinding;
	private static SpearSwapController spearSwapController;

	@Override
	public void onInitializeClient() {
		config = RenderFixedConfig.load();

		spearSwapKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.renderfixed.spear_swap",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_B,
				"category.renderfixed.main"
		));

		spearSwapController = new SpearSwapController(config);

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (spearSwapKeyBinding.wasPressed()) {
				spearSwapController.executeInstantSwap(client);
			}
		});

		LOGGER.info("{} initialized (client-side) with Mod Menu integration.", MOD_NAME);
	}

	public static RenderFixedConfig getConfig() {
		if (config == null) {
			config = RenderFixedConfig.load();
		}
		return config;
	}

	public static KeyBinding getSpearSwapKeyBinding() {
		return spearSwapKeyBinding;
	}
}
