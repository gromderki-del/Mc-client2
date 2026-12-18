package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;

public class AutoSprintModule extends ClientModule {
	public AutoSprintModule() { super("AutoSprint", "Бігти автоматично при русі вперед", Category.UTILITY, false); }

	@Override public void onTick(MinecraftClient mc) {
		if (mc.currentScreen != null) return;
		if (mc.options.forwardKey.isPressed() && !mc.player.isSneaking() && !mc.player.horizontalCollision
				&& !mc.player.isUsingItem() && mc.player.getHungerManager().getFoodLevel() > 6) {
			mc.player.setSprinting(true);
		}
	}
}
