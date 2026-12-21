package com.example.dayhud.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public class DayHUDClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
			var client = MinecraftClient.getInstance();
			if (client.world != null && !client.getDebugHud().shouldShowDebugHud()) {
				long day = (client.world.getTimeOfDay() / 24000L) + 1;
				drawContext.drawTextWithShadow(client.textRenderer, "День: " + day, 5, 5, 0xFFFFFFFF);
			}
		});
	}
}
