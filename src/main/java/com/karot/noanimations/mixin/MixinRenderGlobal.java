package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;

@Mixin(RenderGlobal.class)
public class MixinRenderGlobal {
    @Inject(method = "drawBlockDamageTexture", at = @At("HEAD"), cancellable = true)
    private void noanim$cracks(Tessellator tess, WorldRenderer wr, Entity entity, float partialTicks, CallbackInfo ci) {
        if (ModConfig.enabled && ModConfig.noBlockBreakCracks) ci.cancel();
    }
}
