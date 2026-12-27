package com.neto.biomebosses;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Un jefe por cada bioma de Minecraft 1.20.1 (60 biomas).
 * Esta enum es la unica fuente de verdad: de aqui salen las estadisticas,
 * el modelo, el loot y los colores de cada jefe.
 */
public enum BiomeBossType {
    PLAINS_KING("plains_king", "minecraft:plains", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.1F, 3.2F, 1.8F, 250.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 6, 10), new LootEntry("minecraft:emerald", 4, 8)), 0x9A9A9A, 0x4A4A4A),
    SUNFLOWER_QUEEN("sunflower_queen", "minecraft:sunflower_plains", "minecraft:textures/entity/witch.png", 0.9F, 2.7F, 1.5F, 200.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:sunflower", 16, 32), new LootEntry("minecraft:gold_ingot", 4, 8)), 0xFFD700, 0x8B5A00),
    FOREST_GUARDIAN("forest_guardian", "minecraft:forest", "minecraft:textures/entity/illager/vindicator.png", 0.9F, 2.7F, 1.5F, 220.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 4, 8), new LootEntry("minecraft:emerald", 6, 10)), 0x2E7D32, 0x1B5E20),
    FLOWER_FAIRY("flower_fairy", "minecraft:flower_forest", "minecraft:textures/entity/illager/vex.png", 0.7F, 2.2F, 1.2F, 150.0D, 10.0D, 0.35D, ServerBossEvent.BossBarColor.PINK, null, 0, 0, false, List.of(new LootEntry("minecraft:amethyst_shard", 8, 12), new LootEntry("minecraft:emerald", 4, 8)), 0xF48FB1, 0xEC407A),
    BIRCH_LORD("birch_lord", "minecraft:birch_forest", "minecraft:textures/entity/skeleton/skeleton.png", 0.9F, 2.7F, 1.5F, 200.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 4, 8), new LootEntry("minecraft:emerald", 4, 8)), 0xE8E8E8, 0x9E9E9E),
    ANCIENT_BIRCH("ancient_birch", "minecraft:old_growth_birch_forest", "minecraft:textures/entity/illager/evoker.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:totem_of_undying", 1, 1), new LootEntry("minecraft:emerald", 8, 12)), 0xF5F5F5, 0x7E57C2),
    DARKWOOD_SHADE("darkwood_shade", "minecraft:dark_forest", "minecraft:textures/entity/skeleton/wither_skeleton.png", 1.1F, 3.2F, 1.8F, 280.0D, 16.0D, 0.30D, ServerBossEvent.BossBarColor.PURPLE, MobEffects.WITHER, 100, 1, false, List.of(new LootEntry("minecraft:netherite_scrap", 1, 2), new LootEntry("minecraft:diamond", 6, 10)), 0x1A1A1A, 0x9D4EDD),
    JUNGLE_KING("jungle_king", "minecraft:jungle", "minecraft:textures/entity/piglin/piglin_brute.png", 1.1F, 3.2F, 1.8F, 300.0D, 16.0D, 0.30D, ServerBossEvent.BossBarColor.GREEN, MobEffects.POISON, 100, 0, false, List.of(new LootEntry("minecraft:emerald", 8, 12), new LootEntry("minecraft:diamond", 6, 10)), 0x2E7D32, 0xFFD54F),
    BAMBOO_MASTER("bamboo_master", "minecraft:bamboo_jungle", "minecraft:textures/entity/illager/pillager.png", 0.9F, 2.7F, 1.5F, 220.0D, 12.0D, 0.32D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 6, 10), new LootEntry("minecraft:diamond", 4, 8)), 0x7CB342, 0x33691E),
    JUNGLE_HUNTER("jungle_hunter", "minecraft:sparse_jungle", "minecraft:textures/entity/illager/vindicator.png", 0.9F, 2.7F, 1.5F, 200.0D, 12.0D, 0.32D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 4, 8), new LootEntry("minecraft:emerald", 4, 8)), 0x558B2F, 0x1B5E20),
    TAIGA_ALPHA("taiga_alpha", "minecraft:taiga", "minecraft:textures/entity/zombie/zombie.png", 0.9F, 2.7F, 1.5F, 230.0D, 13.0D, 0.32D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 5, 9), new LootEntry("minecraft:emerald", 4, 8)), 0x5C6BC0, 0x283593),
    SNOWY_TAIGA_YETI("snowy_taiga_yeti", "minecraft:snowy_taiga", "minecraft:textures/entity/skeleton/stray.png", 1.1F, 3.2F, 1.8F, 240.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:packed_ice", 16, 32), new LootEntry("minecraft:diamond", 5, 9)), 0xB3E5FC, 0x0288D1),
    ANCIENT_PINE("ancient_pine", "minecraft:old_growth_pine_taiga", "minecraft:textures/entity/illager/evoker.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 8, 12), new LootEntry("minecraft:diamond", 6, 10)), 0x33691E, 0x1B5E20),
    ANCIENT_SPRUCE("ancient_spruce", "minecraft:old_growth_spruce_taiga", "minecraft:textures/entity/illager/vindicator.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 8, 12), new LootEntry("minecraft:diamond", 6, 10)), 0x1B5E20, 0x33691E),
    DESERT_PHARAOH("desert_pharaoh", "minecraft:desert", "minecraft:textures/entity/zombie/husk.png", 1.1F, 3.2F, 1.8F, 280.0D, 15.0D, 0.30D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:gold_ingot", 8, 16), new LootEntry("minecraft:emerald", 6, 10)), 0xFFD54F, 0x8D6E63),
    SAVANNA_LION("savanna_lion", "minecraft:savanna", "minecraft:textures/entity/piglin/piglin_brute.png", 1.1F, 3.2F, 1.8F, 260.0D, 15.0D, 0.32D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:gold_ingot", 6, 12), new LootEntry("minecraft:diamond", 4, 8)), 0xFFB300, 0xBF360C),
    PLATEAU_WARDEN("plateau_warden", "minecraft:savanna_plateau", "minecraft:textures/entity/illager/pillager.png", 0.9F, 2.7F, 1.5F, 220.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 6, 10), new LootEntry("minecraft:diamond", 4, 8)), 0xF9A825, 0x6D4C41),
    SAVANNA_STORM("savanna_storm", "minecraft:windswept_savanna", "minecraft:textures/entity/illager/vex.png", 0.9F, 2.7F, 1.5F, 200.0D, 13.0D, 0.35D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 5, 9), new LootEntry("minecraft:emerald", 4, 8)), 0xFFF176, 0xFF8F00),
    BADLANDS_OUTLAW("badlands_outlaw", "minecraft:badlands", "minecraft:textures/entity/piglin/piglin.png", 0.9F, 2.7F, 1.5F, 240.0D, 14.0D, 0.30D, ServerBossEvent.BossBarColor.RED, null, 0, 0, false, List.of(new LootEntry("minecraft:gold_ingot", 8, 16), new LootEntry("minecraft:tnt", 8, 16)), 0xD84315, 0xFFD54F),
    REDWOOD_BANDIT("redwood_bandit", "minecraft:wooded_badlands", "minecraft:textures/entity/illager/pillager.png", 0.9F, 2.7F, 1.5F, 230.0D, 13.0D, 0.30D, ServerBossEvent.BossBarColor.RED, null, 0, 0, false, List.of(new LootEntry("minecraft:gold_ingot", 6, 12), new LootEntry("minecraft:diamond", 4, 8)), 0xBF360C, 0x8D6E63),
    ERODED_COLOSSUS("eroded_colossus", "minecraft:eroded_badlands", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 320.0D, 17.0D, 0.26D, ServerBossEvent.BossBarColor.RED, null, 0, 0, false, List.of(new LootEntry("minecraft:gold_ingot", 8, 16), new LootEntry("minecraft:diamond", 6, 10)), 0x8D6E63, 0xD84315),
    SWAMP_WITCH("swamp_witch", "minecraft:swamp", "minecraft:textures/entity/witch.png", 0.9F, 2.7F, 1.5F, 220.0D, 12.0D, 0.28D, ServerBossEvent.BossBarColor.GREEN, MobEffects.POISON, 100, 0, false, List.of(new LootEntry("minecraft:slime_ball", 16, 32), new LootEntry("minecraft:emerald", 6, 10)), 0x33691E, 0x7B1FA2),
    MANGROVE_GUARDIAN("mangrove_guardian", "minecraft:mangrove_swamp", "minecraft:textures/entity/zombie/drowned.png", 0.9F, 2.7F, 1.5F, 240.0D, 13.0D, 0.28D, ServerBossEvent.BossBarColor.GREEN, MobEffects.POISON, 100, 0, false, List.of(new LootEntry("minecraft:emerald", 6, 10), new LootEntry("minecraft:diamond", 4, 8)), 0x004D40, 0x2E7D32),
    OCEAN_KING("ocean_king", "minecraft:ocean", "minecraft:textures/entity/zombie/drowned.png", 1.1F, 3.2F, 1.8F, 280.0D, 15.0D, 0.30D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:heart_of_the_sea", 1, 1), new LootEntry("minecraft:prismarine_shard", 16, 32)), 0x01579B, 0x00ACC1),
    DEEP_LEVIATHAN("deep_leviathan", "minecraft:deep_ocean", "minecraft:textures/entity/zombie/drowned.png", 1.3F, 4.0F, 2.2F, 320.0D, 17.0D, 0.28D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:heart_of_the_sea", 1, 1), new LootEntry("minecraft:diamond", 6, 10)), 0x0D47A1, 0x006064),
    COLD_SEA_GUARDIAN("cold_sea_guardian", "minecraft:cold_ocean", "minecraft:textures/entity/skeleton/stray.png", 0.9F, 2.7F, 1.5F, 240.0D, 13.0D, 0.30D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:prismarine_crystals", 16, 32), new LootEntry("minecraft:emerald", 4, 8)), 0x4DD0E1, 0x01579B),
    FROZEN_ABYSS("frozen_abyss", "minecraft:deep_cold_ocean", "minecraft:textures/entity/skeleton/wither_skeleton.png", 1.1F, 3.2F, 1.8F, 300.0D, 16.0D, 0.28D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:diamond", 6, 10), new LootEntry("minecraft:emerald", 6, 10)), 0x1A237E, 0x4FC3F7),
    FROZEN_OCEAN_KING("frozen_ocean_king", "minecraft:frozen_ocean", "minecraft:textures/entity/skeleton/stray.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:packed_ice", 16, 32), new LootEntry("minecraft:diamond", 5, 9)), 0xE1F5FE, 0x0288D1),
    GLACIAL_TITAN("glacial_titan", "minecraft:deep_frozen_ocean", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 340.0D, 18.0D, 0.26D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:diamond", 8, 12), new LootEntry("minecraft:emerald", 6, 10)), 0xB3E5FC, 0x01579B),
    LUKEWARM_SIREN("lukewarm_siren", "minecraft:lukewarm_ocean", "minecraft:textures/entity/illager/vex.png", 0.9F, 2.7F, 1.5F, 200.0D, 12.0D, 0.32D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:nautilus_shell", 4, 8), new LootEntry("minecraft:emerald", 6, 10)), 0x4DB6AC, 0x00695C),
    DEEP_SIREN("deep_siren", "minecraft:deep_lukewarm_ocean", "minecraft:textures/entity/illager/vex.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.30D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:nautilus_shell", 4, 8), new LootEntry("minecraft:diamond", 5, 9)), 0x00838F, 0x004D40),
    CORAL_QUEEN("coral_queen", "minecraft:warm_ocean", "minecraft:textures/entity/witch.png", 0.9F, 2.7F, 1.5F, 220.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.PINK, null, 0, 0, false, List.of(new LootEntry("minecraft:prismarine_shard", 16, 32), new LootEntry("minecraft:emerald", 6, 10)), 0xF06292, 0xFF7043),
    RIVER_SPIRIT("river_spirit", "minecraft:river", "minecraft:textures/entity/zombie/drowned.png", 0.9F, 2.7F, 1.5F, 200.0D, 11.0D, 0.30D, ServerBossEvent.BossBarColor.BLUE, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 4, 8), new LootEntry("minecraft:diamond", 3, 6)), 0x29B6F6, 0x0277BD),
    FROZEN_RIVER_SPIRIT("frozen_river_spirit", "minecraft:frozen_river", "minecraft:textures/entity/skeleton/stray.png", 0.9F, 2.7F, 1.5F, 210.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:packed_ice", 8, 16), new LootEntry("minecraft:emerald", 4, 8)), 0xB3E5FC, 0x4FC3F7),
    BEACH_GUARDIAN("beach_guardian", "minecraft:beach", "minecraft:textures/entity/zombie/husk.png", 0.9F, 2.7F, 1.5F, 200.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.YELLOW, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 4, 8), new LootEntry("minecraft:gold_nugget", 16, 32)), 0xFFE082, 0xFF8F00),
    SNOWY_BEACH_WATCHER("snowy_beach_watcher", "minecraft:snowy_beach", "minecraft:textures/entity/skeleton/stray.png", 0.9F, 2.7F, 1.5F, 210.0D, 12.0D, 0.30D, ServerBossEvent.BossBarColor.WHITE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:packed_ice", 8, 16), new LootEntry("minecraft:emerald", 4, 8)), 0xECEFF1, 0x90A4AE),
    STONE_COLOSSUS("stone_colossus", "minecraft:stony_shore", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 300.0D, 16.0D, 0.26D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 6, 10), new LootEntry("minecraft:iron_ingot", 16, 32)), 0x9E9E9E, 0x616161),
    SNOW_KING("snow_king", "minecraft:snowy_plains", "minecraft:textures/entity/skeleton/stray.png", 1.1F, 3.2F, 1.8F, 240.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.WHITE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:packed_ice", 16, 32), new LootEntry("minecraft:diamond", 5, 9)), 0xFFFFFF, 0x90CAF9),
    ICE_SPIKES_QUEEN("ice_spikes_queen", "minecraft:ice_spikes", "minecraft:textures/entity/skeleton/stray.png", 1.1F, 3.2F, 1.8F, 280.0D, 15.0D, 0.28D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 1, false, List.of(new LootEntry("minecraft:packed_ice", 32, 64), new LootEntry("minecraft:diamond", 6, 10)), 0xE3F2FD, 0x29B6F6),
    SLOPES_YETI("slopes_yeti", "minecraft:snowy_slopes", "minecraft:textures/entity/skeleton/stray.png", 1.1F, 3.2F, 1.8F, 250.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.WHITE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:diamond", 5, 9), new LootEntry("minecraft:emerald", 6, 10)), 0xCFD8DC, 0x607D8B),
    PEAKS_EAGLE("peaks_eagle", "minecraft:jagged_peaks", "minecraft:textures/entity/illager/vex.png", 0.9F, 2.7F, 1.5F, 230.0D, 13.0D, 0.32D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 6, 10), new LootEntry("minecraft:diamond", 4, 8)), 0xFFE0B2, 0x8D6E63),
    FROZEN_PEAKS_TITAN("frozen_peaks_titan", "minecraft:frozen_peaks", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 330.0D, 17.0D, 0.26D, ServerBossEvent.BossBarColor.BLUE, MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, List.of(new LootEntry("minecraft:diamond", 8, 12), new LootEntry("minecraft:emerald", 6, 10)), 0x90CAF9, 0x0D47A1),
    GROVE_SPIRIT("grove_spirit", "minecraft:grove", "minecraft:textures/entity/illager/evoker.png", 1.1F, 3.2F, 1.8F, 240.0D, 13.0D, 0.28D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 8, 12), new LootEntry("minecraft:diamond", 4, 8)), 0xDCEDC8, 0x558B2F),
    MEADOW_SHEPHERD("meadow_shepherd", "minecraft:meadow", "minecraft:textures/entity/witch.png", 0.9F, 2.7F, 1.5F, 200.0D, 11.0D, 0.30D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:emerald", 6, 10), new LootEntry("minecraft:diamond", 4, 8)), 0xAED581, 0xF9A825),
    CHERRY_QUEEN("cherry_queen", "minecraft:cherry_grove", "minecraft:textures/entity/illager/vex.png", 0.9F, 2.7F, 1.5F, 230.0D, 12.0D, 0.32D, ServerBossEvent.BossBarColor.PINK, null, 0, 0, false, List.of(new LootEntry("minecraft:amethyst_shard", 8, 12), new LootEntry("minecraft:emerald", 6, 10)), 0xF8BBD0, 0xEC407A),
    ROCKY_PEAKS_GOLEM("rocky_peaks_golem", "minecraft:stony_peaks", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 310.0D, 16.0D, 0.26D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, false, List.of(new LootEntry("minecraft:iron_ingot", 16, 32), new LootEntry("minecraft:diamond", 6, 10)), 0xBDBDBD, 0x757575),
    MUSHROOM_KING("mushroom_king", "minecraft:mushroom_fields", "minecraft:textures/entity/witch.png", 1.1F, 3.2F, 1.8F, 240.0D, 13.0D, 0.28D, ServerBossEvent.BossBarColor.RED, MobEffects.POISON, 100, 0, false, List.of(new LootEntry("minecraft:diamond", 5, 9), new LootEntry("minecraft:emerald", 6, 10)), 0xD32F2F, 0xF5F5F5),
    DRIPSTONE_LORD("dripstone_lord", "minecraft:dripstone_caves", "minecraft:textures/entity/skeleton/wither_skeleton.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.28D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:diamond", 6, 10), new LootEntry("minecraft:amethyst_shard", 8, 12)), 0x7E57C2, 0xB39DDB),
    LUSH_CAVES_GUARDIAN("lush_caves_guardian", "minecraft:lush_caves", "minecraft:textures/entity/illager/vex.png", 0.9F, 2.7F, 1.5F, 240.0D, 13.0D, 0.30D, ServerBossEvent.BossBarColor.GREEN, null, 0, 0, false, List.of(new LootEntry("minecraft:glow_berries", 16, 32), new LootEntry("minecraft:emerald", 6, 10)), 0x66BB6A, 0xFFCA28),
    DEEP_DARK_WARDEN("deep_dark_warden", "minecraft:deep_dark", "minecraft:textures/entity/skeleton/wither_skeleton.png", 1.3F, 4.0F, 2.2F, 400.0D, 20.0D, 0.26D, ServerBossEvent.BossBarColor.PURPLE, MobEffects.BLINDNESS, 100, 0, false, List.of(new LootEntry("minecraft:echo_shard", 8, 16), new LootEntry("minecraft:diamond", 8, 12)), 0x1A1A2E, 0x00E5FF),
    NETHER_WASTES_LORD("nether_wastes_lord", "minecraft:nether_wastes", "minecraft:textures/entity/skeleton/wither_skeleton.png", 1.1F, 3.2F, 1.8F, 300.0D, 16.0D, 0.28D, ServerBossEvent.BossBarColor.RED, MobEffects.WITHER, 100, 1, true, List.of(new LootEntry("minecraft:netherite_scrap", 2, 4), new LootEntry("minecraft:blaze_rod", 8, 12)), 0xB71C1C, 0xFF6D00),
    SOUL_VALLEY_GHOST("soul_valley_ghost", "minecraft:soul_sand_valley", "minecraft:textures/entity/skeleton/skeleton.png", 1.1F, 3.2F, 1.8F, 280.0D, 15.0D, 0.30D, ServerBossEvent.BossBarColor.PURPLE, MobEffects.WITHER, 100, 0, true, List.of(new LootEntry("minecraft:ghast_tear", 2, 4), new LootEntry("minecraft:netherite_scrap", 1, 2)), 0x5C6BC0, 0x1A237E),
    CRIMSON_KING("crimson_king", "minecraft:crimson_forest", "minecraft:textures/entity/piglin/piglin_brute.png", 1.3F, 4.0F, 2.2F, 320.0D, 17.0D, 0.28D, ServerBossEvent.BossBarColor.RED, null, 0, 0, true, List.of(new LootEntry("minecraft:netherite_scrap", 2, 4), new LootEntry("minecraft:gold_ingot", 8, 16)), 0xC62828, 0xFFD54F),
    WARPED_KING("warped_king", "minecraft:warped_forest", "minecraft:textures/entity/enderman/enderman.png", 1.3F, 4.0F, 2.2F, 320.0D, 17.0D, 0.28D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, true, List.of(new LootEntry("minecraft:ender_pearl", 16, 32), new LootEntry("minecraft:netherite_scrap", 1, 2)), 0x00BFA5, 0x7C4DFF),
    BASALT_COLOSSUS("basalt_colossus", "minecraft:basalt_deltas", "minecraft:textures/entity/iron_golem/iron_golem.png", 1.3F, 4.0F, 2.2F, 340.0D, 18.0D, 0.26D, ServerBossEvent.BossBarColor.WHITE, null, 0, 0, true, List.of(new LootEntry("minecraft:netherite_scrap", 2, 4), new LootEntry("minecraft:diamond", 6, 10)), 0x616161, 0x212121),
    END_DEVOURER("end_devourer", "minecraft:the_end", "minecraft:textures/entity/enderman/enderman.png", 1.3F, 4.0F, 2.2F, 350.0D, 18.0D, 0.28D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:dragon_egg", 1, 1), new LootEntry("minecraft:ender_pearl", 16, 32)), 0x1A1A2E, 0x9D4EDD),
    END_HIGHLANDS_LORD("end_highlands_lord", "minecraft:end_highlands", "minecraft:textures/entity/enderman/enderman.png", 1.3F, 4.0F, 2.2F, 330.0D, 17.0D, 0.28D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:chorus_fruit", 16, 32), new LootEntry("minecraft:diamond", 6, 10)), 0x7E57C2, 0xEDE7F6),
    END_MIDLANDS_WATCHER("end_midlands_watcher", "minecraft:end_midlands", "minecraft:textures/entity/enderman/enderman.png", 1.1F, 3.2F, 1.8F, 300.0D, 16.0D, 0.30D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:ender_pearl", 16, 32), new LootEntry("minecraft:diamond", 4, 8)), 0x9575CD, 0x311B92),
    BARRENS_PHANTOM("barrens_phantom", "minecraft:end_barrens", "minecraft:textures/entity/illager/vex.png", 1.1F, 3.2F, 1.8F, 280.0D, 15.0D, 0.32D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:ender_pearl", 8, 16), new LootEntry("minecraft:diamond", 4, 8)), 0xB39DDB, 0x4A148C),
    SMALL_ISLANDS_LORD("small_islands_lord", "minecraft:small_end_islands", "minecraft:textures/entity/enderman/enderman.png", 1.1F, 3.2F, 1.8F, 260.0D, 14.0D, 0.30D, ServerBossEvent.BossBarColor.PURPLE, null, 0, 0, false, List.of(new LootEntry("minecraft:chorus_fruit", 16, 32), new LootEntry("minecraft:emerald", 6, 10)), 0xCE93D8, 0x6A1B9A);

    private final String id;
    private final String biome;
    private final ResourceLocation texture;
    private final float width;
    private final float height;
    private final float scale;
    private final double hp;
    private final double damage;
    private final double speed;
    private final ServerBossEvent.BossBarColor barColor;
    private final MobEffect hitEffect;
    private final int effectDuration;
    private final int effectAmplifier;
    private final boolean fireImmune;
    private final List<LootEntry> loot;
    private final int eggPrimary;
    private final int eggSecondary;

    BiomeBossType(String id, String biome, String texture, float width, float height,
            float scale, double hp, double damage, double speed,
            ServerBossEvent.BossBarColor barColor, MobEffect hitEffect,
            int effectDuration, int effectAmplifier, boolean fireImmune,
            List<LootEntry> loot, int eggPrimary, int eggSecondary) {
        this.id = id;
        this.biome = biome;
        this.texture = new ResourceLocation(texture);
        this.width = width;
        this.height = height;
        this.scale = scale;
        this.hp = hp;
        this.damage = damage;
        this.speed = speed;
        this.barColor = barColor;
        this.hitEffect = hitEffect;
        this.effectDuration = effectDuration;
        this.effectAmplifier = effectAmplifier;
        this.fireImmune = fireImmune;
        this.loot = loot;
        this.eggPrimary = eggPrimary;
        this.eggSecondary = eggSecondary;
    }

    public String id() { return id; }
    public String biome() { return biome; }
    public ResourceLocation texture() { return texture; }
    public float width() { return width; }
    public float height() { return height; }
    public float scale() { return scale; }
    public double hp() { return hp; }
    public double damage() { return damage; }
    public double speed() { return speed; }
    public ServerBossEvent.BossBarColor barColor() { return barColor; }
    public MobEffect hitEffect() { return hitEffect; }
    public int effectDuration() { return effectDuration; }
    public int effectAmplifier() { return effectAmplifier; }
    public boolean fireImmune() { return fireImmune; }
    public List<LootEntry> loot() { return loot; }
    public int eggPrimary() { return eggPrimary; }
    public int eggSecondary() { return eggSecondary; }

    private static final Map<String, BiomeBossType> BY_ID = new HashMap<>();

    static {
        for (BiomeBossType type : values()) {
            BY_ID.put(type.id, type);
        }
    }

    /** Busca el tipo de jefe que corresponde a un tipo de entidad registrado. */
    public static BiomeBossType fromEntityType(EntityType<?> type) {
        ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(type);
        BiomeBossType found = key != null ? BY_ID.get(key.getPath()) : null;
        return found != null ? found : PLAINS_KING;
    }

    /** Un botin: item de Minecraft, cantidad minima y maxima al morir el jefe. */
    public record LootEntry(String itemId, int min, int max) {
    }
}
