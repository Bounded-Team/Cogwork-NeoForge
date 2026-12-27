/**
 * Contains AI Code
 **/

package com.boundedteam.cogwork.common.utility.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

import java.util.List;
import java.util.Optional;

public class CogworkStratifiedStoneFeature extends Feature<CogworkStratifiedStoneFeature.Config> {
    public CogworkStratifiedStoneFeature(Codec<Config> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<Config> context) {
        Config cfg = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (cfg.minOriginY().isPresent() && origin.getY() < cfg.minOriginY().get()) return false;
        if (cfg.maxOriginY().isPresent() && origin.getY() > cfg.maxOriginY().get()) return false;

        PerlinNoise noise = PerlinNoise.create(random, List.of(0, 1));
        int rx = cfg.horizontalRadius();
        int maxDepth = cfg.maxDepth();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos scratch = new BlockPos.MutableBlockPos();
        boolean placedAny = false;

        for (int dx = -rx; dx <= rx; dx++) {
            for (int dz = -rx; dz <= rx; dz++) {
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;

                double nx = (double) dx / rx;
                double nz = (double) dz / rx;
                double distSq = nx * nx + nz * nz;
                double edgeWarp = noise.getValue(x * 0.09, 0.0, z * 0.09) * 0.45;
                if (distSq + edgeWarp > 1.0) continue;

                int topY = cfg.useSurfaceFloor()
                        ? level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z) - 1
                        : origin.getY();

                if (cfg.minSurfaceY().isPresent() && topY < cfg.minSurfaceY().get()) continue;
                if (cfg.maxSurfaceY().isPresent() && topY > cfg.maxSurfaceY().get()) continue;

                for (int depth = 0; depth <= maxDepth; depth++) {
                    cursor.set(x, topY - depth, z);
                    if (!level.ensureCanWrite(cursor)) continue;

                    BlockState existing = level.getBlockState(cursor);
                    if (!cfg.replaceable().test(existing, random)) continue;

                    boolean touchingWater = isTouchingWater(level, cursor, scratch);
                    double jitter = noise.getValue(x * 0.12, cursor.getY() * 0.14, z * 0.12) * cfg.noiseStrength();
                    double effectiveDepth = depth + jitter;

                    for (LayerRule rule : cfg.layers()) {
                        if (rule.matches(effectiveDepth, touchingWater)) {
                            level.setBlock(cursor, rule.state(), 2);
                            placedAny = true;
                            break;
                        }
                    }
                }
            }
        }
        return placedAny;
    }

    private static boolean isTouchingWater(WorldGenLevel level, BlockPos pos, BlockPos.MutableBlockPos scratch) {
        for (Direction dir : Direction.values()) {
            scratch.setWithOffset(pos, dir);
            if (level.ensureCanWrite(scratch) && level.getBlockState(scratch).is(Blocks.WATER)) {
                return true;
            }
        }
        return false;
    }

    public record LayerRule(
            BlockState state,
            int minDepth,
            int maxDepth,
            boolean requireWaterContact
    ) {
        public static final Codec<LayerRule> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockState.CODEC.fieldOf("state").forGetter(LayerRule::state),
                Codec.intRange(0, 64).optionalFieldOf("min_depth", 0).forGetter(LayerRule::minDepth),
                Codec.intRange(0, 64).optionalFieldOf("max_depth", 64).forGetter(LayerRule::maxDepth),
                Codec.BOOL.optionalFieldOf("require_water_contact", false).forGetter(LayerRule::requireWaterContact)
        ).apply(instance, LayerRule::new));

        boolean matches(double effectiveDepth, boolean touchingWater) {
            if (requireWaterContact && !touchingWater) return false;
            return effectiveDepth >= minDepth && effectiveDepth <= maxDepth;
        }
    }

    public record Config(
            RuleTest replaceable,
            List<LayerRule> layers,
            int horizontalRadius,
            int maxDepth,
            boolean useSurfaceFloor,
            double noiseStrength,
            Optional<Integer> minOriginY,
            Optional<Integer> maxOriginY,
            Optional<Integer> minSurfaceY,
            Optional<Integer> maxSurfaceY
    ) implements FeatureConfiguration {
        public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                RuleTest.CODEC.fieldOf("replaceable").forGetter(Config::replaceable),
                LayerRule.CODEC.listOf().fieldOf("layers").forGetter(Config::layers),
                Codec.intRange(4, 16).fieldOf("horizontal_radius").forGetter(Config::horizontalRadius),
                Codec.intRange(1, 32).fieldOf("max_depth").forGetter(Config::maxDepth),
                Codec.BOOL.optionalFieldOf("use_surface_floor", true).forGetter(Config::useSurfaceFloor),
                Codec.DOUBLE.optionalFieldOf("noise_strength", 2.0).forGetter(Config::noiseStrength),
                Codec.INT.optionalFieldOf("min_origin_y").forGetter(Config::minOriginY),
                Codec.INT.optionalFieldOf("max_origin_y").forGetter(Config::maxOriginY),
                Codec.INT.optionalFieldOf("min_surface_y").forGetter(Config::minSurfaceY),
                Codec.INT.optionalFieldOf("max_surface_y").forGetter(Config::maxSurfaceY)
        ).apply(instance, Config::new));

        public static Config surfaceDeposit(
                RuleTest replaceable,
                List<LayerRule> layers,
                int horizontalRadius,
                int maxDepth,
                int minY,
                int maxY
        ) {
            return new Config(
                    replaceable,
                    layers,
                    horizontalRadius,
                    maxDepth,
                    true,
                    2.0,
                    Optional.of(minY),
                    Optional.of(maxY),
                    Optional.of(minY),
                    Optional.of(maxY)
            );
        }

        public static Config undergroundDeposit(
                RuleTest replaceable,
                List<LayerRule> layers,
                int horizontalRadius,
                int maxDepth
        ) {
            return new Config(
                    replaceable,
                    layers,
                    horizontalRadius,
                    maxDepth,
                    false,
                    2.0,
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty()
            );
        }
    }
}
