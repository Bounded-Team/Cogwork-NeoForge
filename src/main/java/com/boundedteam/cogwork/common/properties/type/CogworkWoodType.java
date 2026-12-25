//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.boundedteam.cogwork.common.properties.type;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

import java.util.Map;
import java.util.stream.Stream;

public record CogworkWoodType(String name, CogworkWoodBlockSetType setType, SoundType soundType, SoundType hangingSignSoundType, SoundEvent fenceGateClose, SoundEvent fenceGateOpen) {
    public static final Map<String, CogworkWoodType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<CogworkWoodType> CODEC  = Codec.stringResolver(CogworkWoodType::name, TYPES::get);

    public static final CogworkWoodType ASPEN;
    public static final CogworkWoodType LAVENDER_PINE;

    public CogworkWoodType(String p_273766_, CogworkWoodBlockSetType p_273104_) {
        this(p_273766_, p_273104_, SoundType.WOOD, SoundType.HANGING_SIGN, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
    }

    public static CogworkWoodType register(CogworkWoodType woodType) {
        TYPES.put(woodType.name(), woodType);
        return woodType;
    }

    public static Stream<CogworkWoodType> values() {
        return TYPES.values().stream();
    }

    static {
        ASPEN = register(new CogworkWoodType("aspen", CogworkWoodBlockSetType.ASPEN));
        LAVENDER_PINE = register(new CogworkWoodType("lavender_pine", CogworkWoodBlockSetType.LAVENDER_PINE));
//        CHERRY = register(new CogworkWoodType("cherry", BlockSetType.CHERRY, SoundType.CHERRY_WOOD, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN));
    }
}
