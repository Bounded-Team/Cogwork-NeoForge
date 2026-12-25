package com.boundedteam.cogwork.common.utility;

import com.boundedteam.cogwork.Cogwork;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CogworkSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Cogwork.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> ARMOR_EQUIP_COPPER = SOUND_EVENTS.register(
            "equip_copper",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Cogwork.MOD_ID, "item.armor.equip_copper")));

}

