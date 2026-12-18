package com.mkclient.modules;

import com.mkclient.module.*;
import net.minecraft.client.MinecraftClient;

public class BetterWorldModule extends ClientModule {
	public final Setting.Bool clearWeather = add(new Setting.Bool("Ясна погода", true));
	public final Setting.Bool customSky = add(new Setting.Bool("Свій колір неба", true));
	public final Setting.Color skyColor = add(new Setting.Color("Колір неба", 0x8B5CF6));

	public BetterWorldModule() { super("BetterWorld", "Прибирає дощ/грозу та міняє колір неба", Category.RENDER, false); }

	@Override public void onTick(MinecraftClient mc) {
		if (clearWeather.value) {
			mc.world.setRainGradient(0f);
			mc.world.setThunderGradient(0f);
		}
	}
}
