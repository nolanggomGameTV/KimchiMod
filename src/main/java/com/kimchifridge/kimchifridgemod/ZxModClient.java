package com.kimchifridge.kimchifridgemod;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.kimchifridge.kimchifridgemod.network.ZxModVariables;
import com.kimchifridge.kimchifridgemod.init.ZxModScreens;
import com.kimchifridge.kimchifridgemod.init.ZxModModels;
import com.kimchifridge.kimchifridgemod.init.ZxModMenus;
import com.kimchifridge.kimchifridgemod.init.ZxModEntityRenderers;
import com.kimchifridge.kimchifridgemod.init.ZxModBlocksRenderers;

@Environment(EnvType.CLIENT)
public class ZxModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		ZxModModels.clientLoad();
		ZxModBlocksRenderers.clientLoad();
		ZxModEntityRenderers.clientLoad();
		ZxModScreens.clientLoad();
		ZxModMenus.clientLoad();
		ClientPlayNetworking.registerGlobalReceiver(ZxModVariables.SavedDataSyncMessage.TYPE, ZxModVariables.SavedDataSyncMessage::handleData);
		// Start of user code block mod init
		// End of user code block mod init
	}
	// Start of user code block mod methods
	// End of user code block mod methods
}