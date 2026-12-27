package com.neto.encantamientoslocos;

import com.mojang.logging.LogUtils;
import com.neto.encantamientoslocos.command.RandomEnchantCommand;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(EncantamientosLocos.MODID)
public class EncantamientosLocos {
    public static final String MODID = "encantamientoslocos";
    private static final Logger LOGGER = LogUtils.getLogger();

    public EncantamientosLocos() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.addListener(this::onRegisterCommands);

        LOGGER.info("Encantamientos Locos cargado: encantamientos aleatorios de nivel 11 a 30.");
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        RandomEnchantCommand.register(event.getDispatcher());
    }
}
