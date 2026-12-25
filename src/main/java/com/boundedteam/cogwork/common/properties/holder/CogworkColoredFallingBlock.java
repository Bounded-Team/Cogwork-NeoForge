package com.boundedteam.cogwork.common.properties.holder;

import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.UnknownNullability;

public class CogworkColoredFallingBlock extends ColoredFallingBlock {
    public CogworkColoredFallingBlock(@UnknownNullability MapColor mapColor, Properties properties) {
        super(new ColorRGBA(mapColor.col), properties);
    }
}