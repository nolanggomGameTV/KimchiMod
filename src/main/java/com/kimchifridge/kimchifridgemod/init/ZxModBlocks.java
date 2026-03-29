/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

import com.kimchifridge.kimchifridgemod.block.BacuhBlock;
import com.kimchifridge.kimchifridgemod.ZxMod;

public class ZxModBlocks {
	public static Block BACUH;

	public static void load() {
		BACUH = register("bacuh", BacuhBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> B register(String name, Function<BlockBehaviour.Properties, B> supplier) {
		return (B) Blocks.register(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, name)), (Function<BlockBehaviour.Properties, Block>) supplier, BlockBehaviour.Properties.of());
	}
}