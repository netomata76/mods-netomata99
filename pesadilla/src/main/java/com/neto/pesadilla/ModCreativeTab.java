package com.neto.pesadilla;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Pesadilla.MODID);

    public static final RegistryObject<CreativeModeTab> HORROR_TAB = TABS.register("horror_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.BLESSED_CANDLE.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.pesadilla.horror_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BLESSED_CANDLE.get());
                        output.accept(ModItems.STALKER_TOTEM.get());
                        output.accept(ModItems.SPIRIT_TOTEM.get());
                        output.accept(ModItems.SHADE_TOTEM.get());
                        output.accept(ModItems.STALKER_SPAWN_EGG.get());
                        output.accept(ModItems.WAILING_SPIRIT_SPAWN_EGG.get());
                        output.accept(ModItems.SHADE_SPAWN_EGG.get());
                        output.accept(ModItems.DARK_EYE.get());
                        output.accept(ModItems.SPECTRAL_ESSENCE.get());
                        output.accept(ModItems.SHADOW_FRAGMENT.get());
                    }).build());
}
