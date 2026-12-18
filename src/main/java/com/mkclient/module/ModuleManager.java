package com.mkclient.module;

import com.mkclient.modules.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
	public final List<ClientModule> all = new ArrayList<>();

	public ModuleManager() {
		// Відмальовка (DarkStyle першим: його оверлей малюється під рештою HUD)
		all.add(new DarkStyleModule());
		all.add(new ZoomModule());
		all.add(new CrosshairModule());
		all.add(new BlockOutlineModule());
		all.add(new FullbrightModule());
		all.add(new BetterWorldModule());
		all.add(new SwingAnimationModule());
		// Інтерфейс
		all.add(new InterfaceModule());
		all.add(new PotionHudModule());
		all.add(new ArmorHudModule());
		// Утиліти
		all.add(new HpAlertModule());
		all.add(new FoodInfoModule());
		all.add(new AutoSprintModule());
		all.add(new AutoClickerModule());
	}

	@SuppressWarnings("unchecked")
	public <T extends ClientModule> T get(Class<T> c) {
		for (ClientModule m : all) if (m.getClass() == c) return (T) m;
		throw new IllegalStateException("ClientModule not found: " + c);
	}

	public List<ClientModule> byCategory(Category c) {
		List<ClientModule> out = new ArrayList<>();
		for (ClientModule m : all) if (m.category == c) out.add(m);
		return out;
	}
}
