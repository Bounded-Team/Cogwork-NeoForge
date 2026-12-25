package com.boundedteam.cogwork.common.data;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.data.lang.CogworkDeutschLanguageProvider;
import com.boundedteam.cogwork.common.data.lang.CogworkEnglishLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Cogwork.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new CogworkRecipeProvider(packOutput, lookupProvider));

        BlockTagsProvider blockTagsProvider = new CogworkBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new CogworkItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

        generator.addProvider(event.includeClient(), new CogworkItemModelProvider(packOutput, existingFileHelper));

        generator.addProvider(event.includeClient(), new CogworkEnglishLanguageProvider(packOutput, "en_us"));
        generator.addProvider(event.includeClient(), new CogworkDeutschLanguageProvider(packOutput, "de_de"));
    }
}
