package com.mkclient.modules;

import com.mkclient.module.*;
import com.mkclient.util.Gfx;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

public class InterfaceModule extends ClientModule {
	public final Setting.Color accent = add(new Setting.Color("Акцент", 0x8B5CF6));
	public final Setting.Bool watermark = add(new Setting.Bool("Ватермарка", true));
	public final Setting.Bool coords = add(new Setting.Bool("Координати", true));

	public InterfaceModule() { super("Interface", "HUD клієнта: ватермарка, FPS, пінг, час, координати", Category.HUD, true); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		int acc = 0xFF000000 | accent.rgb;
		int y = 6;
		if (watermark.value) {
			PlayerListEntry pe = mc.getNetworkHandler() != null ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
			int ping = pe != null ? pe.getLatency() : 0;
			String t = "МК-клієнт  |  " + mc.getSession().getUsername() + "  |  " + mc.getCurrentFps() + " fps  |  "
					+ ping + " мс  |  " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
			int w = mc.textRenderer.getWidth(t) + 14;
			Gfx.rrect(c, 6, y, w, 16, 0xC00C0C0F);
			c.fill(6, y + 2, 8, y + 14, acc);
			c.drawTextWithShadow(mc.textRenderer, t, 13, y + 4, 0xFFFFFFFF);
			y += 20;
		}
		if (coords.value) {
			String t = String.format("XYZ  %.0f  %.0f  %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
			int w = mc.textRenderer.getWidth(t) + 14;
			Gfx.rrect(c, 6, y, w, 16, 0xC00C0C0F);
			c.fill(6, y + 2, 8, y + 14, acc);
			c.drawTextWithShadow(mc.textRenderer, t, 13, y + 4, 0xFFDDDDDD);
		}
	}
}
