package com.mkclient.modules;

import com.mkclient.MKClient;
import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;

public class ZoomModule extends ClientModule {
	public final Setting.Num level = add(new Setting.Num("Наближення", 4, 1.5, 10, 0.5));
	public double progress;

	public ZoomModule() { super("Zoom", "Плавне наближення при утриманні клавіші (за замовчуванням C)", Category.RENDER, true); }

	@Override public void onTick(MinecraftClient mc) {
		boolean hold = MKClient.zoomKey.isPressed() && mc.currentScreen == null;
		progress += ((hold ? 1 : 0) - progress) * 0.4;
		if (!hold && progress < 0.001) progress = 0;
	}
	@Override public void onDisable() { progress = 0; }

	/** Множник FOV: 1 = без зуму. */
	public float factor() { return (float) (1.0 / (1.0 + (level.value - 1) * progress)); }
}
