package com.karot.noanimations;

import com.karot.noanimations.config.ModConfig;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.client.event.RenderBlockOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Tắt các hiệu ứng có thể xử lý qua sự kiện của Forge. */
public class EffectHandler {

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onFov(FOVUpdateEvent event) {
        if (ModConfig.enabled && ModConfig.noFovChange) {
            event.newfov = 1.0F;
        }
    }

    @SubscribeEvent
    public void onBlockOverlay(RenderBlockOverlayEvent event) {
        if (!ModConfig.enabled) return;
        switch (event.overlayType) {
            case FIRE:
                if (ModConfig.noFireOverlay) event.setCanceled(true);
                break;
            case WATER:
                if (ModConfig.noWaterOverlay) event.setCanceled(true);
                break;
            case BLOCK:
                if (ModConfig.noBlockOverlay) event.setCanceled(true);
                break;
        }
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Pre event) {
        if (!ModConfig.enabled) return;
        switch (event.type) {
            case HELMET:
                if (ModConfig.noPumpkinOverlay) event.setCanceled(true);
                break;
            case PORTAL:
                if (ModConfig.noPortalOverlay) event.setCanceled(true);
                break;
            default:
                break;
        }
    }

    @SubscribeEvent
    public void onRenderLiving(RenderLivingEvent.Pre<EntityLivingBase> event) {
        if (ModConfig.enabled && ModConfig.hideDyingEntities
                && (event.entity.deathTime > 0 || event.entity.getHealth() <= 0.0F)) {
            event.setCanceled(true);
        }
    }
}
