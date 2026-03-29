package com.kimchifridge.kimchifridgemod.network;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import com.kimchifridge.kimchifridgemod.procedures.*;
import com.kimchifridge.kimchifridgemod.ZxMod;

public record KimCkhiFridgeGUISlotMessage(int slotID, int x, int y, int z, int changeType, int meta) implements CustomPacketPayload {
	public static final Type<KimCkhiFridgeGUISlotMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, "kim_ckhi_fridge_gui_slots"));
	public static final StreamCodec<RegistryFriendlyByteBuf, KimCkhiFridgeGUISlotMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, KimCkhiFridgeGUISlotMessage message) -> {
		buffer.writeInt(message.slotID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
		buffer.writeInt(message.changeType);
		buffer.writeInt(message.meta);
	}, (RegistryFriendlyByteBuf buffer) -> new KimCkhiFridgeGUISlotMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<KimCkhiFridgeGUISlotMessage> type() {
		return TYPE;
	}

	public static void handleData(final KimCkhiFridgeGUISlotMessage message, final ServerPlayNetworking.Context context) {
		context.server().execute(() -> handleSlotAction(context.player(), message.slotID, message.changeType, message.meta, message.x, message.y, message.z));
	}

	public static void handleSlotAction(Player entity, int slot, int changeType, int meta, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (slot == 0 && changeType == 0) {

			Slot1Procedure.execute(world, entity);
		}
		if (slot == 1 && changeType == 0) {

			Slot2Procedure.execute(world, entity);
		}
		if (slot == 2 && changeType == 0) {

			Slot3Procedure.execute(world, entity);
		}
		if (slot == 3 && changeType == 0) {

			Slot4Procedure.execute(world, entity);
		}
		if (slot == 4 && changeType == 0) {

			Slot5Procedure.execute(world, entity);
		}
		if (slot == 5 && changeType == 0) {

			Slot6Procedure.execute(world, entity);
		}
		if (slot == 6 && changeType == 0) {

			Slot7Procedure.execute(world, entity);
		}
		if (slot == 7 && changeType == 0) {

			Slot8Procedure.execute(world, entity);
		}
	}
}