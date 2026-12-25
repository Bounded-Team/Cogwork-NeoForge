package com.boundedteam.cogwork.common.data.lang;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.item.registry.CogworkItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CogworkEnglishLanguageProvider extends LanguageProvider {

    public CogworkEnglishLanguageProvider(PackOutput output, String locale) {
        super(output, Cogwork.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add(CogworkItems.COPPER_NUGGET.get(), "Copper Nugget");

        add(CogworkItems.COPPER_SWORD.get(), "Copper Sword");
        add(CogworkItems.COPPER_SHOVEL.get(), "Copper Shovel");
        add(CogworkItems.COPPER_PICKAXE.get(), "Copper Pickaxe");
        add(CogworkItems.COPPER_AXE.get(), "Copper Axe");
        add(CogworkItems.COPPER_HOE.get(), "Copper Hoe");

        add(CogworkItems.COPPER_HELMET.get(), "Copper Helmet");
        add(CogworkItems.COPPER_CHESTPLATE.get(), "Copper Chestplate");
        add(CogworkItems.COPPER_LEGGINGS.get(), "Copper Leggings");
        add(CogworkItems.COPPER_BOOTS.get(), "Copper Boots");
    }
}
