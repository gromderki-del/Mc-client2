package com.mkclient.mixin;

import com.mkclient.MKClient;
import com.mkclient.modules.ZoomModule;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
	private void mk$zoom(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
		ZoomModule z = MKClient.modules.get(ZoomModule.class);
		if (z.enabled && z.progress > 0.001) cir.setReturnValue(cir.getReturnValue() * z.factor());
	}
}
