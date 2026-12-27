package com.neto.encantamientoslocos;

import com.neto.encantamientoslocos.item.ChaosTomeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EncantamientosLocos.MODID);

    /** El Tomo del Caos: aplica un encantamiento aleatorio de nivel 11 a 30. */
    public static final RegistryObject<Item> CHAOS_TOME = ITEMS.register("chaos_tome",
            () -> new ChaosTomeItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
}
