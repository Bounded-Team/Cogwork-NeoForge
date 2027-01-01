package com.boundedteam.cogwork.common.utility;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.utility.config.CogworkFallenTreeConfig;
import com.boundedteam.cogwork.common.utility.config.CogworkNbtConfig;
import com.boundedteam.cogwork.common.utility.config.CogworkTagOreConfig;
import com.boundedteam.cogwork.common.utility.feature.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CogworkFeatures {
    public static final DeferredRegister<Feature<?>> COGWORKFEATURES =
            DeferredRegister.create(Registries.FEATURE, Cogwork.MOD_ID);

    public static final DeferredHolder<Feature<?>, CogworkFallenTreeFeature> FALLEN_TREE =
            COGWORKFEATURES.register("fallen_tree", () -> new CogworkFallenTreeFeature(CogworkFallenTreeConfig.CODEC));
    public static final DeferredHolder<Feature<?>, CogworkNbtFeature> NBT =
            COGWORKFEATURES.register("nbt", () -> new CogworkNbtFeature(CogworkNbtConfig.CODEC));
    public static final DeferredHolder<Feature<?>, CogworkLargeStoneBlobFeature> LARGE_STONE_BLOB =
            COGWORKFEATURES.register("large_stone_blob", () -> new CogworkLargeStoneBlobFeature(CogworkLargeStoneBlobFeature.Config.CODEC));
    public static final DeferredHolder<Feature<?>, CogworkStratifiedStoneFeature> STRATIFIED_STONE =
            COGWORKFEATURES.register("stratified_stone", () -> new CogworkStratifiedStoneFeature(CogworkStratifiedStoneFeature.Config.CODEC));
    public static final DeferredHolder<Feature<?>, CogworkTagOreFeature> TAG_ORE =
            COGWORKFEATURES.register("tag_ore", () -> new CogworkTagOreFeature(CogworkTagOreConfig.CODEC.codec()));


    public static void register(IEventBus eventBus) {
        COGWORKFEATURES.register(eventBus);
    }
}
