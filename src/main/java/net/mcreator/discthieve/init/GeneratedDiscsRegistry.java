package net.mcreator.discthieve.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;

import net.mcreator.discthieve.DiscthieveMod;

import java.util.ArrayList;
import java.util.List;

public final class GeneratedDiscsRegistry {
	private GeneratedDiscsRegistry() {
	}

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DiscthieveMod.MODID);
	public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, DiscthieveMod.MODID);
	private static final List<DeferredItem<Item>> GENERATED_DISC_ITEMS = new ArrayList<>();

	static {
		GENERATED_DISC_ITEMS.add(ITEMS.register("road_trip_loop_1", () -> new Item(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "road_trip_loop_1"))))));
		SOUNDS.register("road_trip_loop_1", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "road_trip_loop_1")));
	}

	public static void register(IEventBus modEventBus) {
		ITEMS.register(modEventBus);
		SOUNDS.register(modEventBus);
		modEventBus.addListener(GeneratedDiscsRegistry::addToCreativeTab);
	}

	private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == DiscthieveModTabs.DISC_THIEVE.getKey()) {
			for (DeferredItem<Item> deferredItem : GENERATED_DISC_ITEMS) {
				event.accept(deferredItem.get());
			}
		}
	}
}
