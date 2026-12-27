package com.neto.pesadilla;

import com.mojang.logging.LogUtils;
import com.neto.pesadilla.entity.GhostEntity;
import com.neto.pesadilla.entity.ShadeEntity;
import com.neto.pesadilla.entity.StalkerEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Pesadilla.MODID)
public class Pesadilla {
    public static final String MODID = "pesadilla";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Pesadilla() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(HorrorDirector.class);
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Pesadilla cargado: no mires atras.");
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.STALKER.get(), StalkerEntity.createAttributes().build());
        event.put(ModEntities.WAILING_SPIRIT.get(), GhostEntity.createAttributes().build());
        event.put(ModEntities.SHADE.get(), ShadeEntity.createAttributes().build());
    }
}
