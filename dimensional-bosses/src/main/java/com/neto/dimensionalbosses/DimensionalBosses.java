package com.neto.dimensionalbosses;

import com.mojang.logging.LogUtils;
import com.neto.dimensionalbosses.entity.IgneousLordEntity;
import com.neto.dimensionalbosses.entity.TerraneanKingEntity;
import com.neto.dimensionalbosses.entity.VoidDevourerEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(DimensionalBosses.MODID)
public class DimensionalBosses {
    public static final String MODID = "dimensionalbosses";
    private static final Logger LOGGER = LogUtils.getLogger();

    public DimensionalBosses() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Dimensional Bosses cargado: un jefe por dimension.");
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.TERRANEAN_KING.get(), TerraneanKingEntity.createAttributes().build());
        event.put(ModEntities.IGNEOUS_LORD.get(), IgneousLordEntity.createAttributes().build());
        event.put(ModEntities.VOID_DEVOURER.get(), VoidDevourerEntity.createAttributes().build());
    }
}
