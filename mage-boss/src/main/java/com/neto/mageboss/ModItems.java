package com.neto.mageboss;

import com.neto.mageboss.item.MageTotemItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MageBoss.MODID);

    /** Huevo de aparicion del Archimago: morado oscuro con detalles violetas. */
    public static final RegistryObject<Item> ARCHMAGE_SPAWN_EGG = ITEMS.register("archmage_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ARCHMAGE,
                    0x2E1065, 0x7B1FA2, new Item.Properties()));

    /** Totem invocador: usalo en el suelo para invocar a El Archimago Oscuro. */
    public static final RegistryObject<Item> ARCHMAGE_TOTEM = ITEMS.register("archmage_totem",
            () -> new MageTotemItem(ModEntities.ARCHMAGE, new Item.Properties().stacksTo(1)));
}
