package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.particle.*;

@Mixin(EffectRenderer.class)
public class MixinEffectRenderer {

    @Inject(method = "addEffect", at = @At("HEAD"), cancellable = true)
    private void noanim$addEffect(EntityFX fx, CallbackInfo ci) {
        if (!ModConfig.enabled || fx == null) return;
        if (ModConfig.noAllParticles
                || (ModConfig.noBlockParticles && fx instanceof EntityDiggingFX)
                || (ModConfig.noExplosionParticles && (fx instanceof EntityHugeExplodeFX
                        || fx instanceof EntityLargeExplodeFX || fx instanceof EntityExplodeFX))
                || (ModConfig.noPotionParticles && fx instanceof EntitySpellParticleFX)
                || (ModConfig.noCritParticles && (fx instanceof EntityCrit2FX || fx instanceof EntityCritFX))
                || (ModConfig.noItemPickupAnimation && fx instanceof EntityPickupFX)
                || (ModConfig.noSmokeParticles && (fx instanceof EntitySmokeFX || fx instanceof EntityCloudFX))
                || (ModConfig.noWeather && (fx instanceof EntityRainFX || fx instanceof EntitySplashFX))) {
            ci.cancel();
        }
    }
}
