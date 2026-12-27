/**
 * Contains AI Code
**/

package com.boundedteam.cogwork.common.utility.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

import java.util.List;

public class CogworkLargeStoneBlobFeature extends Feature<CogworkLargeStoneBlobFeature.Config> {
    public CogworkLargeStoneBlobFeature(Codec<Config> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        Config cfg = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        PerlinNoise noise = PerlinNoise.create(random, List.of(0, 1));
        int rx = cfg.horizontalRadius();
        int ry = cfg.verticalRadius();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        boolean placedAny = false;

        for (int dx = -rx; dx <= rx; dx++) {
            for (int dz = -rx; dz <= rx; dz++) {
                for (int dy = -ry; dy <= ry; dy++) {
                    double nx = (double) dx / rx;
                    double ny = (double) dy / ry;
                    double nz = (double) dz / rx;
                    double distSq = nx * nx + ny * ny + nz * nz;
                    if (distSq > 1.25) continue;

                    cursor.setWithOffset(origin, dx, dy, dz);
                    if (!level.ensureCanWrite(cursor)) continue;

                    double warp = noise.getValue(cursor.getX() * 0.06, cursor.getY() * 0.08, cursor.getZ() * 0.06) * 0.45;
                    if (distSq + warp > 1.0) continue;

                    BlockState existing = level.getBlockState(cursor);
                    if (cfg.target().test(existing, random)) {
                        level.setBlock(cursor, cfg.state(), 2);
                        placedAny = true;
                    }
                }
            }
        }
        return placedAny;
    }

    public record Config(
            RuleTest target,
            BlockState state,
            int horizontalRadius,
            int verticalRadius
    ) implements FeatureConfiguration {
        public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                RuleTest.CODEC.fieldOf("target").forGetter(Config::target),
                BlockState.CODEC.fieldOf("state").forGetter(Config::state),
                Codec.intRange(4, 32).fieldOf("horizontal_radius").forGetter(Config::horizontalRadius),
                Codec.intRange(4, 24).fieldOf("vertical_radius").forGetter(Config::verticalRadius)
        ).apply(instance, Config::new));
    }
}
