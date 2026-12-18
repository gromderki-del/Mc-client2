package com.mkclient.util;

import net.minecraft.client.gui.DrawContext;

public class Gfx {
	/** Прямокутник зі «зрізаними» кутами (імітація скруглення). */
	public static void rrect(DrawContext c, int x, int y, int w, int h, int col) {
		c.fill(x + 1, y, x + w - 1, y + h, col);
		c.fill(x, y + 1, x + 1, y + h - 1, col);
		c.fill(x + w - 1, y + 1, x + w, y + h - 1, col);
	}

	public static int argb(int rgb, int alpha) { return (alpha << 24) | (rgb & 0xFFFFFF); }

	/** 100% = зелений, 0% = червоний. */
	public static int healthColor(float pct) {
		pct = Math.max(0f, Math.min(1f, pct));
		int r = (int) (255 * Math.min(1f, (1f - pct) * 2f));
		int g = (int) (255 * Math.min(1f, pct * 2f));
		return 0xFF000000 | (r << 16) | (g << 8) | 0x30;
	}
}
