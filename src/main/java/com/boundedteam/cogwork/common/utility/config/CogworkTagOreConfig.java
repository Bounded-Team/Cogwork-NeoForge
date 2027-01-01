/**
 * Contains AI Code
**/
package com.boundedteam.cogwork.common.utility.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public record CogworkTagOreConfig(RuleTest target, TagKey<Block> outputTag, int tries) implements FeatureConfiguration {
    public static final MapCodec<CogworkTagOreConfig> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RuleTest.CODEC.fieldOf("target").forGetter(CogworkTagOreConfig::target),
            TagKey.codec(Registries.BLOCK).fieldOf("output_tag").forGetter(CogworkTagOreConfig::outputTag),
            Codec.INT.fieldOf("tries").forGetter(CogworkTagOreConfig::tries)
    ).apply(instance, CogworkTagOreConfig::new));
}