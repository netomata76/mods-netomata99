package com.neto.biomebosses;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BiomeBosses.MODID);

    public static final RegistryObject<CreativeModeTab> BOSS_TAB = TABS.register("boss_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.TOTEMS.get(BiomeBossType.PLAINS_KING).get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.biomebosses.boss_tab"))
                    .displayItems((parameters, output) -> {
                        for (BiomeBossType type : BiomeBossType.values()) {
                            output.accept(ModItems.TOTEMS.get(type).get());
                        }
                        for (BiomeBossType type : BiomeBossType.values()) {
                            output.accept(ModItems.SPAWN_EGGS.get(type).get());
                        }
                    }).build());
}
