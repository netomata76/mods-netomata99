package com.neto.pesadilla;

import com.neto.pesadilla.item.BlessedCandleItem;
import com.neto.pesadilla.item.SummonTotemItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Pesadilla.MODID);

    // Botines de las criaturas
    public static final RegistryObject<Item> DARK_EYE = ITEMS.register("dark_eye",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPECTRAL_ESSENCE = ITEMS.register("spectral_essence",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_FRAGMENT = ITEMS.register("shadow_fragment",
            () -> new Item(new Item.Properties()));

    // Vela bendita: repele a las criaturas de la pesadilla
    public static final RegistryObject<Item> BLESSED_CANDLE = ITEMS.register("blessed_candle",
            () -> new BlessedCandleItem(new Item.Properties().durability(8).stacksTo(1)));

    // Huevos de aparicion
    public static final RegistryObject<Item> STALKER_SPAWN_EGG = ITEMS.register("stalker_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STALKER, 0x0A0A0A, 0x9B30FF, new Item.Properties()));
    public static final RegistryObject<Item> WAILING_SPIRIT_SPAWN_EGG = ITEMS.register("wailing_spirit_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WAILING_SPIRIT, 0xD8D8E8, 0x7FD4FF, new Item.Properties()));
    public static final RegistryObject<Item> SHADE_SPAWN_EGG = ITEMS.register("shade_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SHADE, 0x1A1A1A, 0xFF2222, new Item.Properties()));

    // Totems invocadores: usalos en el suelo para invocar a la criatura
    public static final RegistryObject<Item> STALKER_TOTEM = ITEMS.register("stalker_totem",
            () -> new SummonTotemItem(ModEntities.STALKER, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SPIRIT_TOTEM = ITEMS.register("spirit_totem",
            () -> new SummonTotemItem(ModEntities.WAILING_SPIRIT, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SHADE_TOTEM = ITEMS.register("shade_totem",
            () -> new SummonTotemItem(ModEntities.SHADE, new Item.Properties().stacksTo(1)));
}
