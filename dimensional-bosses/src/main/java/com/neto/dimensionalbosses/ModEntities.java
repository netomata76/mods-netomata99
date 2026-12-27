package com.neto.dimensionalbosses;

import com.neto.dimensionalbosses.entity.IgneousLordEntity;
import com.neto.dimensionalbosses.entity.TerraneanKingEntity;
import com.neto.dimensionalbosses.entity.VoidDevourerEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DimensionalBosses.MODID);

    // Overworld: Rey Terraneo, golem gigante de tierra y piedra
    public static final RegistryObject<EntityType<TerraneanKingEntity>> TERRANEAN_KING =
            ENTITY_TYPES.register("terranean_king", () -> EntityType.Builder
                    .of(TerraneanKingEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 2.7F)
                    .build("terranean_king"));

    // Nether: Senor Igneo, jefe de fuego
    public static final RegistryObject<EntityType<IgneousLordEntity>> IGNEOUS_LORD =
            ENTITY_TYPES.register("igneous_lord", () -> EntityType.Builder
                    .of(IgneousLordEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .fireImmune()
                    .build("igneous_lord"));

    // End: Devorador del Vacio, jefe ender que se teletransporta
    public static final RegistryObject<EntityType<VoidDevourerEntity>> VOID_DEVOURER =
            ENTITY_TYPES.register("void_devourer", () -> EntityType.Builder
                    .of(VoidDevourerEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .build("void_devourer"));
}
