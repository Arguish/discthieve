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
	public static final DeferredItem<Item> RANDOM_DISC;
	public static final DeferredItem<Item> ANDREA_SPAWN_EGG;
	static {
		RANDOM_DISC = REGISTRY.register("random_disc", RandomDiscItem::new);
		ANDREA_SPAWN_EGG = REGISTRY.register("andrea_spawn_egg", () -> new DeferredSpawnEggItem(DiscthieveModEntities.ANDREA, -65281, -13434829, new Item.Properties()));
	}
	// Start of user code block custom items
	// End of user code block custom items
}