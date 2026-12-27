package com.neto.mageboss;

import com.neto.mageboss.entity.ArchmageEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MageBoss.MODID);

    /** El Archimago Oscuro: un evocador gigante, inmune al fuego, con barra de jefe. */
    public static final RegistryObject<EntityType<ArchmageEntity>> ARCHMAGE =
            ENTITY_TYPES.register("archmage", () -> EntityType.Builder
                    .of(ArchmageEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .fireImmune()
                    .build("archmage"));
}
