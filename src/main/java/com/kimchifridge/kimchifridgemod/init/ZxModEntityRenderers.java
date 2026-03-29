/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.kimchifridge.kimchifridgemod.client.renderer.KimchiFridgeRenderer;

@Environment(EnvType.CLIENT)
public class ZxModEntityRenderers {
	public static void clientLoad() {
		EntityRendererRegistry.register(ZxModEntities.KIMCHI_FRIDGE, KimchiFridgeRenderer::new);
	}
}