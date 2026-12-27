package com.neto.mageboss.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.neto.mageboss.entity.ArchmageEntity;
import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Render del Archimago: el modelo del evocador vanilla, escalado 1.5x para
 * que se vea como un jefe.
 */
public class ArchmageRenderer extends IllagerRenderer<ArchmageEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/illager/evoker.png");

    public ArchmageRenderer(EntityRendererProvider.Context context) {
        super(context, new IllagerModel<>(context.bakeLayer(ModelLayers.EVOKER)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(ArchmageEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(ArchmageEntity entity, PoseStack pose, float partialTick) {
        pose.scale(1.5F, 1.5F, 1.5F);
    }
}
