package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.ItemStack;

public class FoodInfoModule extends ClientModule {
	public FoodInfoModule() { super("FoodInfo", "Показує, скільки голоду та насичення дасть їжа в руці", Category.UTILITY, false); }

	@Override public void onHud(DrawContext c, MinecraftClient mc) {
		ItemStack st = mc.player.getMainHandStack();
		FoodComponent f = st.get(DataComponentTypes.FOOD);
		if (f == null) return;
		String t = "Голод +" + f.nutrition() + "   Насичення +" + String.format("%.1f", f.saturation());
		c.drawCenteredTextWithShadow(mc.textRenderer, t, c.getScaledWindowWidth() / 2, c.getScaledWindowHeight() - 72, 0xFFFFD27A);
	}
}
