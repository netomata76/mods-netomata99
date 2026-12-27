package com.neto.dimensionalbosses.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.dimensionalbosses.entity.TerraneanKingEntity;
import net.minecraft.client.model.IronGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TerraneanKingRenderer extends MobRenderer<TerraneanKingEntity, IronGolemModel<TerraneanKingEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/iron_golem/iron_golem.png");

    public TerraneanKingRenderer(EntityRendererProvider.Context context) {
        super(context, new IronGolemModel<>(context.bakeLayer(ModelLayers.IRON_GOLEM)), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(TerraneanKingEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(TerraneanKingEntity entity, PoseStack pose, float partialTick) {
        pose.scale(1.8F, 1.8F, 1.8F);
    }
}
