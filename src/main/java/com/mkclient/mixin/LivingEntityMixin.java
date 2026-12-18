package com.mkclient.mixin;

import com.mkclient.MKClient;
import com.mkclient.modules.SwingAnimationModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Inject(method = "getHandSwingDuration", at = @At("RETURN"), cancellable = true)
	private void mk$swing(CallbackInfoReturnable<Integer> cir) {
		if ((Object) this != MinecraftClient.getInstance().player || MKClient.modules == null) return;
		SwingAnimationModule m = MKClient.modules.get(SwingAnimationModule.class);
		if (m.enabled) cir.setReturnValue(Math.max(1, (int) Math.round(cir.getReturnValue() * m.mult.value)));
	}
}
