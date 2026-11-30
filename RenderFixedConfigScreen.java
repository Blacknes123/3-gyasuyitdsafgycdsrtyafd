package com.renderfixed.gui;

import com.renderfixed.config.RenderFixedConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public final class RenderFixedConfigScreen extends Screen {
	private final Screen parent;
	private final RenderFixedConfig config;

	public RenderFixedConfigScreen(Screen parent, RenderFixedConfig config) {
		super(Text.translatable("screen.renderfixed.config.title"));
		this.parent = parent;
		this.config = config;
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int startY = this.height / 4;
		int buttonWidth = 220;
		int buttonHeight = 20;
		int spacing = 26;

		this.addDrawableChild(ButtonWidget.builder(getEnabledText(), button -> {
			config.enabled = !config.enabled;
			button.setMessage(getEnabledText());
		}).dimensions(centerX - buttonWidth / 2, startY, buttonWidth, buttonHeight).build());

		this.addDrawableChild(ButtonWidget.builder(getSwingHandText(), button -> {
			config.swingHand = !config.swingHand;
			button.setMessage(getSwingHandText());
		}).dimensions(centerX - buttonWidth / 2, startY + spacing, buttonWidth, buttonHeight).build());

		this.addDrawableChild(ButtonWidget.builder(getResetCooldownText(), button -> {
			config.resetAttackCooldown = !config.resetAttackCooldown;
			button.setMessage(getResetCooldownText());
		}).dimensions(centerX - buttonWidth / 2, startY + spacing * 2, buttonWidth, buttonHeight).build());

		this.addDrawableChild(ButtonWidget.builder(ScreenTexts.DONE, button -> close())
				.dimensions(centerX - buttonWidth / 2, startY + spacing * 3 + 10, buttonWidth, buttonHeight)
				.build());
	}

	@Override
	public void close() {
		config.save();
		if (this.client != null) {
			this.client.setScreen(this.parent);
		}
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);
	}

	private Text getEnabledText() {
		return Text.translatable("option.renderfixed.enabled")
				.append(": ")
				.append(config.enabled ? ScreenTexts.ON : ScreenTexts.OFF);
	}

	private Text getSwingHandText() {
		return Text.translatable("option.renderfixed.swing_hand")
				.append(": ")
				.append(config.swingHand ? ScreenTexts.ON : ScreenTexts.OFF);
	}

	private Text getResetCooldownText() {
		return Text.translatable("option.renderfixed.reset_cooldown")
				.append(": ")
				.append(config.resetAttackCooldown ? ScreenTexts.ON : ScreenTexts.OFF);
	}
}
