package com.neto.dimensionalbosses.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.dimensionalbosses.entity.IgneousLordEntity;
import net.minecraft.client.model.BlazeModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class IgneousLordRenderer extends MobRenderer<IgneousLordEntity, BlazeModel<IgneousLordEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/blaze.png");

    public IgneousLordRenderer(EntityRendererProvider.Context context) {
        super(context, new BlazeModel<>(context.bakeLayer(ModelLayers.BLAZE)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(IgneousLordEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(IgneousLordEntity entity, PoseStack pose, float partialTick) {
        pose.scale(2.5F, 2.5F, 2.5F);
    }
}
