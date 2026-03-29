package com.kimchifridge.kimchifridgemod.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import com.kimchifridge.kimchifridgemod.procedures.KimchipeulreieogaaitemsayongeulggeutnaemProcedure;

public class KimchiItem extends Item {
	public KimchiItem(Item.Properties properties) {
		super(properties.durability(10).food((new FoodProperties.Builder()).nutrition(4).saturationModifier(0.3f).alwaysEdible().build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		KimchipeulreieogaaitemsayongeulggeutnaemProcedure.execute(entity);
		return retval;
	}
}