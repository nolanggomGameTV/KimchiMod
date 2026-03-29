package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import com.kimchifridge.kimchifridgemod.init.ZxModMenus;
import com.kimchifridge.kimchifridgemod.init.ZxModItems;
import com.kimchifridge.kimchifridgemod.ZxMod;

public class Slot7Procedure {
	public static boolean eventResult = true;

	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof ZxModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(6).getItem() : ItemStack.EMPTY).getItem() == ZxModItems.KIMCHI) {
			ZxMod.queueServerWork(Mth.nextInt(RandomSource.create(), 40, 100), () -> {
				if (entity instanceof Player _player && _player.containerMenu instanceof ZxModMenus.MenuAccessor _menu) {
					ItemStack _setstack5 = new ItemStack(ZxModItems.SIN_KIM_CHI).copy();
					_setstack5.setCount((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof ZxModMenus.MenuAccessor _menu3 ? _menu3.getSlots().get(6).getItem() : ItemStack.EMPTY).getCount());
					_menu.getSlots().get(6).set(_setstack5);
					_player.containerMenu.broadcastChanges();
				}
			});
		}
	}
}