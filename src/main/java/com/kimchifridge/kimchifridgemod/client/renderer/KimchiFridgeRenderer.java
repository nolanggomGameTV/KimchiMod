package com.kimchifridge.kimchifridgemod.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import java.util.function.Supplier;
import java.util.Map;

import com.kimchifridge.kimchifridgemod.entity.KimchiFridgeEntity;
import com.kimchifridge.kimchifridgemod.client.model.animations.kimchifridgeAnimation;
import com.kimchifridge.kimchifridgemod.client.model.Modelkimchifridge;

@Environment(EnvType.CLIENT)
public class KimchiFridgeRenderer extends MobRenderer<KimchiFridgeEntity, LivingEntityRenderState, Modelkimchifridge> {
	private KimchiFridgeEntity entity = null;
	private final ResourceLocation entityTexture = ResourceLocation.parse("zx:textures/entities/texture3.png");

	public KimchiFridgeRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelkimchifridge.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(KimchiFridgeEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
		if (this.model instanceof AnimatedModel) {
			((AnimatedModel) this.model).setEntity(entity);
		}
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	private static final class AnimatedModel extends Modelkimchifridge {
		private KimchiFridgeEntity entity = null;
		private final Supplier<KeyframeAnimation> keyframeAnimation0;
		private final Supplier<KeyframeAnimation> keyframeAnimation1;
		private final Supplier<KeyframeAnimation> keyframeAnimation2;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = () -> safeBake(kimchifridgeAnimation.animation);
			this.keyframeAnimation1 = () -> safeBake(kimchifridgeAnimation.animation2);
			this.keyframeAnimation2 = () -> safeBake(kimchifridgeAnimation.animation3);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		public void setEntity(KimchiFridgeEntity entity) {
			this.entity = entity;
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.get().apply(entity.animationState0, state.ageInTicks, 1f);
			this.keyframeAnimation1.get().apply(entity.animationState1, state.ageInTicks, 1f);
			this.keyframeAnimation2.get().apply(entity.animationState2, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}
}