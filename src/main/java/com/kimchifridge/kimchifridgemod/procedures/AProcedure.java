package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import com.kimchifridge.kimchifridgemod.network.ZxModVariables;
import com.kimchifridge.kimchifridgemod.event.PlayerEvents;

public class AProcedure {
	public static boolean eventResult = true;

	public AProcedure() {
		PlayerEvents.END_PLAYER_TICK.register(entity -> {
			execute(entity.level(), entity);
		});
	}

	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if ((entity.getLookAngle()).z() > (entity.getLookAngle()).x()) {
			if ((entity.getLookAngle()).z() > 0) {
				ZxModVariables.WorldVariables.get(world).faecding = 3;
				ZxModVariables.WorldVariables.get(world).markSyncDirty();
			} else {
				ZxModVariables.WorldVariables.get(world).faecding = 1;
				ZxModVariables.WorldVariables.get(world).markSyncDirty();
			}
		} else if (true) {
			if ((entity.getLookAngle()).x() > 0) {
				ZxModVariables.WorldVariables.get(world).faecding = 4;
				ZxModVariables.WorldVariables.get(world).markSyncDirty();
			} else {
				ZxModVariables.WorldVariables.get(world).faecding = 2;
				ZxModVariables.WorldVariables.get(world).markSyncDirty();
			}
		}
	}
}