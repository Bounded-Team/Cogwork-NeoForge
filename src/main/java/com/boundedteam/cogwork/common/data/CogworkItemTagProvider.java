package com.boundedteam.cogwork.common.data;

import com.boundedteam.cogwork.Cogwork;
import com.boundedteam.cogwork.common.item.registry.CogworkItems;
import com.boundedteam.cogwork.common.utility.CogworkTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CogworkItemTagProvider extends ItemTagsProvider {
    public CogworkItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                  CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Cogwork.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(CogworkTags.Items.COPPER_TOOL_MATERIALS)
                .add(Items.COPPER_INGOT);
        tag(CogworkTags.Items.REPAIRS_COPPER_ARMOR)
                .add(Items.COPPER_INGOT);

        tag(ItemTags.SWORDS)
                .add(CogworkItems.COPPER_SWORD.get());
        tag(ItemTags.SHOVELS)
                .add(CogworkItems.COPPER_SHOVEL.get());
        tag(ItemTags.PICKAXES)
                .add(CogworkItems.COPPER_PICKAXE.get());
        tag(ItemTags.AXES)
                .add(CogworkItems.COPPER_AXE.get());
        tag(ItemTags.HOES)
                .add(CogworkItems.COPPER_HOE.get());
    }
}
