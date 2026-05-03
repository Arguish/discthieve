/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.discthieve.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.discthieve.DiscthieveMod;

public class DiscthieveModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, DiscthieveMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> AD = REGISTRY.register("ad", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "ad")));
	public static final DeferredHolder<SoundEvent, SoundEvent> AS = REGISTRY.register("as", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "as")));
	public static final DeferredHolder<SoundEvent, SoundEvent> AV = REGISTRY.register("av", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "av")));
}