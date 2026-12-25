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

public record CogworkWoodBlockSetType(String name, boolean canOpenByHand, boolean canOpenByWindCharge, boolean canButtonBeActivatedByArrows, PressurePlateSensitivity pressurePlateSensitivity, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateClickOff, SoundEvent pressurePlateClickOn, SoundEvent buttonClickOff, SoundEvent buttonClickOn) {
    public static final Map<String, CogworkWoodBlockSetType> TYPES = new Object2ObjectArrayMap();
    public static final Codec<CogworkWoodBlockSetType> CODEC = Codec.stringResolver(CogworkWoodBlockSetType::name, TYPES::get);

    public static final CogworkWoodBlockSetType ASPEN;
    public static final CogworkWoodBlockSetType LAVENDER_PINE;


    public CogworkWoodBlockSetType(String p_272860_) {
        this(p_272860_, true, true, true, PressurePlateSensitivity.EVERYTHING, SoundType.WOOD, SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN, SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundEvents.WOODEN_BUTTON_CLICK_OFF, SoundEvents.WOODEN_BUTTON_CLICK_ON);
    }

    public static CogworkWoodBlockSetType register(CogworkWoodBlockSetType value) {
        TYPES.put(value.name, value);
        return value;
    }

    public static Stream<CogworkWoodBlockSetType> values() {
        return TYPES.values().stream();
    }

    static {
        ASPEN = register(new CogworkWoodBlockSetType("aspen"));
        LAVENDER_PINE = register(new CogworkWoodBlockSetType("lavender_pine"));
//        CHERRY = register(new CogworkWoodBlockSetType("cherry", true, true, true, RCPBlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.CHERRY_WOOD, SoundEvents.CHERRY_WOOD_DOOR_CLOSE, SoundEvents.CHERRY_WOOD_DOOR_OPEN, SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON));
    }

    public static enum PressurePlateSensitivity {
        EVERYTHING,
        MOBS;

        private PressurePlateSensitivity() {
        }
    }
}
