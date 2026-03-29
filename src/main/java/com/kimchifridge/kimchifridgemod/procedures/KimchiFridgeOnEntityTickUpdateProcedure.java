package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class KimchiFridgeOnEntityTickUpdateProcedure {
	public static boolean eventResult = true;

	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE)) {
			_livingEntity0.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1000);
		}
	}
}