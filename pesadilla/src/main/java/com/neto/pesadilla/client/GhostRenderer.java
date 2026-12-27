package com.neto.pesadilla.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.pesadilla.entity.GhostEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VexModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GhostRenderer extends MobRenderer<GhostEntity, EntityModel<GhostEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/illager/vex.png");

    public GhostRenderer(EntityRendererProvider.Context context) {
        super(context, castModel(new VexModel(context.bakeLayer(ModelLayers.VEX))), 0.3F);
    }

    @SuppressWarnings("unchecked")
    private static EntityModel<GhostEntity> castModel(VexModel model) {
        return (EntityModel<GhostEntity>) (EntityModel<?>) model;
    }

    @Override
    public ResourceLocation getTextureLocation(GhostEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(GhostEntity entity, PoseStack pose, float partialTick) {
        pose.scale(1.3F, 1.3F, 1.3F);
    }
}
