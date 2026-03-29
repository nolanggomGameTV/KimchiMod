package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import com.kimchifridge.kimchifridgemod.init.ZxModEntities;

public class KimchiFridgeitemRightclickedOnBlockProcedure {
	public static boolean eventResult = true;

	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn_0 = ZxModEntities.KIMCHI_FRIDGE.spawn(_level, BlockPos.containing(x, y + 1, z), EntitySpawnReason.MOB_SUMMONED);
			if (entityToSpawn_0 != null) {
				entityToSpawn_0.setYRot(world.getRandom().nextFloat() * 360F);
			}
		}
	}
}