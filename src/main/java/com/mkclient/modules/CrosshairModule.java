package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.gui.DrawContext;

public class CrosshairModule extends ClientModule {
	public final Setting.Num gap = add(new Setting.Num("Відступ", 3, 0, 10, 1));
	public final Setting.Num size = add(new Setting.Num("Довжина", 5, 1, 15, 1));
	public final Setting.Num thickness = add(new Setting.Num("Товщина", 1, 1, 4, 1));
	public final Setting.Bool dot = add(new Setting.Bool("Крапка", false));
	public final Setting.Color color = add(new Setting.Color("Колір", 0xFFFFFF));

	public CrosshairModule() { super("Crosshair", "Власний приціл замість ванільного", Category.RENDER, false); }

	public void draw(DrawContext c) {
		int cx = c.getScaledWindowWidth() / 2, cy = c.getScaledWindowHeight() / 2;
		int col = 0xFF000000 | color.rgb;
		int g = gap.i(), s = size.i(), t = thickness.i();
		int lo = -(t / 2), hi = lo + t;
		c.fill(cx - g - s, cy + lo, cx - g, cy + hi, col);
		c.fill(cx + g, cy + lo, cx + g + s, cy + hi, col);
		c.fill(cx + lo, cy - g - s, cx + hi, cy - g, col);
		c.fill(cx + lo, cy + g, cx + hi, cy + g + s, col);
		if (dot.value) c.fill(cx + lo, cy + lo, cx + hi, cy + hi, col);
	}
}
