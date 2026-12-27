package com.neto.biomebosses;

import com.mojang.logging.LogUtils;
import com.neto.biomebosses.entity.BiomeBossEntity;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(BiomeBosses.MODID)
public class BiomeBosses {
    public static final String MODID = "biomebosses";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BiomeBosses() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Biome Bosses cargado: un jefe por bioma ({} jefes).", BiomeBossType.values().length);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        for (Map.Entry<BiomeBossType, RegistryObject<EntityType<BiomeBossEntity>>> entry : ModEntities.BOSSES.entrySet()) {
            event.put(entry.getValue().get(), BiomeBossEntity.createAttributes(entry.getKey()).build());
        }
    }
}
