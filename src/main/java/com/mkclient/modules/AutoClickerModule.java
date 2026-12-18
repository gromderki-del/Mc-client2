package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

/** Працює лише поки гравець сам тримає кнопку атаки. Використовуй тільки там, де сервер це дозволяє. */
public class AutoClickerModule extends ClientModule {
	public final Setting.Num cps = add(new Setting.Num("Кліків за секунду", 8, 1, 15, 1));
	private double acc;

	public AutoClickerModule() { super("AutoClicker", "Повторює атаку, поки тримаєш ЛКМ (лише де дозволено сервером)", Category.UTILITY, false); }

	@Override public void onTick(MinecraftClient mc) {
		if (mc.currentScreen != null || !mc.options.attackKey.isPressed()) { acc = 0; return; }
		acc += cps.value / 20.0;
		if (acc >= 1) {
			acc -= 1;
			KeyBinding.onKeyPressed(InputUtil.fromTranslationKey(mc.options.attackKey.getBoundKeyTranslationKey()));
		}
	}
}
