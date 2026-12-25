package com.boundedteam.cogwork.common.item;

import com.boundedteam.cogwork.common.utility.CogworkTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class CogworkToolMaterials {
    public static final Tier COPPER = new SimpleTier(CogworkTags.Blocks.INCORRECT_FOR_COPPER_TOOL,
            190, 5.0F, 1.0F, 13, () -> Ingredient.of(CogworkTags.Items.COPPER_TOOL_MATERIALS));
}
