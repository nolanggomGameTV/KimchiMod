package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.player.LocalPlayer;

import com.kimchifridge.kimchifridgemod.entity.KimchiFridgeEntity;

public class KimchiFridgeRightclickedOnEntityProcedure {
	public static boolean eventResult = true;

	public static void execute(Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((entity instanceof KimchiFridgeEntity _datEntL0 && _datEntL0.getEntityData().get(KimchiFridgeEntity.DATA_Open)) == false) {
			if (entity instanceof KimchiFridgeEntity _datEntSetL)
				_datEntSetL.getEntityData().set(KimchiFridgeEntity.DATA_Open, true);
			if (entity instanceof KimchiFridgeEntity _datEntSetL)
				_datEntSetL.getEntityData().set(KimchiFridgeEntity.DATA_Close, false);
		} else if ((entity instanceof KimchiFridgeEntity _datEntL3 && _datEntL3.getEntityData().get(KimchiFridgeEntity.DATA_Open)) == true) {
			if (entity instanceof KimchiFridgeEntity _datEntSetL)
				_datEntSetL.getEntityData().set(KimchiFridgeEntity.DATA_Close, true);
			if (entity instanceof KimchiFridgeEntity _datEntSetL)
				_datEntSetL.getEntityData().set(KimchiFridgeEntity.DATA_Open, false);
		}
		if ((entity instanceof KimchiFridgeEntity _datEntL6 && _datEntL6.getEntityData().get(KimchiFridgeEntity.DATA_Close)) == true) {
			if (sourceentity instanceof LocalPlayer _player) {
				_player.closeContainer();
			}
		}
	}
}