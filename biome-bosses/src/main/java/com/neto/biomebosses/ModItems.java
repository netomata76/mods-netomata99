package com.neto.biomebosses;

import com.neto.biomebosses.item.BiomeBossTotemItem;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BiomeBosses.MODID);

    /** Un huevo de aparicion por jefe. */
    public static final Map<BiomeBossType, RegistryObject<Item>> SPAWN_EGGS =
            new EnumMap<>(BiomeBossType.class);
    /** Un totem invocador por jefe. */
    public static final Map<BiomeBossType, RegistryObject<Item>> TOTEMS =
            new EnumMap<>(BiomeBossType.class);

    static {
        for (BiomeBossType type : BiomeBossType.values()) {
            SPAWN_EGGS.put(type, ITEMS.register(type.id() + "_spawn_egg",
                    () -> new ForgeSpawnEggItem(ModEntities.BOSSES.get(type),
                            type.eggPrimary(), type.eggSecondary(), new Item.Properties())));
            TOTEMS.put(type, ITEMS.register(type.id() + "_totem",
                    () -> new BiomeBossTotemItem(ModEntities.BOSSES.get(type),
                            new Item.Properties().stacksTo(1))));
        }
    }
}
