/**
 * Contains AI Code
**/

package com.boundedteam.cogwork.common.utility.feature;

import com.mojang.serialization.Codec;
import com.boundedteam.cogwork.common.utility.config.CogworkTagOreConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class CogworkTagOreFeature extends Feature<CogworkTagOreConfig> {
    public CogworkTagOreFeature(Codec<CogworkTagOreConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CogworkTagOreConfig> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        CogworkTagOreConfig config = context.config();

        HolderSet.Named<Block> holders = level.registryAccess()
                .registryOrThrow(Registries.BLOCK)
                .getTag(config.outputTag())
                .orElse(null);

        if (holders == null || holders.size() == 0) {
            return false;
        }

        BlockPos origin = context.origin();
        boolean placedAny = false;

        for (int i = 0; i < config.tries(); i++) {
            int dx = random.nextInt(5) - 2;
            int dy = random.nextInt(3) - 1;
            int dz = random.nextInt(5) - 2;
            BlockPos pos = origin.offset(dx, dy, dz);

            BlockState currentState = level.getBlockState(pos);
            if (config.target().test(currentState, random)) {
                Holder<Block> chosenHolder = holders.get(random.nextInt(holders.size()));
                level.setBlock(pos, chosenHolder.value().defaultBlockState(), 2);
                placedAny = true;
            }
        }

        return placedAny;
    }
}