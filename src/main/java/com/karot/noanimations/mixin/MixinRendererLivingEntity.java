package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RendererLivingEntity.class)
public class MixinRendererLivingEntity {
    @Inject(method = "setBrightness", at = @At("HEAD"), cancellable = true)
    private void noanim$damageTint(EntityLivingBase entity, float partialTicks, boolean combineTextures,
                                     CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.enabled && ModConfig.noDamageTint) cir.setReturnValue(false);
    }
}
