package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.IBakedModel;

@Mixin(RenderItem.class)
public class MixinRenderItem {
    @Inject(method = "renderEffect", at = @At("HEAD"), cancellable = true)
    private void noanim$glint(IBakedModel model, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noEnchantGlint) ci.cancel();
    }
}
