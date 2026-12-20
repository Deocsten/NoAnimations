package com.karot.noanimations.config;

import com.karot.noanimations.NoAnimations;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.fml.client.config.IConfigElement;

import java.util.ArrayList;
import java.util.List;

public class ConfigScreen extends GuiConfig {
    public ConfigScreen(GuiScreen parent) {
        super(parent, elements(), NoAnimations.MODID, false, false, "No Animations - Cài đặt");
    }

    private static List<IConfigElement> elements() {
        List<IConfigElement> list = new ArrayList<IConfigElement>();
        String[] cats = {ModConfig.CAT_GENERAL, ModConfig.CAT_CAMERA, ModConfig.CAT_HAND,
                ModConfig.CAT_OVERLAY, ModConfig.CAT_PARTICLES, ModConfig.CAT_WORLD};
        for (String c : cats) {
            list.add(new ConfigElement(ModConfig.config.getCategory(c).setLanguageKey("noanimations.category." + c)));
        }
        return list;
    }
}
