package com.renderfixed.compat;

import com.renderfixed.RenderFixedClient;
import com.renderfixed.gui.RenderFixedConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public final class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parent -> new RenderFixedConfigScreen(parent, RenderFixedClient.getConfig());
	}
}
