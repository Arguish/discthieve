package net.mcreator.discthieve.item;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.discthieve.DiscthieveMod;

public class RiteItem extends Item {
	public RiteItem() {
		super(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "rite"))));
	}
}