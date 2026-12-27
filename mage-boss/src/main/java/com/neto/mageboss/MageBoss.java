package com.neto.mageboss;

import com.mojang.logging.LogUtils;
import com.neto.mageboss.entity.ArchmageEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MageBoss.MODID)
public class MageBoss {
    public static final String MODID = "mageboss";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MageBoss() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Mage Boss cargado: El Archimago Oscuro esta listo para lanzar magia.");
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ARCHMAGE.get(), ArchmageEntity.createAttributes().build());
    }
}
