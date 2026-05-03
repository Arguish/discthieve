package net.mcreator.discthieve.item;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.discthieve.DiscthieveMod;

public class YezzirItem extends Item {
	public YezzirItem() {
		super(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(DiscthieveMod.MODID, "yezzir"))));
	}
}