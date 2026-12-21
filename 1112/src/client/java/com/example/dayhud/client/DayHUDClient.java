package com.example.dayhud.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;

public class DayHUDClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
			Minecraft client = Minecraft.getInstance();
			if (client.level != null && !client.getDebugOverlay().showDebugScreen()) {
				long day = (client.level.getDayTime() / 24000L) + 1;
				guiGraphics.drawString(client.font, "День: " + day, 5, 5, 0xFFFFFFFF);
			}
		});
	}
}
