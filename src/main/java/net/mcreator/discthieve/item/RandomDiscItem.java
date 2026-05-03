package net.mcreator.discthieve.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.discthieve.procedures.RandomDiscOnPlayerStoppedUsingProcedure;

public class RandomDiscItem extends Item {
	public RandomDiscItem() {
		super(new Item.Properties());
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		RandomDiscOnPlayerStoppedUsingProcedure.execute(world, entity, ar.getObject());
		return ar;
	}
}