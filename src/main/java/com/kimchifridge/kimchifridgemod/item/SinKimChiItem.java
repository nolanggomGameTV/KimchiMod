package com.kimchifridge.kimchifridgemod.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import com.kimchifridge.kimchifridgemod.procedures.SinKimChipeulreieogaaitemsayongeulggeutnaemProcedure;

public class SinKimChiItem extends Item {
	public SinKimChiItem(Item.Properties properties) {
		super(properties.durability(10).food((new FoodProperties.Builder()).nutrition(4).saturationModifier(0.3f).build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		SinKimChipeulreieogaaitemsayongeulggeutnaemProcedure.execute(entity);
		return retval;
	}
}