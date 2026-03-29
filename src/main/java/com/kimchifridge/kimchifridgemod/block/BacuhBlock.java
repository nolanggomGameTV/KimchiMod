package com.kimchifridge.kimchifridgemod.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.kimchifridge.kimchifridgemod.init.ZxModBlocks;

public class BacuhBlock extends Block {
	private static final VoxelShape SHAPE = Shapes.or(box(6, 0, 5, 12, 7, 11), box(10, 7, 9, 12, 10, 11), box(8, 7, 9, 10, 11, 11), box(6, 7, 9, 8, 10, 11), box(8, 7, 5.1, 10, 11, 7.1), box(10, 7, 5.1, 12, 10, 7.1), box(6, 7, 5.1, 8, 10, 7.1),
			box(6, 7, 7, 8, 11, 9), box(10, 7, 7, 12, 11, 9), box(8, 7, 7, 10, 12, 9));

	public BacuhBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GRAVEL).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
	}

	@Environment(EnvType.CLIENT)
	public static void registerRenderLayer() {
		BlockRenderLayerMap.putBlock(ZxModBlocks.BACUH, ChunkSectionLayer.CUTOUT);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}
}