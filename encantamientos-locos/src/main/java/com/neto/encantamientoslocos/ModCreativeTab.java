package com.neto.encantamientoslocos;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EncantamientosLocos.MODID);

    public static final RegistryObject<CreativeModeTab> LOCOS_TAB = TABS.register("locos_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.CHAOS_TOME.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.encantamientoslocos.locos_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CHAOS_TOME.get());
                    }).build());
}
