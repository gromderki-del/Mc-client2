package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HpAlertModule extends ClientModule {
	public final Setting.Num threshold = add(new Setting.Num("Поріг HP", 6, 2, 12, 1));

	public HpAlertModule() { super("HpAlert", "Червоне пульсуюче світіння, коли здоров'я низьке", Category.UTILITY, false); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		float hp = mc.player.getHealth();
		if (hp > threshold.value || hp <= 0) return;
		int w = c.getScaledWindowWidth(), h = c.getScaledWindowHeight();
		double pulse = 0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 180.0);
		int a = (int) (70 + 110 * pulse);
		int col = (a << 24) | 0xFF2020;
		int edge = h / 5;
		c.fillGradient(0, 0, w, edge, col, 0x00FF2020);
		c.fillGradient(0, h - edge, w, h, 0x00FF2020, col);
		String t = "Низьке здоров'я: " + String.format("%.1f", hp / 2f) + " ♥";
		c.drawCenteredTextWithShadow(mc.textRenderer, t, w / 2, h / 2 + 24, 0xFFFF5555);
	}
}
