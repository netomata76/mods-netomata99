package com.neto.dimensionalbosses;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DimensionalBosses.MODID);

    public static final RegistryObject<CreativeModeTab> BOSS_TAB = TABS.register("boss_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.TERRANEAN_TOTEM.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.dimensionalbosses.boss_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.TERRANEAN_TOTEM.get());
                        output.accept(ModItems.IGNEOUS_TOTEM.get());
                        output.accept(ModItems.VOID_TOTEM.get());
                        output.accept(ModItems.TERRANEAN_KING_SPAWN_EGG.get());
                        output.accept(ModItems.IGNEOUS_LORD_SPAWN_EGG.get());
                        output.accept(ModItems.VOID_DEVOURER_SPAWN_EGG.get());
                    }).build());
}
