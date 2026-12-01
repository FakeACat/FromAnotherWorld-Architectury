package com.adeptclaws.thething.client;

import com.adeptclaws.thething.TheThing;
import com.adeptclaws.thething.entity.ThingEntity;
import com.adeptclaws.thething.registry.ModEntities;
import mod.azure.azurelib.simple.AzSimple;
import mod.azure.azurelib.simple.AzSimpleConfig;
import mod.azure.azurelib.simple.AzSimpleEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheThingClient implements ClientModInitializer {
	// Model, texture and animations come from Blockbench files under assets/thething/
	// (geo/entity/thing.geo.json, textures/entity/thing.png, animations/entity/thing.animation.json).
	private static final AzSimpleConfig.EntityBuilder<ThingEntity> THING_VISUALS = AzSimple.<ThingEntity>entity(TheThing.id("thing"))
			.model(TheThing.id("geo/entity/thing.geo.json"))
			.texture(TheThing.id("textures/entity/thing.png"))
			.animations(TheThing.id("animations/entity/thing.animation.json"))
			.idle("idle")
			.walk("walk")
			.shadow(0.5F);

	@Override
	public void onInitializeClient() {
		EntityRenderers.register(ModEntities.THING, context -> new AzSimpleEntityRenderer<>(context, THING_VISUALS));
	}
}
