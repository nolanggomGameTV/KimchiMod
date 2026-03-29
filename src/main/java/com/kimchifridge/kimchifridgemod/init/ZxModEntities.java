/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

import com.kimchifridge.kimchifridgemod.entity.KimchiFridgeEntity;
import com.kimchifridge.kimchifridgemod.ZxMod;

public class ZxModEntities {
	public static EntityType<KimchiFridgeEntity> KIMCHI_FRIDGE = register("kimchi_fridge", EntityType.Builder.<KimchiFridgeEntity>of(KimchiFridgeEntity::new, MobCategory.MONSTER).clientTrackingRange(64).updateInterval(3).fireImmune()

			.sized(0.6f, 1.8f));

	public static void load() {
		init();
		registerAttributes();
	}

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> EntityType<T> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, registryname),
				(EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, registryname))));
	}

	public static void init() {
	}

	public static void registerAttributes() {
		FabricDefaultAttributeRegistry.register(KIMCHI_FRIDGE, KimchiFridgeEntity.createAttributes());
	}
}