package com.kimchifridge.kimchifridgemod.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

public class SinKimChipeulreieogaaitemsayongeulggeutnaemProcedure {
	public static boolean eventResult = true;

	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.igniteForSeconds(15);
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
			_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 60, 3));
			_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 2));
			_entity.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 60, 2));
		}
	}
}