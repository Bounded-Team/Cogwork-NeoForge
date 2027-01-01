package com.boundedteam.cogwork.common.properties;

import com.boundedteam.cogwork.common.properties.holder.CogworkMapColor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class CogworkBlockProperties {
    public static BlockBehaviour.Properties mudProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(0.5F, 0.5F)
                .sound(SoundType.MUD)
                .isValidSpawn(CogworkBlockProperties::always)
                .isRedstoneConductor(CogworkBlockProperties::always)
                .isViewBlocking(CogworkBlockProperties::always)
                .isSuffocating(CogworkBlockProperties::always);
    }
    public static BlockBehaviour.Properties nyliumProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(0.4F)
                .sound(SoundType.NYLIUM)
                .randomTicks();
    }
    public static BlockBehaviour.Properties sandProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.SAND)
                .instrument(NoteBlockInstrument.SNARE)
                .strength(0.5F);
    }

    public static BlockBehaviour.Properties mudOreProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BROWN)
                .strength(5.0F)
                .sound(SoundType.PACKED_MUD);
    }
    public static BlockBehaviour.Properties stoneProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.STONE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F);
    }
    public static DropExperienceBlock.Properties dropExperienceStoneProperties(MapColor mapColor) {
        return DropExperienceBlock.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.STONE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F);
    }
    public static DropExperienceBlock.Properties editableDropExperienceStoneProperties(MapColor mapColor, SoundType soundType, NoteBlockInstrument noteBlockInstrument) {
        return DropExperienceBlock.Properties.of()
                .mapColor(mapColor)
                .sound(soundType)
                .instrument(noteBlockInstrument)
                .requiresCorrectToolForDrops();
    }
    public static BlockBehaviour.Properties deepslateProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .sound(SoundType.DEEPSLATE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(3.0F, 6.0F);
    }
    public static BlockBehaviour.Properties blackstoneProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F);
    }
    public static BlockBehaviour.Properties calciteStoneProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.CALCITE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(0.75F);
    }
    public static BlockBehaviour.Properties marbleBlockProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5f, 4.8f);
    }
    public static BlockBehaviour.Properties redOxideStoneBlockProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_RED)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5f, 6.5f);
    }

    public static BlockBehaviour.Properties ironProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
                .sound(SoundType.COPPER);
    }
    public static BlockBehaviour.Properties tinProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(CogworkMapColor.TIN)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
                .sound(SoundType.COPPER);
    }
    public static BlockBehaviour.Properties bronzeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(CogworkMapColor.BRONZE)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
                .sound(SoundType.COPPER);
    }
    public static BlockBehaviour.Properties calciteMetalProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(CogworkMapColor.CALCITE)
                .sound(SoundType.CALCITE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(0.75F);
    }



    public static boolean always(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }

    public static boolean always(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, EntityType<?> entityType) {
        return true;
    }
}
