/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.kimchifridge.kimchifridgemod.block.BacuhBlock;

@Environment(EnvType.CLIENT)
public class ZxModBlocksRenderers {
	public static void clientLoad() {
		BacuhBlock.registerRenderLayer();
	}
	// Start of user code block custom block renderers
	// End of user code block custom block renderers
}