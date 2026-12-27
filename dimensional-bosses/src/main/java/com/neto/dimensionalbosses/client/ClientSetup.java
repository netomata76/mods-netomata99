package com.neto.dimensionalbosses.client;

import com.neto.dimensionalbosses.DimensionalBosses;
import com.neto.dimensionalbosses.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = DimensionalBosses.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.TERRANEAN_KING.get(), TerraneanKingRenderer::new);
        EntityRenderers.register(ModEntities.IGNEOUS_LORD.get(), IgneousLordRenderer::new);
        EntityRenderers.register(ModEntities.VOID_DEVOURER.get(), VoidDevourerRenderer::new);
    }
}
