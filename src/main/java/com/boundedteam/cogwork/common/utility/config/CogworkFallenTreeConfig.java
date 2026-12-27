/**
 * Contains AI Code
 **/

package com.boundedteam.cogwork.common.utility.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;

import java.util.List;

public record CogworkFallenTreeConfig(
        BlockStateProvider trunkProvider,
        IntProvider logLength,
        List<TreeDecorator> logDecorators
) implements FeatureConfiguration {

    public static final Codec<CogworkFallenTreeConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockStateProvider.CODEC.fieldOf("trunk_provider").forGetter(CogworkFallenTreeConfig::trunkProvider),
                    IntProvider.CODEC.fieldOf("log_length").forGetter(CogworkFallenTreeConfig::logLength),
                    TreeDecorator.CODEC.listOf().fieldOf("log_decorators").forGetter(CogworkFallenTreeConfig::logDecorators)
            ).apply(instance, CogworkFallenTreeConfig::new)
    );
}
