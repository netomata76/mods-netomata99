package com.neto.mageboss;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MageBoss.MODID);

    public static final RegistryObject<CreativeModeTab> BOSS_TAB = TABS.register("boss_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.ARCHMAGE_TOTEM.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.mageboss.boss_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.ARCHMAGE_TOTEM.get());
                        output.accept(ModItems.ARCHMAGE_SPAWN_EGG.get());
                    }).build());
}
