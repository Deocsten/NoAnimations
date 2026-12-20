package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.renderer.entity.RenderLightningBolt;
import net.minecraft.entity.effect.EntityLightningBolt;

@Mixin(RenderLightningBolt.class)
public class MixinRenderLightningBolt {
    @Inject(method = "doRender(Lnet/minecraft/entity/effect/EntityLightningBolt;DDDFF)V", at = @At("HEAD"), cancellable = true)
    private void noanim$lightning(EntityLightningBolt bolt, double x, double y, double z, float yaw, float pt, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noLightning) ci.cancel();
    }
}
