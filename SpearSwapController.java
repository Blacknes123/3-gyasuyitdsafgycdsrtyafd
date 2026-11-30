package com.renderfixed.swap;

import com.renderfixed.config.RenderFixedConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.Hand;

public final class SpearSwapController {
	public static final int SLOT_SIX_INDEX = 5;
	public static final int SLOT_SEVEN_INDEX = 6;

	private final RenderFixedConfig config;
	private boolean executingSequence = false;

	public SpearSwapController(RenderFixedConfig config) {
		this.config = config;
	}

	public void executeInstantSwap(MinecraftClient client) {
		if (!config.enabled || executingSequence) {
			return;
		}
		if (client == null || client.player == null || client.interactionManager == null) {
			return;
		}
		if (client.currentScreen != null) {
			return;
		}

		executingSequence = true;
		try {
			ClientPlayerEntity player = client.player;
			PlayerInventory inventory = player.getInventory();

			// 1. Natychmiastowe przełączenie na slot 6 (indeks 5)
			inventory.setSelectedSlot(SLOT_SIX_INDEX);

			// 2. Pojedyncza akcja ataku
			performSingleAttack(client, player);

			// 3. Natychmiastowe przełączenie na slot 7 (indeks 6)
			inventory.setSelectedSlot(SLOT_SEVEN_INDEX);
		} finally {
			executingSequence = false;
		}
	}

	private void performSingleAttack(MinecraftClient client, ClientPlayerEntity player) {
		if (client.crosshairTarget != null && client.interactionManager != null) {
			if (client.crosshairTarget.getType() == net.minecraft.util.hit.HitResult.Type.ENTITY
					&& client.targetedEntity != null) {
				client.interactionManager.attackEntity(player, client.targetedEntity);
			}
		}

		if (config.swingHand) {
			player.swingHand(Hand.MAIN_HAND);
		}

		if (config.resetAttackCooldown) {
			player.resetLastAttackedTicks();
		}
	}
}
