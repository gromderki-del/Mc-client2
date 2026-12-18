package com.mkclient;

import com.mkclient.gui.ClickGui;
import com.mkclient.module.ConfigManager;
import com.mkclient.module.ClientModule;
import com.mkclient.module.ModuleManager;
import com.mkclient.modules.InterfaceModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MKClient implements ClientModInitializer {
	public static KeyBinding openGuiKey;
	public static KeyBinding zoomKey;
	public static ModuleManager modules;

	/** Акцентний колір усього клієнта (RGB). */
	public static int accent() {
		InterfaceModule i = modules.get(InterfaceModule.class);
		return i.accent.rgb;
	}

	@Override
	public void onInitializeClient() {
		openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.mkclient.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));
		zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.mkclient.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, KeyBinding.Category.MISC));

		modules = new ModuleManager();
		ConfigManager.load();

		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			while (openGuiKey.wasPressed()) {
				if (mc.currentScreen == null) mc.setScreen(new ClickGui());
			}
			if (mc.player == null || mc.world == null) return;
			for (ClientModule m : modules.all) if (m.enabled) m.onTick(mc);
		});

		HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
			MinecraftClient mc = MinecraftClient.getInstance();
			if (mc.player == null || mc.options.hudHidden) return;
			for (ClientModule m : modules.all) if (m.enabled) m.onHud(ctx, mc);
		});
	}
}
