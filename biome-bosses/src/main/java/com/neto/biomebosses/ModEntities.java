package com.neto.biomebosses;

import com.neto.biomebosses.entity.BiomeBossEntity;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BiomeBosses.MODID);

    /** Un tipo de entidad por jefe, registrado desde la tabla BiomeBossType. */
    public static final Map<BiomeBossType, RegistryObject<EntityType<BiomeBossEntity>>> BOSSES =
            new EnumMap<>(BiomeBossType.class);

    static {
        for (BiomeBossType type : BiomeBossType.values()) {
            EntityType.Builder<BiomeBossEntity> builder = EntityType.Builder
                    .of(BiomeBossEntity::new, MobCategory.MONSTER)
                    .sized(type.width(), type.height())
                    .clientTrackingRange(10);
            if (type.fireImmune()) {
                builder.fireImmune();
            }
            BOSSES.put(type, ENTITY_TYPES.register(type.id(), () -> builder.build(type.id())));
        }
    }
}
