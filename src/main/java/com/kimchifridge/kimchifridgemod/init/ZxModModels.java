/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.kimchifridge.kimchifridgemod.client.model.*;

@Environment(EnvType.CLIENT)
public class ZxModModels {
	public static void clientLoad() {
		EntityModelLayerRegistry.registerModelLayer(Modelc7.LAYER_LOCATION, Modelc7::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc.LAYER_LOCATION, Modelc::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc4.LAYER_LOCATION, Modelc4::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc8.LAYER_LOCATION, Modelc8::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelkimchifridge.LAYER_LOCATION, Modelkimchifridge::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc2.LAYER_LOCATION, Modelc2::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc3.LAYER_LOCATION, Modelc3::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc6.LAYER_LOCATION, Modelc6::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(Modelc5.LAYER_LOCATION, Modelc5::createBodyLayer);
	}
}