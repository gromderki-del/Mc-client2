package com.mkclient.modules;

import com.mkclient.module.*;
import com.mkclient.util.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class ArmorHudModule extends ClientModule {
	private static final EquipmentSlot[] SLOTS = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

	public ArmorHudModule() { super("ArmorHud", "Міцність броні з кольором від зеленого до червоного", Category.HUD, true); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		int y = c.getScaledWindowHeight() / 2 - 40;
		for (EquipmentSlot s : SLOTS) {
			ItemStack st = mc.player.getEquippedStack(s);
			if (st.isEmpty()) continue;
			Gfx.rrect(c, 6, y, 54, 18, 0xC00C0C0F);
			c.drawItem(st, 8, y + 1);
			if (st.isDamageable()) {
				float pct = 1f - (float) st.getDamage() / st.getMaxDamage();
				c.drawTextWithShadow(mc.textRenderer, (int) (pct * 100) + "%", 28, y + 5, Gfx.healthColor(pct));
			}
			y += 20;
		}
	}
}
