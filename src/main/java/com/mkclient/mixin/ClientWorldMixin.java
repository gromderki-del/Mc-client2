package com.mkclient.mixin;

import com.mkclient.MKClient;
import com.mkclient.modules.BetterWorldModule;
import com.mkclient.modules.DarkStyleModule;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
	// Тип повернення getSkyColor різниться між версіями (int або Vec3d), тому обробляємо обидва.
	@Inject(method = "getSkyColor", at = @At("RETURN"), cancellable = true, require = 0)
	private void mk$sky(Vec3d cameraPos, float tickDelta, CallbackInfoReturnable<Object> cir) {
		if (MKClient.modules == null) return;
		BetterWorldModule m = MKClient.modules.get(BetterWorldModule.class);
		DarkStyleModule d = MKClient.modules.get(DarkStyleModule.class);
		int rgb;
		if (m.enabled && m.customSky.value) rgb = m.skyColor.rgb;
		else if (d.enabled && d.darkSky.value) rgb = 0x050508;
		else return;
		Object orig = cir.getReturnValue();
		if (orig instanceof Integer) cir.setReturnValue(0xFF000000 | rgb);
		else if (orig instanceof Vec3d) {
			cir.setReturnValue(new Vec3d(((rgb >> 16) & 255) / 255.0, ((rgb >> 8) & 255) / 255.0, (rgb & 255) / 255.0));
		}
	}
}
