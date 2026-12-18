package com.mkclient.modules;

import com.mkclient.module.*;

public class SwingAnimationModule extends ClientModule {
	public final Setting.Num mult = add(new Setting.Num("Тривалість ×", 1.5, 0.5, 3.0, 0.1));
	public SwingAnimationModule() { super("SwingAnimation", "Змінює швидкість анімації удару рукою", Category.RENDER, false); }
}
