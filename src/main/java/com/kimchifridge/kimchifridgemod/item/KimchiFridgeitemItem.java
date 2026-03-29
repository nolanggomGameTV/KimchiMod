package com.kimchifridge.kimchifridgemod.item;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionResult;

import com.kimchifridge.kimchifridgemod.procedures.KimchiFridgeitemRightclickedOnBlockProcedure;

public class KimchiFridgeitemItem extends Item {
	public KimchiFridgeitemItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		KimchiFridgeitemRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ());
		return InteractionResult.SUCCESS;
	}
}