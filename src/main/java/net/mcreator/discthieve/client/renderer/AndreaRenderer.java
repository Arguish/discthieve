package net.mcreator.discthieve.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.discthieve.entity.AndreaEntity;
import net.mcreator.discthieve.client.model.ModelAndreaMob2;

public class AndreaRenderer extends MobRenderer<AndreaEntity, ModelAndreaMob2<AndreaEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("discthieve:textures/entities/texture.png");

	public AndreaRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelAndreaMob2<AndreaEntity>(context.bakeLayer(ModelAndreaMob2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(AndreaEntity entity) {
		return entityTexture;
	}
}