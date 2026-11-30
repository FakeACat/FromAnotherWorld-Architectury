package com.adeptclaws.thething.registry;

import com.adeptclaws.thething.TheThing;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
	public static final Item THING_SPAWN_EGG = register("thing_spawn_egg",
			new SpawnEggItem(properties("thing_spawn_egg").spawnEgg(ModEntities.THING)));

	private static Item.Properties properties(String name) {
		return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, TheThing.id(name)));
	}

	private static Item register(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, TheThing.id(name), item);
	}

	public static void init() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> output.accept(THING_SPAWN_EGG));
	}

	private ModItems() {
	}
}
