package com.kimchifridge.kimchifridgemod.client.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelkimchifridge extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("zx", "modelkimchifridge"), "main");
	public final ModelPart bone;
	public final ModelPart Door;

	public Modelkimchifridge(ModelPart root) {
		super(root);
		this.bone = root.getChild("bone");
		this.Door = root.getChild("Door");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone = partdefinition.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(0, 0).addBox(7.0F, -38.0F, -6.0F, 1.0F, 38.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(30, 0).addBox(-8.0F, -38.0F, -6.0F, 1.0F, 38.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(36, 52)
						.addBox(-7.0F, -38.0F, 6.0F, 14.0F, 38.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(60, 0).addBox(-7.0F, -38.0F, -6.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(60, 14)
						.addBox(-7.0F, -1.0F, -6.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(60, 28).addBox(-7.0F, -11.0F, -6.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(68, 42)
						.addBox(-7.0F, -22.0F, -6.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(68, 56).addBox(-7.0F, -30.0F, -6.0F, 14.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition Door = partdefinition.addOrReplaceChild("Door",
				CubeListBuilder.create().texOffs(0, 52).addBox(0.0F, -38.0F, -1.0F, 16.0F, 38.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(68, 70).addBox(7.0F, -19.0F, -3.0F, 9.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-8.0F, 24.0F, -7.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}