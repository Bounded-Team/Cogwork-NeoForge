package com.boundedteam.cogwork;

import com.boundedteam.cogwork.common.item.registry.CogworkItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CogworkCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Cogwork.MOD_ID);

    /**
    public static final Supplier<CreativeModeTab> EXAMPLE_MOD = CREATIVE_MODE_TABS.register("examplemod",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.examplemod"))
                    .icon(() -> new ItemStack(ExampleItems.EXAMPLE_ITEM.get()))
                    .displayItems(((parameters, output) -> {
                        output.accept(ExampleItems.EXAMPLE_ITEM.get());
                        output.accept(ExampleBlocks.EXAMPLE_BLOCK.get());
                    })).build());
    **/

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
//            event.accept(ExampleItems.EXAMPLE_ITEM);
//            event.accept(ExampleBlocks.EXAMPLE_BLOCK);
            event.insertAfter(
                    Items.STONE_SWORD.getDefaultInstance(),
                    CogworkItems.COPPER_SWORD.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    Items.STONE_AXE.getDefaultInstance(),
                    CogworkItems.COPPER_AXE.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    Items.LEATHER_BOOTS.getDefaultInstance(),
                    CogworkItems.COPPER_HELMET.get().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_HELMET.get().getDefaultInstance(),
                    CogworkItems.COPPER_CHESTPLATE.get().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_CHESTPLATE.get().getDefaultInstance(),
                    CogworkItems.COPPER_LEGGINGS.get().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_LEGGINGS.get().getDefaultInstance(),
                    CogworkItems.COPPER_BOOTS.get().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.insertAfter(
                    Items.STONE_HOE.getDefaultInstance(),
                    CogworkItems.COPPER_SHOVEL.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_SHOVEL.get().asItem().getDefaultInstance(),
                    CogworkItems.COPPER_PICKAXE.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_PICKAXE.get().asItem().getDefaultInstance(),
                    CogworkItems.COPPER_AXE.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    CogworkItems.COPPER_AXE.get().asItem().getDefaultInstance(),
                    CogworkItems.COPPER_HOE.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.insertAfter(
                    Items.IRON_NUGGET.getDefaultInstance(),
                    CogworkItems.COPPER_NUGGET.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
