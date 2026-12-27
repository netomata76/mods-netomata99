package com.neto.dimensionalbosses.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.dimensionalbosses.entity.VoidDevourerEntity;
import net.minecraft.client.model.EndermanModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class VoidDevourerRenderer extends MobRenderer<VoidDevourerEntity, EndermanModel<VoidDevourerEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/enderman/enderman.png");

    public VoidDevourerRenderer(EntityRendererProvider.Context context) {
        super(context, new EndermanModel<>(context.bakeLayer(ModelLayers.ENDERMAN)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(VoidDevourerEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(VoidDevourerEntity entity, PoseStack pose, float partialTick) {
        pose.scale(1.6F, 1.6F, 1.6F);
    }
}
