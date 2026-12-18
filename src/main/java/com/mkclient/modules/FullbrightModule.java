package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class FullbrightModule extends ClientModule {
	public FullbrightModule() { super("Fullbright", "Повна яскравість у темряві (клієнтський нічний зір)", Category.RENDER, false); }

	@Override public void onTick(MinecraftClient mc) {
		mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
	}
	@Override public void onDisable() {
		MinecraftClient mc = MinecraftClient.getInstance();
		if (mc.player != null) mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
	}
}
