package com.renderfixed.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.renderfixed.RenderFixedClient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class RenderFixedConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path CONFIG_PATH = FabricLoader.getInstance()
			.getConfigDir()
			.resolve("renderfixed.json");

	public boolean enabled = true;
	public boolean swingHand = true;
	public boolean resetAttackCooldown = true;

	public static RenderFixedConfig load() {
		if (!Files.exists(CONFIG_PATH)) {
			RenderFixedConfig config = new RenderFixedConfig();
			config.save();
			return config;
		}

		try (Reader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
			RenderFixedConfig loaded = GSON.fromJson(reader, RenderFixedConfig.class);
			return loaded != null ? loaded : new RenderFixedConfig();
		} catch (IOException e) {
			RenderFixedClient.LOGGER.error("Failed to read RenderFixed config, using defaults.", e);
			return new RenderFixedConfig();
		}
	}

	public void save() {
		try {
			Files.createDirectories(CONFIG_PATH.getParent());
			try (Writer writer = Files.newBufferedWriter(CONFIG_PATH, StandardCharsets.UTF_8)) {
				GSON.toJson(this, writer);
			}
		} catch (IOException e) {
			RenderFixedClient.LOGGER.error("Failed to write RenderFixed config.", e);
		}
	}
}
