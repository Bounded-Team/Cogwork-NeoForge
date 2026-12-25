package com.boundedteam.cogwork.common.properties;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class CogworkItemProperties {
    public static Item.Properties cutFood(FoodProperties foodProperties) {
        return new Item.Properties()
                .food(foodProperties);
    }
    public static Item.Properties dishItem (FoodProperties foodProperties) {
        return new Item.Properties()
                .food(foodProperties);
    }
}
