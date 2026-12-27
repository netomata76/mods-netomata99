package com.neto.pesadilla.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.pesadilla.entity.ShadeEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ShadeRenderer extends MobRenderer<ShadeEntity, SpiderModel<ShadeEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/spider/spider.png");

    public ShadeRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel<>(context.bakeLayer(ModelLayers.SPIDER)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(ShadeEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(ShadeEntity entity, PoseStack pose, float partialTick) {
        pose.scale(0.9F, 0.9F, 0.9F);
    }
}
