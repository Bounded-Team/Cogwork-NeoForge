package com.boundedteam.cogwork.common.item.registry;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.item.CogworkArmourMaterials;
import com.boundedteam.cogwork.common.item.CogworkToolMaterials;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CogworkItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Cogwork.MOD_ID);

    public static final DeferredItem<Item> COPPER_NUGGET = ITEMS.register(
            "copper_nugget",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<SwordItem> COPPER_SWORD = ITEMS.register(
            "copper_sword",
            () -> new SwordItem(CogworkToolMaterials.COPPER, new Item.Properties()
                    .attributes(SwordItem.createAttributes(CogworkToolMaterials.COPPER, 3.0f, -2.4f))));
    public static final DeferredItem<ShovelItem> COPPER_SHOVEL = ITEMS.register(
            "copper_shovel",
            () -> new ShovelItem(CogworkToolMaterials.COPPER, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(CogworkToolMaterials.COPPER, 1.5f, -3.0f))));
    public static final DeferredItem<PickaxeItem> COPPER_PICKAXE = ITEMS.register(
            "copper_pickaxe",
            () -> new PickaxeItem(CogworkToolMaterials.COPPER, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(CogworkToolMaterials.COPPER, 1.0f, -2.8f))));
    public static final DeferredItem<AxeItem> COPPER_AXE = ITEMS.register(
            "copper_axe",
            () -> new AxeItem(CogworkToolMaterials.COPPER, new Item.Properties()
                    .attributes(AxeItem.createAttributes(CogworkToolMaterials.COPPER, 7.0f, -3.2f))));
    public static final DeferredItem<HoeItem> COPPER_HOE = ITEMS.register(
            "copper_hoe",
            () -> new HoeItem(CogworkToolMaterials.COPPER, new Item.Properties()
                    .attributes(HoeItem.createAttributes(CogworkToolMaterials.COPPER, -1.0f, -2.0f))));

    public static final DeferredItem<ArmorItem> COPPER_HELMET = ITEMS.register(
            "copper_helmet",
            () -> new ArmorItem(CogworkArmourMaterials.COPPER_ARMOR_MATERIAL, ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(11))));
    public static final DeferredItem<ArmorItem> COPPER_CHESTPLATE = ITEMS.register(
            "copper_chestplate",
            () -> new ArmorItem(CogworkArmourMaterials.COPPER_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(16))));
    public static final DeferredItem<ArmorItem> COPPER_LEGGINGS = ITEMS.register(
            "copper_leggings",
            () -> new ArmorItem(CogworkArmourMaterials.COPPER_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(15))));
    public static final DeferredItem<ArmorItem> COPPER_BOOTS = ITEMS.register(
            "copper_boots",
            () -> new ArmorItem(CogworkArmourMaterials.COPPER_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(13))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
