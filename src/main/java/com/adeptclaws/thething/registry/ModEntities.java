package com.adeptclaws.thething.registry;

import com.adeptclaws.thething.TheThing;
import com.adeptclaws.thething.entity.ThingEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
	public static final EntityType<ThingEntity> THING = register("thing",
			EntityType.Builder.of(ThingEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8));

	private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, TheThing.id(name));
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
	}

	public static void init() {
		FabricDefaultAttributeRegistry.register(THING, ThingEntity.createAttributes());
	}

	private ModEntities() {
	}
}
