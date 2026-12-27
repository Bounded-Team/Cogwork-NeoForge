/**
 * Contains AI Code
 **/

package com.boundedteam.cogwork.common.utility.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.List;

public record CogworkNbtConfig(List<ResourceLocation> structures) implements FeatureConfiguration {
    public static final Codec<CogworkNbtConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ResourceLocation.CODEC.listOf().fieldOf("structures").forGetter(CogworkNbtConfig::structures)
            ).apply(instance, CogworkNbtConfig::new)
    );
}
