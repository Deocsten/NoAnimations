package com.karot.noanimations.mixin;

import com.karot.noanimations.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ItemRenderer.class)
public class MixinItemRenderer {
    @Shadow @Final private Minecraft mc;
    @Shadow private ItemStack itemToRender;
    @Shadow private float equippedProgress;
    @Shadow private float prevEquippedProgress;
    @Shadow private int equippedItemSlot;

    @Inject(method = "updateEquippedItem", at = @At("TAIL"))
    private void noanim$noSwitch(CallbackInfo ci) {
        if (!ModConfig.enabled || !ModConfig.noItemSwitchAnimation || mc.thePlayer == null) return;
        this.itemToRender = mc.thePlayer.inventory.getCurrentItem();
        this.equippedItemSlot = mc.thePlayer.inventory.currentItem;
        this.equippedProgress = 1.0F;
        this.prevEquippedProgress = 1.0F;
    }
}
