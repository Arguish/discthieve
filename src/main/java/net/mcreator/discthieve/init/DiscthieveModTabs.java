/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.discthieve.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.discthieve.DiscthieveMod;

@EventBusSubscriber
public class DiscthieveModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DiscthieveMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DISC_THIEVE = REGISTRY.register("disc_thieve",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.discthieve.disc_thieve")).icon(() -> new ItemStack(DiscthieveModItems.ABRACADABRA.get())).displayItems((parameters, tabData) -> {
				tabData.accept(DiscthieveModItems.ABRACADABRA.get());
				tabData.accept(DiscthieveModItems.DANCE.get());
				tabData.accept(DiscthieveModItems.RITE.get());
				tabData.accept(DiscthieveModItems.PUNK.get());
				tabData.accept(DiscthieveModItems.DAWGS.get());
				tabData.accept(DiscthieveModItems.RAVE.get());
				tabData.accept(DiscthieveModItems.YEZZIR.get());
				tabData.accept(DiscthieveModItems.RANDOM_DISC.get());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(DiscthieveModItems.ANDREA_SPAWN_EGG.get());
		}
	}
}