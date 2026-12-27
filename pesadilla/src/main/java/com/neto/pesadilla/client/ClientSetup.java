package com.neto.pesadilla.client;

import com.neto.pesadilla.ModEntities;
import com.neto.pesadilla.Pesadilla;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Pesadilla.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.STALKER.get(), StalkerRenderer::new);
        EntityRenderers.register(ModEntities.WAILING_SPIRIT.get(), GhostRenderer::new);
        EntityRenderers.register(ModEntities.SHADE.get(), ShadeRenderer::new);
    }
}
