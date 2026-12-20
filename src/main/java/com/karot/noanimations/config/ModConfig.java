package com.karot.noanimations.config;

import com.karot.noanimations.NoAnimations;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.io.File;

public class ModConfig {
    public static final String CAT_GENERAL = "general";
    public static final String CAT_CAMERA = "camera";
    public static final String CAT_HAND = "hand";
    public static final String CAT_OVERLAY = "overlay";
    public static final String CAT_PARTICLES = "particles";
    public static final String CAT_WORLD = "world";

    public static Configuration config;

    // general
    public static boolean enabled = true;
    // camera
    public static boolean noHurtCam, noViewBobbing, noFovChange, noNausea;
    // hand / items
    public static boolean noSwingAnimation, noItemSwitchAnimation, noEnchantGlint, noArmorGlint;
    // overlay
    public static boolean noFireOverlay, noWaterOverlay, noBlockOverlay, noPumpkinOverlay, noPortalOverlay;
    // particles
    public static boolean noAllParticles, noBlockParticles, noExplosionParticles, noPotionParticles,
            noCritParticles, noItemPickupAnimation, noSmokeParticles;
    // world / entities
    public static boolean noWeather, noBlockBreakCracks, noDamageTint, hideDyingEntities, noLightning;

    public static void load(File file) {
        config = new Configuration(file);
        config.load();
        sync();
    }

    public static void sync() {
        enabled = get(CAT_GENERAL, "enabled", true, "Bật/tắt toàn bộ mod");

        noHurtCam = get(CAT_CAMERA, "noHurtCam", true, "Tắt rung camera khi bị đánh");
        noViewBobbing = get(CAT_CAMERA, "noViewBobbing", true, "Tắt lắc màn hình khi đi bộ");
        noFovChange = get(CAT_CAMERA, "noFovChange", true, "Giữ FOV cố định (chạy nhanh, thuốc tốc độ, kéo cung)");
        noNausea = get(CAT_CAMERA, "noNausea", true, "Tắt hiệu ứng méo màn hình do buồn nôn/cổng Nether");

        noSwingAnimation = get(CAT_HAND, "noSwingAnimation", false, "Tắt hoạt ảnh vung tay");
        noItemSwitchAnimation = get(CAT_HAND, "noItemSwitchAnimation", true, "Tắt hoạt ảnh hạ/nâng tay khi đổi vật phẩm");
        noEnchantGlint = get(CAT_HAND, "noEnchantGlint", false, "Tắt ánh phù phép trên vật phẩm");
        noArmorGlint = get(CAT_HAND, "noArmorGlint", false, "Tắt ánh phù phép trên giáp");

        noFireOverlay = get(CAT_OVERLAY, "noFireOverlay", true, "Tắt lửa che màn hình khi bị cháy");
        noWaterOverlay = get(CAT_OVERLAY, "noWaterOverlay", false, "Tắt lớp phủ dưới nước");
        noBlockOverlay = get(CAT_OVERLAY, "noBlockOverlay", true, "Tắt lớp phủ khi bị kẹt trong khối");
        noPumpkinOverlay = get(CAT_OVERLAY, "noPumpkinOverlay", true, "Tắt lớp phủ khi đội bí ngô");
        noPortalOverlay = get(CAT_OVERLAY, "noPortalOverlay", true, "Tắt lớp phủ tím của cổng Nether");

        noAllParticles = get(CAT_PARTICLES, "noAllParticles", false, "Tắt TOÀN BỘ hạt hiệu ứng (ghi đè các tuỳ chọn bên dưới)");
        noBlockParticles = get(CAT_PARTICLES, "noBlockParticles", false, "Tắt hạt khi đập/phá khối và khi chạy");
        noExplosionParticles = get(CAT_PARTICLES, "noExplosionParticles", true, "Tắt hạt vụ nổ");
        noPotionParticles = get(CAT_PARTICLES, "noPotionParticles", false, "Tắt hạt hiệu ứng thuốc");
        noCritParticles = get(CAT_PARTICLES, "noCritParticles", false, "Tắt hạt chí mạng/phù phép khi đánh");
        noItemPickupAnimation = get(CAT_PARTICLES, "noItemPickupAnimation", true, "Tắt hoạt ảnh vật phẩm bay vào người khi nhặt");
        noSmokeParticles = get(CAT_PARTICLES, "noSmokeParticles", false, "Tắt hạt khói");

        noWeather = get(CAT_WORLD, "noWeather", true, "Tắt mưa/tuyết và hạt mưa");
        noBlockBreakCracks = get(CAT_WORLD, "noBlockBreakCracks", false, "Tắt vết nứt khi đào khối");
        noDamageTint = get(CAT_WORLD, "noDamageTint", false, "Tắt màu đỏ khi thực thể bị đánh");
        hideDyingEntities = get(CAT_WORLD, "hideDyingEntities", false, "Ẩn ngay thực thể vừa chết (bỏ hoạt ảnh ngã)");
        noLightning = get(CAT_WORLD, "noLightning", false, "Ẩn tia sét");

        if (config.hasChanged()) config.save();
    }

    private static boolean get(String cat, String key, boolean def, String comment) {
        Property p = config.get(cat, key, def, comment);
        p.setLanguageKey("noanimations.config." + key);
        return p.getBoolean();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (NoAnimations.MODID.equals(event.modID)) sync();
    }
}
