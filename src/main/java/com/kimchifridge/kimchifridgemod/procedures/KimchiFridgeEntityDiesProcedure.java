package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.entity.Entity;

public class KimchiFridgeEntityDiesProcedure {
	public static boolean eventResult = true;

	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!entity.level().isClientSide()) {
			entity.discard();
		}
	}
}