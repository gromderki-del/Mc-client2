package com.mkclient.modules;

import com.mkclient.MKClient;
import com.mkclient.module.*;
import com.mkclient.util.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffectInstance;

public class PotionHudModule extends ClientModule {
	public PotionHudModule() { super("PotionHud", "Список активних ефектів із часом", Category.HUD, true); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		int rows = 0;
		for (StatusEffectInstance e : mc.player.getStatusEffects()) if (e.shouldShowIcon()) rows++;
		if (rows == 0) return;
		int x = 6, y = 50, w = 130, h = 14 + rows * 12;
		int acc = 0xFF000000 | MKClient.accent();
		Gfx.rrect(c, x, y, w, h, 0xC00C0C0F);
		c.drawTextWithShadow(mc.textRenderer, "Активні ефекти", x + 6, y + 4, acc);
		int ry = y + 16;
		for (StatusEffectInstance e : mc.player.getStatusEffects()) {
			if (!e.shouldShowIcon()) continue;
			String n = e.getEffectType().value().getName().getString();
			if (e.getAmplifier() > 0) n += " " + (e.getAmplifier() + 1);
			String t = e.isInfinite() ? "∞" : String.format("%02d:%02d", e.getDuration() / 1200, (e.getDuration() / 20) % 60);
			c.drawTextWithShadow(mc.textRenderer, mc.textRenderer.trimToWidth(n, w - 50), x + 6, ry, 0xFFFFFFFF);
			c.drawTextWithShadow(mc.textRenderer, t, x + w - 6 - mc.textRenderer.getWidth(t), ry, 0xFFAAAAAA);
			ry += 12;
		}
	}
}
