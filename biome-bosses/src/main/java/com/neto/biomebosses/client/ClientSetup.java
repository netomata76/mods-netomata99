package com.neto.biomebosses.client;

import com.neto.biomebosses.BiomeBosses;
import com.neto.biomebosses.BiomeBossType;
import com.neto.biomebosses.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = BiomeBosses.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        for (BiomeBossType type : BiomeBossType.values()) {
            EntityRenderers.register(ModEntities.BOSSES.get(type).get(), BiomeBossRenderer::new);
        }
    }
}
