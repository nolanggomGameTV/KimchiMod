/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.kimchifridge.kimchifridgemod.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

import com.kimchifridge.kimchifridgemod.item.SinKimChiItem;
import com.kimchifridge.kimchifridgemod.item.KimchiItem;
import com.kimchifridge.kimchifridgemod.item.KimchiFridgeitemItem;
import com.kimchifridge.kimchifridgemod.item.CabbageItem;
import com.kimchifridge.kimchifridgemod.ZxMod;

public class ZxModItems {
	public static Item KIMCHI;
	public static Item SIN_KIM_CHI;
	public static Item KIMCHI_FRIDGEITEM;
	public static Item CABBAGE;
	public static Item BACUH;

	public static void load() {
		KIMCHI = register("kimchi", KimchiItem::new);
		SIN_KIM_CHI = register("sin_kim_chi", SinKimChiItem::new);
		KIMCHI_FRIDGEITEM = register("kimchi_fridgeitem", KimchiFridgeitemItem::new);
		CABBAGE = register("cabbage", CabbageItem::new);
		BACUH = block(ZxModBlocks.BACUH, "bacuh");
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}

	private static Item block(Block block, String name) {
		return block(block, name, new Item.Properties());
	}

	private static Item block(Block block, String name, Item.Properties properties) {
		return Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZxMod.MODID, name)), prop -> new BlockItem(block, prop), properties);
	}
}