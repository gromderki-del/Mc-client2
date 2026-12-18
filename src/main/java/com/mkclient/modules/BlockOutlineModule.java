package com.mkclient.modules;

import com.mkclient.module.*;
import java.awt.Color;

/** Колір обведення підставляє WorldRendererMixin. */
public class BlockOutlineModule extends ClientModule {
	public final Setting.Color color = add(new Setting.Color("Колір", 0x8B5CF6));
	public final Setting.Num alpha = add(new Setting.Num("Прозорість", 0.9, 0.1, 1.0, 0.1));
	public final Setting.Bool rainbow = add(new Setting.Bool("Веселка", false));

	public BlockOutlineModule() { super("BlockOutline", "Змінює колір обведення виділеного блока", Category.RENDER, false); }

	public int argb() {
		int rgb = color.rgb;
		if (rainbow.value) rgb = Color.HSBtoRGB((System.currentTimeMillis() % 4000L) / 4000f, 0.8f, 1f) & 0xFFFFFF;
		return ((int) (alpha.value * 255) << 24) | rgb;
	}
}
