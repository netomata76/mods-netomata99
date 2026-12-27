package com.neto.dimensionalbosses;

import com.neto.dimensionalbosses.item.BossTotemItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DimensionalBosses.MODID);

    // Huevos de aparicion
    public static final RegistryObject<Item> TERRANEAN_KING_SPAWN_EGG = ITEMS.register("terranean_king_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TERRANEAN_KING, 0x9A9A9A, 0x4A4A4A, new Item.Properties()));
    public static final RegistryObject<Item> IGNEOUS_LORD_SPAWN_EGG = ITEMS.register("igneous_lord_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.IGNEOUS_LORD, 0xFF6A00, 0x7A1F00, new Item.Properties()));
    public static final RegistryObject<Item> VOID_DEVOURER_SPAWN_EGG = ITEMS.register("void_devourer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VOID_DEVOURER, 0x1A1A2E, 0x9D4EDD, new Item.Properties()));

    // Totems invocadores: usalos en el suelo para invocar al jefe
    public static final RegistryObject<Item> TERRANEAN_TOTEM = ITEMS.register("terranean_totem",
            () -> new BossTotemItem(ModEntities.TERRANEAN_KING, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> IGNEOUS_TOTEM = ITEMS.register("igneous_totem",
            () -> new BossTotemItem(ModEntities.IGNEOUS_LORD, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> VOID_TOTEM = ITEMS.register("void_totem",
            () -> new BossTotemItem(ModEntities.VOID_DEVOURER, new Item.Properties().stacksTo(1)));
}
