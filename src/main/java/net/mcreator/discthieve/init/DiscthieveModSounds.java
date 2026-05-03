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
	public static final DeferredHolder<SoundEvent, SoundEvent> ABRACADABRAGAGA = REGISTRY.register("abracadabragaga", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "abracadabragaga")));
	public static final DeferredHolder<SoundEvent, SoundEvent> YEZZIR = REGISTRY.register("yezzir", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "yezzir")));
	public static final DeferredHolder<SoundEvent, SoundEvent> RAVE = REGISTRY.register("rave", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "rave")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DAWGS = REGISTRY.register("dawgs", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "dawgs")));
	public static final DeferredHolder<SoundEvent, SoundEvent> PUNK = REGISTRY.register("punk", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "punk")));
	public static final DeferredHolder<SoundEvent, SoundEvent> RITE = REGISTRY.register("rite", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "rite")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DANCE = REGISTRY.register("dance", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "dance")));
	public static final DeferredHolder<SoundEvent, SoundEvent> AD = REGISTRY.register("ad", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "ad")));
	public static final DeferredHolder<SoundEvent, SoundEvent> AS = REGISTRY.register("as", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "as")));
	public static final DeferredHolder<SoundEvent, SoundEvent> AV = REGISTRY.register("av", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("discthieve", "av")));
}