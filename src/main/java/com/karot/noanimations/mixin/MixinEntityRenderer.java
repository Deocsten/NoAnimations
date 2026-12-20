package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityRenderer.class)
public class MixinEntityRenderer {

    @Inject(method = "hurtCameraEffect", at = @At("HEAD"), cancellable = true)
    private void noanim$hurtCam(float partialTicks, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noHurtCam) ci.cancel();
    }

    @Inject(method = "setupViewBobbing", at = @At("HEAD"), cancellable = true)
    private void noanim$viewBobbing(float partialTicks, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noViewBobbing) ci.cancel();
    }

    @Inject(method = "renderRainSnow", at = @At("HEAD"), cancellable = true)
    private void noanim$rainSnow(float partialTicks, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noWeather) ci.cancel();
    }

    @Inject(method = "addRainParticles", at = @At("HEAD"), cancellable = true)
    private void noanim$rainParticles(CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noWeather) ci.cancel();
    }

    @Redirect(method = "setupCameraTransform", at = @At(value = "FIELD",
            target = "Lnet/minecraft/client/entity/EntityPlayerSP;timeInPortal:F"))
    private float noanim$portalTime(EntityPlayerSP player) {
        return (ModConfig.enabled && ModConfig.noNausea) ? 0.0F : player.timeInPortal;
    }

    @Redirect(method = "setupCameraTransform", at = @At(value = "FIELD",
            target = "Lnet/minecraft/client/entity/EntityPlayerSP;prevTimeInPortal:F"))
    private float noanim$prevPortalTime(EntityPlayerSP player) {
        return (ModConfig.enabled && ModConfig.noNausea) ? 0.0F : player.prevTimeInPortal;
    }
}
