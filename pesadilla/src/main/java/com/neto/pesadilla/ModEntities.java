package com.neto.pesadilla;

import com.neto.pesadilla.entity.GhostEntity;
import com.neto.pesadilla.entity.ShadeEntity;
import com.neto.pesadilla.entity.StalkerEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Pesadilla.MODID);

    // El Acechador: te observa desde la oscuridad y te caza
    public static final RegistryObject<EntityType<StalkerEntity>> STALKER =
            ENTITY_TYPES.register("stalker", () -> EntityType.Builder
                    .of(StalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .clientTrackingRange(10)
                    .build("stalker"));

    // Alma en Pena: fantasma que vuela y grita
    public static final RegistryObject<EntityType<GhostEntity>> WAILING_SPIRIT =
            ENTITY_TYPES.register("wailing_spirit", () -> EntityType.Builder
                    .of(GhostEntity::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(10)
                    .build("wailing_spirit"));

    // La Sombra: rapida, ataca en la oscuridad y te deja ciego
    public static final RegistryObject<EntityType<ShadeEntity>> SHADE =
            ENTITY_TYPES.register("shade", () -> EntityType.Builder
                    .of(ShadeEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .clientTrackingRange(10)
                    .build("shade"));
}
