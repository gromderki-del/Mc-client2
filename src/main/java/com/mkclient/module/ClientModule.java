package com.mkclient.module;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class ClientModule {
	public final String name, description;
	public final Category category;
	public boolean enabled;
	public boolean expanded;
	public final List<Setting> settings = new ArrayList<>();

	protected ClientModule(String name, String description, Category category, boolean defaultEnabled) {
		this.name = name; this.description = description; this.category = category; this.enabled = defaultEnabled;
	}

	protected <S extends Setting> S add(S s) { settings.add(s); return s; }

	public void toggle() {
		enabled = !enabled;
		if (enabled) onEnable(); else onDisable();
	}

	public void onEnable() {}
	public void onDisable() {}
	/** Викликається щотіку, коли модуль увімкнений і гравець у світі. */
	public void onTick(MinecraftClient mc) {}
	/** Малювання HUD, коли модуль увімкнений. */
	public void onHud(DrawContext ctx, MinecraftClient mc) {}
}
