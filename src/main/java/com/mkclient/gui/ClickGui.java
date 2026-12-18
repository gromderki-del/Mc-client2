package com.mkclient.gui;

import com.mkclient.MKClient;
import com.mkclient.module.*;
import com.mkclient.util.Gfx;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGui extends Screen {
	private static final int W = 540, H = 330, SIDE = 124;
	private static Category cat = Category.RENDER;
	private static double scroll;
	private double contentHeight;
	private int cL, cT, cR, cB; // видима область контенту
	private Setting.Num dragging;
	private int dragX, dragW;
	private final List<Hit> hits = new ArrayList<>();

	private static class Hit {
		final int x, y, w, h;
		final boolean content;
		final Runnable left, right;
		final Setting.Num slider;
		Hit(int x, int y, int w, int h, boolean content, Runnable left, Runnable right, Setting.Num slider) {
			this.x = x; this.y = y; this.w = w; this.h = h; this.content = content;
			this.left = left; this.right = right; this.slider = slider;
		}
		boolean contains(double mx, double my) { return mx >= x && mx < x + w && my >= y && my < y + h; }
	}

	public ClickGui() { super(Text.literal("МК-клієнт")); }

	@Override public boolean shouldPause() { return false; }
	@Override public void removed() { ConfigManager.save(); }

	@Override public void renderBackground(DrawContext ctx, int mx, int my, float delta) {
		ctx.fill(0, 0, width, height, 0x66000000);
	}

	private boolean inContent(double mx, double my) { return mx >= cL && mx < cR && my >= cT && my < cB; }

	@Override
	public void render(DrawContext ctx, int mx, int my, float delta) {
		super.render(ctx, mx, my, delta);
		hits.clear();
		int acc = 0xFF000000 | MKClient.accent();
		int px = (width - W) / 2, py = (height - H) / 2;

		Gfx.rrect(ctx, px, py, W, H, 0xF2101013);
		Gfx.rrect(ctx, px + 6, py + 6, SIDE - 6, H - 12, 0xFF0A0A0C);
		ctx.drawTextWithShadow(textRenderer, "МК-клієнт", px + 18, py + 16, 0xFFFFFFFF);
		ctx.fill(px + 18, py + 29, px + SIDE - 12, py + 30, acc);

		int sy = py + 42;
		for (Category c : Category.values()) {
			boolean sel = c == cat, hov = mx >= px + 12 && mx < px + SIDE - 12 && my >= sy && my < sy + 22;
			if (sel || hov) Gfx.rrect(ctx, px + 12, sy, SIDE - 24, 22, sel ? 0xFF1E1E24 : 0xFF141418);
			if (sel) ctx.fill(px + 12, sy + 4, px + 14, sy + 18, acc);
			ctx.drawTextWithShadow(textRenderer, c.title, px + 22, sy + 7, sel ? 0xFFFFFFFF : 0xFF9A9AA4);
			final Category cc = c;
			hits.add(new Hit(px + 12, sy, SIDE - 24, 22, false, () -> { cat = cc; scroll = 0; }, null, null));
			sy += 26;
		}
		ctx.drawTextWithShadow(textRenderer, "ЛКМ — вкл/викл", px + 16, py + H - 34, 0xFF6C6C76);
		ctx.drawTextWithShadow(textRenderer, "ПКМ — налаштування", px + 16, py + H - 22, 0xFF6C6C76);

		cL = px + SIDE + 8; cR = px + W - 8; cT = py + 10; cB = py + H - 10;
		int cx = cL, cw = cR - cL;
		ctx.enableScissor(cL, cT, cR, cB);
		int y = cT - (int) scroll;

		for (ClientModule m : MKClient.modules.byCategory(cat)) {
			final ClientModule mod = m;
			boolean hov = inContent(mx, my) && mx >= cx && mx < cx + cw && my >= y && my < y + 28;
			Gfx.rrect(ctx, cx, y, cw, 28, hov ? 0xFF1D1D23 : 0xFF16161A);
			if (m.enabled) ctx.fill(cx + 1, y + 5, cx + 3, y + 23, acc);
			ctx.drawTextWithShadow(textRenderer, m.name, cx + 10, y + 5, 0xFFFFFFFF);
			ctx.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(m.description, cw - 60), cx + 10, y + 16, 0xFF7C7C86);
			int tx = cx + cw - 34, ty = y + 8;
			Gfx.rrect(ctx, tx, ty, 24, 12, m.enabled ? acc : 0xFF2A2A31);
			Gfx.rrect(ctx, m.enabled ? tx + 14 : tx + 2, ty + 2, 8, 8, 0xFFFFFFFF);
			hits.add(new Hit(cx, y, cw, 28, true, mod::toggle, () -> mod.expanded = !mod.expanded, null));
			y += 30;

			if (m.expanded && !m.settings.isEmpty()) {
				int sx = cx + 10, sw = cw - 20;
				Gfx.rrect(ctx, cx, y - 2, cw, settingsHeight(m) + 4, 0xFF121216);
				for (Setting s : m.settings) {
					if (s instanceof Setting.Bool b) {
						ctx.drawTextWithShadow(textRenderer, b.name, sx, y + 6, 0xFFD0D0D6);
						int bx = sx + sw - 26;
						Gfx.rrect(ctx, bx, y + 4, 24, 12, b.value ? acc : 0xFF2A2A31);
						Gfx.rrect(ctx, b.value ? bx + 14 : bx + 2, y + 6, 8, 8, 0xFFFFFFFF);
						hits.add(new Hit(sx, y, sw, 20, true, () -> b.value = !b.value, null, null));
						y += 20;
					} else if (s instanceof Setting.Num n) {
						ctx.drawTextWithShadow(textRenderer, n.name, sx, y + 3, 0xFFD0D0D6);
						String v = n.display();
						ctx.drawTextWithShadow(textRenderer, v, sx + sw - textRenderer.getWidth(v), y + 3, 0xFFFFFFFF);
						ctx.fill(sx, y + 17, sx + sw, y + 20, 0xFF2A2A31);
						int fw = (int) (sw * n.fraction());
						ctx.fill(sx, y + 17, sx + fw, y + 20, acc);
						Gfx.rrect(ctx, sx + fw - 3, y + 14, 6, 9, 0xFFFFFFFF);
						hits.add(new Hit(sx, y + 12, sw, 14, true, null, null, n));
						y += 28;
					} else if (s instanceof Setting.Mode md) {
						ctx.drawTextWithShadow(textRenderer, md.name, sx, y + 6, 0xFFD0D0D6);
						String v = md.get();
						int bw = textRenderer.getWidth(v) + 12;
						Gfx.rrect(ctx, sx + sw - bw, y + 2, bw, 16, 0xFF24242B);
						ctx.drawTextWithShadow(textRenderer, v, sx + sw - bw + 6, y + 6, 0xFFFFFFFF);
						hits.add(new Hit(sx + sw - bw, y + 2, bw, 16, true, md::next, null, null));
						y += 22;
					} else if (s instanceof Setting.Color col) {
						ctx.drawTextWithShadow(textRenderer, col.name, sx, y + 7, 0xFFD0D0D6);
						int n = Setting.Color.PALETTE.length, bx = sx + sw - n * 15;
						for (int i = 0; i < n; i++) {
							final int rgb = Setting.Color.PALETTE[i];
							int x0 = bx + i * 15;
							if (col.rgb == rgb) Gfx.rrect(ctx, x0 - 1, y + 3, 14, 14, 0xFFFFFFFF);
							Gfx.rrect(ctx, x0, y + 4, 12, 12, 0xFF000000 | rgb);
							hits.add(new Hit(x0, y + 4, 12, 12, true, () -> col.rgb = rgb, null, null));
						}
						y += 22;
					}
				}
				y += 6;
			}
		}
		ctx.disableScissor();
		contentHeight = y + scroll - cT;
	}

	private int settingsHeight(ClientModule m) {
		int h = 0;
		for (Setting s : m.settings) h += s instanceof Setting.Num ? 28 : s instanceof Setting.Bool ? 20 : 22;
		return h;
	}

	@Override
	public boolean mouseClicked(Click click, boolean doubled) {
		double mx = click.x(), my = click.y();
		int button = click.button();
		for (int i = hits.size() - 1; i >= 0; i--) {
			Hit h = hits.get(i);
			if (!h.contains(mx, my) || (h.content && !inContent(mx, my))) continue;
			if (h.slider != null && button == 0) {
				dragging = h.slider; dragX = h.x; dragW = h.w;
				dragging.setFraction((mx - dragX) / dragW);
			} else if (button == 0 && h.left != null) h.left.run();
			else if (button == 1 && h.right != null) h.right.run();
			return true;
		}
		return super.mouseClicked(click, doubled);
	}

	@Override
	public boolean mouseDragged(Click click, double dx, double dy) {
		if (dragging != null) { dragging.setFraction((click.x() - dragX) / dragW); return true; }
		return super.mouseDragged(click, dx, dy);
	}

	@Override
	public boolean mouseReleased(Click click) {
		dragging = null;
		return super.mouseReleased(click);
	}

	@Override
	public boolean mouseScrolled(double mx, double my, double hAmt, double vAmt) {
		double max = Math.max(0, contentHeight - (cB - cT));
		scroll = Math.max(0, Math.min(max, scroll - vAmt * 18));
		return true;
	}

	@Override
	public boolean keyPressed(KeyInput input) {
		if (input.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
		return super.keyPressed(input);
	}
}
