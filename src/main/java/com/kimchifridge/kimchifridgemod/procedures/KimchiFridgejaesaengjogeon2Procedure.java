package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.entity.Entity;

import com.kimchifridge.kimchifridgemod.entity.KimchiFridgeEntity;

public class KimchiFridgejaesaengjogeon2Procedure {
	public static boolean eventResult = true;

	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof KimchiFridgeEntity _datEntL0 && _datEntL0.getEntityData().get(KimchiFridgeEntity.DATA_Close);
	}
}