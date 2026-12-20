package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityLivingBase.class)
public class MixinEntityLivingBase {
    @Inject(method = "getSwingProgress", at = @At("HEAD"), cancellable = true)
    private void noanim$swing(float partialTicks, CallbackInfoReturnable<Float> cir) {
        if (ModConfig.enabled && ModConfig.noSwingAnimation) cir.setReturnValue(0.0F);
    }
}
