package com.neto.biomebosses.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.neto.biomebosses.entity.BiomeBossEntity;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.GuardianModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.ShulkerModel;
import net.minecraft.client.model.VexModel;
import net.minecraft.client.model.WardenModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Un solo renderizador para los 60 jefes: cada jefe usa el modelo vanilla
 * que corresponde a su textura (no un humanoide generico), asi el warden se
 * ve como warden, el guardian como guardian y el shulker como shulker.
 * Los modelos humanoides usan HumanoidModel con su capa; los demas usan el
 * modelo vanilla tal cual, en pose neutra.
 */
public class BiomeBossRenderer extends MobRenderer<BiomeBossEntity, EntityModel<BiomeBossEntity>> {
    private final Map<String, EntityModel<BiomeBossEntity>> models = new HashMap<>();

    public BiomeBossRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.7F);
        addHumanoid(context, "minecraft:textures/entity/iron_golem/iron_golem.png", ModelLayers.IRON_GOLEM);
        addHumanoid(context, "minecraft:textures/entity/witch.png", ModelLayers.WITCH);
        addHumanoid(context, "minecraft:textures/entity/illager/vindicator.png", ModelLayers.VINDICATOR);
        addHumanoid(context, "minecraft:textures/entity/skeleton/skeleton.png", ModelLayers.SKELETON);
        addHumanoid(context, "minecraft:textures/entity/illager/evoker.png", ModelLayers.EVOKER);
        addHumanoid(context, "minecraft:textures/entity/skeleton/wither_skeleton.png", ModelLayers.WITHER_SKELETON);
        addHumanoid(context, "minecraft:textures/entity/piglin/piglin_brute.png", ModelLayers.PIGLIN_BRUTE);
        addHumanoid(context, "minecraft:textures/entity/illager/pillager.png", ModelLayers.PILLAGER);
        addHumanoid(context, "minecraft:textures/entity/zombie/zombie.png", ModelLayers.ZOMBIE);
        addHumanoid(context, "minecraft:textures/entity/skeleton/stray.png", ModelLayers.STRAY);
        addHumanoid(context, "minecraft:textures/entity/zombie/husk.png", ModelLayers.HUSK);
        addHumanoid(context, "minecraft:textures/entity/piglin/piglin.png", ModelLayers.PIGLIN);
        addHumanoid(context, "minecraft:textures/entity/zombie/drowned.png", ModelLayers.DROWNED);
        addHumanoid(context, "minecraft:textures/entity/enderman/enderman.png", ModelLayers.ENDERMAN);
        addHumanoid(context, "minecraft:textures/entity/piglin/zombified_piglin.png", ModelLayers.ZOMBIFIED_PIGLIN);
        models.put("minecraft:textures/entity/illager/vex.png",
                new VanillaModelWrapper(new VexModel(context.bakeLayer(ModelLayers.VEX))));
        models.put("minecraft:textures/entity/guardian_elder.png",
                new VanillaModelWrapper(new GuardianModel(context.bakeLayer(ModelLayers.GUARDIAN))));
        models.put("minecraft:textures/entity/shulker/shulker.png",
                new VanillaModelWrapper(new ShulkerModel(context.bakeLayer(ModelLayers.SHULKER))));
        models.put("minecraft:textures/entity/warden/warden.png",
                new VanillaModelWrapper(new WardenModel(context.bakeLayer(ModelLayers.WARDEN))));
    }

    private void addHumanoid(EntityRendererProvider.Context context, String texture, ModelLayerLocation layer) {
        models.put(texture, new HumanoidModel<>(context.bakeLayer(layer)));
    }

    @Override
    public void render(BiomeBossEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        EntityModel<BiomeBossEntity> model = models.get(entity.getBossType().texture().toString());
        if (model != null) {
            this.model = model;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BiomeBossEntity entity) {
        return entity.getBossType().texture();
    }

    @Override
    protected void scale(BiomeBossEntity entity, PoseStack pose, float partialTick) {
        float s = entity.getBossType().scale();
        pose.scale(s, s, s);
    }

    /**
     * Envoltorio para modelos vanilla que no son humanoides (warden, guardian,
     * shulker, vex): dibuja el modelo tal cual, en pose neutra, sin llamar a
     * su setupAnim (que espera su entidad original y fallaria con el jefe).
     */
    private static final class VanillaModelWrapper extends EntityModel<BiomeBossEntity> {
        private final EntityModel<?> vanilla;

        VanillaModelWrapper(EntityModel<?> vanilla) {
            this.vanilla = vanilla;
        }

        @Override
        public void setupAnim(BiomeBossEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        }

        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
            vanilla.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        }
    }
}
