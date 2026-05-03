/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.discthieve.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.item.Item;

import net.mcreator.discthieve.item.*;
import net.mcreator.discthieve.DiscthieveMod;

public class DiscthieveModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(DiscthieveMod.MODID);
	public static final DeferredItem<Item> ABRACADABRA;
	public static final DeferredItem<Item> DANCE;
	public static final DeferredItem<Item> RITE;
	public static final DeferredItem<Item> PUNK;
	public static final DeferredItem<Item> DAWGS;
	public static final DeferredItem<Item> RAVE;
	public static final DeferredItem<Item> YEZZIR;
	public static final DeferredItem<Item> RANDOM_DISC;
	public static final DeferredItem<Item> ANDREA_SPAWN_EGG;
	static {
		ABRACADABRA = REGISTRY.register("abracadabra", AbracadabraItem::new);
		DANCE = REGISTRY.register("dance", DanceItem::new);
		RITE = REGISTRY.register("rite", RiteItem::new);
		PUNK = REGISTRY.register("punk", PunkItem::new);
		DAWGS = REGISTRY.register("dawgs", DawgsItem::new);
		RAVE = REGISTRY.register("rave", RaveItem::new);
		YEZZIR = REGISTRY.register("yezzir", YezzirItem::new);
		RANDOM_DISC = REGISTRY.register("random_disc", RandomDiscItem::new);
		ANDREA_SPAWN_EGG = REGISTRY.register("andrea_spawn_egg", () -> new DeferredSpawnEggItem(DiscthieveModEntities.ANDREA, -65281, -13434829, new Item.Properties()));
	}
	// Start of user code block custom items
	// End of user code block custom items
}