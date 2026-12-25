package com.boundedteam.cogwork.common.data.lang;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.item.registry.CogworkItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CogworkDeutschLanguageProvider extends LanguageProvider {

    public CogworkDeutschLanguageProvider(PackOutput output, String locale) {
        super(output, Cogwork.MOD_ID, "de_de");
    }

    @Override protected void addTranslations() {
        add(CogworkItems.COPPER_NUGGET.get(), "Kupferklumpen");

        add(CogworkItems.COPPER_SWORD.get(), "Kupferschwert");
        add(CogworkItems.COPPER_SHOVEL.get(), "Kupferschaufel");
        add(CogworkItems.COPPER_PICKAXE.get(), "Kupferspitzhacke");
        add(CogworkItems.COPPER_AXE.get(), "Kupferaxt");
        add(CogworkItems.COPPER_HOE.get(), "Kupferhacke");

        add(CogworkItems.COPPER_HELMET.get(), "Kupferhelm");
        add(CogworkItems.COPPER_CHESTPLATE.get(), "Kupfer-Brustpanzer");
        add(CogworkItems.COPPER_LEGGINGS.get(), "Kupferfarbene Leggings");
        add(CogworkItems.COPPER_BOOTS.get(), "Kupferstiefel");
    }
}
