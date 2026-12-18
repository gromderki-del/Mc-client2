package com.mkclient.modules;

import com.mkclient.module.*;
import com.mkclient.util.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Темний стиль: затемнення картинки, віньєтка та темне небо. Малюється першим, щоб HUD був зверху. */
public class DarkStyleModule extends ClientModule {
	public final Setting.Num strength = add(new Setting.Num("Затемнення", 0.35, 0.05, 0.8, 0.05));
	public final Setting.Bool vignette = add(new Setting.Bool("Віньєтка", true));
	public final Setting.Bool darkSky = add(new Setting.Bool("Темне небо", true));
	public final Setting.Color tint = add(new Setting.Color("Відтінок", 0x000000));

	public DarkStyleModule() { super("DarkStyle", "Загальний темний стиль: затемнення, віньєтка, темне небо", Category.RENDER, false); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		int w = c.getScaledWindowWidth(), h = c.getScaledWindowHeight();
		int a = (int) (strength.value * 255);
		c.fill(0, 0, w, h, Gfx.argb(tint.rgb, a));
		if (vignette.value) {
			int strong = Gfx.argb(tint.rgb, Math.min(255, a + 110)), none = Gfx.argb(tint.rgb, 0);
			int ex = w / 4, ey = h / 4;
			c.fillGradient(0, 0, w, ey, strong, none);
			c.fillGradient(0, h - ey, w, h, none, strong);
			// бічні краї: фарбуємо смугами
			int steps = 12;
			for (int i = 0; i < steps; i++) {
				int al = (int) ((strong >>> 24) * (1.0 - (double) i / steps) * 0.7);
				int col = Gfx.argb(tint.rgb, al);
				int x0 = i * ex / steps, x1 = (i + 1) * ex / steps;
				c.fill(x0, 0, x1, h, col);
				c.fill(w - x1, 0, w - x0, h, col);
			}
		}
	}
}
