package com.mkclient.mixin;

import com.mkclient.MKClient;
import com.mkclient.modules.BlockOutlineModule;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
	/**
	 * Підміняє колір (int-аргумент) ванільного обведення блока.
	 * Якщо в цій версії сигнатура інша — Mixin пропустить вставку (require = 0), гра не впаде.
	 */
	@ModifyVariable(method = "drawBlockOutline", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
	private int mk$outlineColor(int color) {
		if (MKClient.modules == null) return color;
		BlockOutlineModule m = MKClient.modules.get(BlockOutlineModule.class);
		return m.enabled ? m.argb() : color;
	}
}
