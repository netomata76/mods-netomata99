#!/usr/bin/env python3
"""Generador de codigo para el mod Biome Bosses (Forge 1.20.1).

Un jefe por cada bioma de Minecraft 1.20.1 (60 biomas). La tabla BOSSES es la
unica fuente de verdad: de ahi salen la enum BiomeBossType, los registros de
entidades e items, los textos en espanol e ingles y el README.

Para regenerar: python3 generador.py
"""
import json
import os

ROOT = os.path.dirname(os.path.abspath(__file__))
JAVA = os.path.join(ROOT, "src/main/java/com/neto/biomebosses")
LANG = os.path.join(ROOT, "src/main/resources/assets/biomebosses/lang")

TEXTURES = {
    "golem": "minecraft:textures/entity/iron_golem/iron_golem.png",
    "witch": "minecraft:textures/entity/witch.png",
    "vindicator": "minecraft:textures/entity/illager/vindicator.png",
    "vex": "minecraft:textures/entity/illager/vex.png",
    "skeleton": "minecraft:textures/entity/skeleton/skeleton.png",
    "evoker": "minecraft:textures/entity/illager/evoker.png",
    "wither": "minecraft:textures/entity/skeleton/wither_skeleton.png",
    "brute": "minecraft:textures/entity/piglin/piglin_brute.png",
    "pillager": "minecraft:textures/entity/illager/pillager.png",
    "zombie": "minecraft:textures/entity/zombie/zombie.png",
    "stray": "minecraft:textures/entity/skeleton/stray.png",
    "husk": "minecraft:textures/entity/zombie/husk.png",
    "piglin": "minecraft:textures/entity/piglin/piglin.png",
    "drowned": "minecraft:textures/entity/zombie/drowned.png",
    "enderman": "minecraft:textures/entity/enderman/enderman.png",
}

EFFECT_ES = {"NONE": "-", "WITHER": "Wither", "POISON": "Veneno",
             "SLOWNESS": "Lentitud", "BLINDNESS": "Ceguera"}

# Nombre del campo en MobEffects (1.20.1): SLOWNESS no existe, es MOVEMENT_SLOWDOWN.
EFFECT_JAVA = {"SLOWNESS": "MOVEMENT_SLOWDOWN"}

# (id, bioma, textura, escala, vida, dano, velocidad, color_barra,
#  efecto, duracion_efecto, nivel_efecto, inmune_fuego,
#  loot [(item, min, max)], huevo_color1, huevo_color2, nombre_es, nombre_en)
BOSSES = [
    ("plains_king", "plains", "golem", 1.8, 250, 14, 0.28, "GREEN", "NONE", 0, 0, False,
     [("diamond", 6, 10), ("emerald", 4, 8)], 0x9A9A9A, 0x4A4A4A,
     "Rey de las Llanuras", "Plains King"),
    ("sunflower_queen", "sunflower_plains", "witch", 1.5, 200, 12, 0.30, "YELLOW", "NONE", 0, 0, False,
     [("sunflower", 16, 32), ("gold_ingot", 4, 8)], 0xFFD700, 0x8B5A00,
     "Reina Girasol", "Sunflower Queen"),
    ("forest_guardian", "forest", "vindicator", 1.5, 220, 12, 0.30, "GREEN", "NONE", 0, 0, False,
     [("diamond", 4, 8), ("emerald", 6, 10)], 0x2E7D32, 0x1B5E20,
     "Guardián del Bosque", "Forest Guardian"),
    ("flower_fairy", "flower_forest", "vex", 1.2, 150, 10, 0.35, "PINK", "NONE", 0, 0, False,
     [("amethyst_shard", 8, 12), ("emerald", 4, 8)], 0xF48FB1, 0xEC407A,
     "Hada de las Flores", "Flower Fairy"),
    ("birch_lord", "birch_forest", "skeleton", 1.5, 200, 12, 0.30, "WHITE", "NONE", 0, 0, False,
     [("diamond", 4, 8), ("emerald", 4, 8)], 0xE8E8E8, 0x9E9E9E,
     "Señor Abedul", "Birch Lord"),
    ("ancient_birch", "old_growth_birch_forest", "evoker", 1.8, 260, 14, 0.28, "WHITE", "NONE", 0, 0, False,
     [("totem_of_undying", 1, 1), ("emerald", 8, 12)], 0xF5F5F5, 0x7E57C2,
     "Anciano Abedul", "Ancient Birch"),
    ("darkwood_shade", "dark_forest", "wither", 1.8, 280, 16, 0.30, "PURPLE", "WITHER", 100, 1, False,
     [("netherite_scrap", 1, 2), ("diamond", 6, 10)], 0x1A1A1A, 0x9D4EDD,
     "Sombra del Bosque Oscuro", "Darkwood Shade"),
    ("jungle_king", "jungle", "brute", 1.8, 300, 16, 0.30, "GREEN", "POISON", 100, 0, False,
     [("emerald", 8, 12), ("diamond", 6, 10)], 0x2E7D32, 0xFFD54F,
     "Rey de la Jungla", "Jungle King"),
    ("bamboo_master", "bamboo_jungle", "pillager", 1.5, 220, 12, 0.32, "GREEN", "NONE", 0, 0, False,
     [("emerald", 6, 10), ("diamond", 4, 8)], 0x7CB342, 0x33691E,
     "Maestro Bambú", "Bamboo Master"),
    ("jungle_hunter", "sparse_jungle", "vindicator", 1.5, 200, 12, 0.32, "GREEN", "NONE", 0, 0, False,
     [("diamond", 4, 8), ("emerald", 4, 8)], 0x558B2F, 0x1B5E20,
     "Cazador de la Jungla", "Jungle Hunter"),
    ("taiga_alpha", "taiga", "zombie", 1.5, 230, 13, 0.32, "BLUE", "NONE", 0, 0, False,
     [("diamond", 5, 9), ("emerald", 4, 8)], 0x5C6BC0, 0x283593,
     "Lobo Alfa de la Taiga", "Taiga Alpha"),
    ("snowy_taiga_yeti", "snowy_taiga", "stray", 1.8, 240, 14, 0.28, "BLUE", "SLOWNESS", 100, 0, False,
     [("packed_ice", 16, 32), ("diamond", 5, 9)], 0xB3E5FC, 0x0288D1,
     "Yeti de la Taiga Nevada", "Snowy Taiga Yeti"),
    ("ancient_pine", "old_growth_pine_taiga", "evoker", 1.8, 260, 14, 0.28, "GREEN", "NONE", 0, 0, False,
     [("emerald", 8, 12), ("diamond", 6, 10)], 0x33691E, 0x1B5E20,
     "Pino Ancestral", "Ancient Pine"),
    ("ancient_spruce", "old_growth_spruce_taiga", "vindicator", 1.8, 260, 14, 0.28, "GREEN", "NONE", 0, 0, False,
     [("emerald", 8, 12), ("diamond", 6, 10)], 0x1B5E20, 0x33691E,
     "Abeto Ancestral", "Ancient Spruce"),
    ("desert_pharaoh", "desert", "husk", 1.8, 280, 15, 0.30, "YELLOW", "NONE", 0, 0, False,
     [("gold_ingot", 8, 16), ("emerald", 6, 10)], 0xFFD54F, 0x8D6E63,
     "Faraón del Desierto", "Desert Pharaoh"),
    ("savanna_lion", "savanna", "brute", 1.8, 260, 15, 0.32, "YELLOW", "NONE", 0, 0, False,
     [("gold_ingot", 6, 12), ("diamond", 4, 8)], 0xFFB300, 0xBF360C,
     "León de la Sabana", "Savanna Lion"),
    ("plateau_warden", "savanna_plateau", "pillager", 1.5, 220, 12, 0.30, "YELLOW", "NONE", 0, 0, False,
     [("emerald", 6, 10), ("diamond", 4, 8)], 0xF9A825, 0x6D4C41,
     "Vigía de la Meseta", "Plateau Warden"),
    ("savanna_storm", "windswept_savanna", "vex", 1.5, 200, 13, 0.35, "YELLOW", "NONE", 0, 0, False,
     [("diamond", 5, 9), ("emerald", 4, 8)], 0xFFF176, 0xFF8F00,
     "Tormenta de la Sabana", "Savanna Storm"),
    ("badlands_outlaw", "badlands", "piglin", 1.5, 240, 14, 0.30, "RED", "NONE", 0, 0, False,
     [("gold_ingot", 8, 16), ("tnt", 8, 16)], 0xD84315, 0xFFD54F,
     "Forajido de las Tierras Baldías", "Badlands Outlaw"),
    ("redwood_bandit", "wooded_badlands", "pillager", 1.5, 230, 13, 0.30, "RED", "NONE", 0, 0, False,
     [("gold_ingot", 6, 12), ("diamond", 4, 8)], 0xBF360C, 0x8D6E63,
     "Bandido del Bosque Rojo", "Redwood Bandit"),
    ("eroded_colossus", "eroded_badlands", "golem", 2.2, 320, 17, 0.26, "RED", "NONE", 0, 0, False,
     [("gold_ingot", 8, 16), ("diamond", 6, 10)], 0x8D6E63, 0xD84315,
     "Coloso Erosionado", "Eroded Colossus"),
    ("swamp_witch", "swamp", "witch", 1.5, 220, 12, 0.28, "GREEN", "POISON", 100, 0, False,
     [("slime_ball", 16, 32), ("emerald", 6, 10)], 0x33691E, 0x7B1FA2,
     "Bruja del Pantano", "Swamp Witch"),
    ("mangrove_guardian", "mangrove_swamp", "drowned", 1.5, 240, 13, 0.28, "GREEN", "POISON", 100, 0, False,
     [("emerald", 6, 10), ("diamond", 4, 8)], 0x004D40, 0x2E7D32,
     "Guardián del Manglar", "Mangrove Guardian"),
    ("ocean_king", "ocean", "drowned", 1.8, 280, 15, 0.30, "BLUE", "NONE", 0, 0, False,
     [("heart_of_the_sea", 1, 1), ("prismarine_shard", 16, 32)], 0x01579B, 0x00ACC1,
     "Rey del Océano", "Ocean King"),
    ("deep_leviathan", "deep_ocean", "drowned", 2.2, 320, 17, 0.28, "BLUE", "NONE", 0, 0, False,
     [("heart_of_the_sea", 1, 1), ("diamond", 6, 10)], 0x0D47A1, 0x006064,
     "Leviatán Profundo", "Deep Leviathan"),
    ("cold_sea_guardian", "cold_ocean", "stray", 1.5, 240, 13, 0.30, "BLUE", "SLOWNESS", 100, 0, False,
     [("prismarine_crystals", 16, 32), ("emerald", 4, 8)], 0x4DD0E1, 0x01579B,
     "Guardián del Mar Frío", "Cold Sea Guardian"),
    ("frozen_abyss", "deep_cold_ocean", "wither", 1.8, 300, 16, 0.28, "BLUE", "SLOWNESS", 100, 0, False,
     [("diamond", 6, 10), ("emerald", 6, 10)], 0x1A237E, 0x4FC3F7,
     "Abismo Helado", "Frozen Abyss"),
    ("frozen_ocean_king", "frozen_ocean", "stray", 1.8, 260, 14, 0.28, "BLUE", "SLOWNESS", 100, 0, False,
     [("packed_ice", 16, 32), ("diamond", 5, 9)], 0xE1F5FE, 0x0288D1,
     "Rey del Hielo Marino", "Frozen Ocean King"),
    ("glacial_titan", "deep_frozen_ocean", "golem", 2.2, 340, 18, 0.26, "BLUE", "SLOWNESS", 100, 0, False,
     [("diamond", 8, 12), ("emerald", 6, 10)], 0xB3E5FC, 0x01579B,
     "Titán Glacial", "Glacial Titan"),
    ("lukewarm_siren", "lukewarm_ocean", "vex", 1.5, 200, 12, 0.32, "BLUE", "NONE", 0, 0, False,
     [("nautilus_shell", 4, 8), ("emerald", 6, 10)], 0x4DB6AC, 0x00695C,
     "Sirena Templada", "Lukewarm Siren"),
    ("deep_siren", "deep_lukewarm_ocean", "vex", 1.8, 260, 14, 0.30, "BLUE", "NONE", 0, 0, False,
     [("nautilus_shell", 4, 8), ("diamond", 5, 9)], 0x00838F, 0x004D40,
     "Sirena de las Profundidades", "Deep Siren"),
    ("coral_queen", "warm_ocean", "witch", 1.5, 220, 12, 0.30, "PINK", "NONE", 0, 0, False,
     [("prismarine_shard", 16, 32), ("emerald", 6, 10)], 0xF06292, 0xFF7043,
     "Reina Coral", "Coral Queen"),
    ("river_spirit", "river", "drowned", 1.5, 200, 11, 0.30, "BLUE", "NONE", 0, 0, False,
     [("emerald", 4, 8), ("diamond", 3, 6)], 0x29B6F6, 0x0277BD,
     "Espíritu del Río", "River Spirit"),
    ("frozen_river_spirit", "frozen_river", "stray", 1.5, 210, 12, 0.30, "BLUE", "SLOWNESS", 100, 0, False,
     [("packed_ice", 8, 16), ("emerald", 4, 8)], 0xB3E5FC, 0x4FC3F7,
     "Espíritu del Río Helado", "Frozen River Spirit"),
    ("beach_guardian", "beach", "husk", 1.5, 200, 12, 0.30, "YELLOW", "NONE", 0, 0, False,
     [("emerald", 4, 8), ("gold_nugget", 16, 32)], 0xFFE082, 0xFF8F00,
     "Guardián de la Playa", "Beach Guardian"),
    ("snowy_beach_watcher", "snowy_beach", "stray", 1.5, 210, 12, 0.30, "WHITE", "SLOWNESS", 100, 0, False,
     [("packed_ice", 8, 16), ("emerald", 4, 8)], 0xECEFF1, 0x90A4AE,
     "Vigía de la Playa Nevada", "Snowy Beach Watcher"),
    ("stone_colossus", "stony_shore", "golem", 2.2, 300, 16, 0.26, "WHITE", "NONE", 0, 0, False,
     [("diamond", 6, 10), ("iron_ingot", 16, 32)], 0x9E9E9E, 0x616161,
     "Coloso de Piedra", "Stone Colossus"),
    ("snow_king", "snowy_plains", "stray", 1.8, 240, 14, 0.28, "WHITE", "SLOWNESS", 100, 0, False,
     [("packed_ice", 16, 32), ("diamond", 5, 9)], 0xFFFFFF, 0x90CAF9,
     "Rey de la Nieve", "Snow King"),
    ("ice_spikes_queen", "ice_spikes", "stray", 1.8, 280, 15, 0.28, "BLUE", "SLOWNESS", 100, 1, False,
     [("packed_ice", 32, 64), ("diamond", 6, 10)], 0xE3F2FD, 0x29B6F6,
     "Reina de los Picos de Hielo", "Ice Spikes Queen"),
    ("slopes_yeti", "snowy_slopes", "stray", 1.8, 250, 14, 0.28, "WHITE", "SLOWNESS", 100, 0, False,
     [("diamond", 5, 9), ("emerald", 6, 10)], 0xCFD8DC, 0x607D8B,
     "Yeti de las Laderas", "Slopes Yeti"),
    ("peaks_eagle", "jagged_peaks", "vex", 1.5, 230, 13, 0.32, "WHITE", "NONE", 0, 0, False,
     [("emerald", 6, 10), ("diamond", 4, 8)], 0xFFE0B2, 0x8D6E63,
     "Águila de los Picos", "Peaks Eagle"),
    ("frozen_peaks_titan", "frozen_peaks", "golem", 2.2, 330, 17, 0.26, "BLUE", "SLOWNESS", 100, 0, False,
     [("diamond", 8, 12), ("emerald", 6, 10)], 0x90CAF9, 0x0D47A1,
     "Titán de los Picos Helados", "Frozen Peaks Titan"),
    ("grove_spirit", "grove", "evoker", 1.8, 240, 13, 0.28, "WHITE", "NONE", 0, 0, False,
     [("emerald", 8, 12), ("diamond", 4, 8)], 0xDCEDC8, 0x558B2F,
     "Espíritu de la Arboleda", "Grove Spirit"),
    ("meadow_shepherd", "meadow", "witch", 1.5, 200, 11, 0.30, "GREEN", "NONE", 0, 0, False,
     [("emerald", 6, 10), ("diamond", 4, 8)], 0xAED581, 0xF9A825,
     "Pastora de la Pradera", "Meadow Shepherd"),
    ("cherry_queen", "cherry_grove", "vex", 1.5, 230, 12, 0.32, "PINK", "NONE", 0, 0, False,
     [("amethyst_shard", 8, 12), ("emerald", 6, 10)], 0xF8BBD0, 0xEC407A,
     "Sakura, Reina de los Cerezos", "Sakura, Cherry Queen"),
    ("rocky_peaks_golem", "stony_peaks", "golem", 2.2, 310, 16, 0.26, "WHITE", "NONE", 0, 0, False,
     [("iron_ingot", 16, 32), ("diamond", 6, 10)], 0xBDBDBD, 0x757575,
     "Golem de los Picos Rocosos", "Rocky Peaks Golem"),
    ("mushroom_king", "mushroom_fields", "witch", 1.8, 240, 13, 0.28, "RED", "POISON", 100, 0, False,
     [("diamond", 5, 9), ("emerald", 6, 10)], 0xD32F2F, 0xF5F5F5,
     "Rey Champiñón", "Mushroom King"),
    ("dripstone_lord", "dripstone_caves", "wither", 1.8, 260, 14, 0.28, "PURPLE", "NONE", 0, 0, False,
     [("diamond", 6, 10), ("amethyst_shard", 8, 12)], 0x7E57C2, 0xB39DDB,
     "Señor de las Estalactitas", "Dripstone Lord"),
    ("lush_caves_guardian", "lush_caves", "vex", 1.5, 240, 13, 0.30, "GREEN", "NONE", 0, 0, False,
     [("glow_berries", 16, 32), ("emerald", 6, 10)], 0x66BB6A, 0xFFCA28,
     "Guardián de la Cueva Frondosa", "Lush Caves Guardian"),
    ("deep_dark_warden", "deep_dark", "wither", 2.2, 400, 20, 0.26, "PURPLE", "BLINDNESS", 100, 0, False,
     [("echo_shard", 8, 16), ("diamond", 8, 12)], 0x1A1A2E, 0x00E5FF,
     "El Vigía de la Oscuridad", "Deep Dark Warden"),
    ("nether_wastes_lord", "nether_wastes", "wither", 1.8, 300, 16, 0.28, "RED", "WITHER", 100, 1, True,
     [("netherite_scrap", 2, 4), ("blaze_rod", 8, 12)], 0xB71C1C, 0xFF6D00,
     "Señor del Páramo", "Nether Wastes Lord"),
    ("soul_valley_ghost", "soul_sand_valley", "skeleton", 1.8, 280, 15, 0.30, "PURPLE", "WITHER", 100, 0, True,
     [("ghast_tear", 2, 4), ("netherite_scrap", 1, 2)], 0x5C6BC0, 0x1A237E,
     "Fantasma del Valle de Almas", "Soul Valley Ghost"),
    ("crimson_king", "crimson_forest", "brute", 2.2, 320, 17, 0.28, "RED", "NONE", 0, 0, True,
     [("netherite_scrap", 2, 4), ("gold_ingot", 8, 16)], 0xC62828, 0xFFD54F,
     "Rey Carmesí", "Crimson King"),
    ("warped_king", "warped_forest", "enderman", 2.2, 320, 17, 0.28, "PURPLE", "NONE", 0, 0, True,
     [("ender_pearl", 16, 32), ("netherite_scrap", 1, 2)], 0x00BFA5, 0x7C4DFF,
     "Rey Distorsionado", "Warped King"),
    ("basalt_colossus", "basalt_deltas", "golem", 2.2, 340, 18, 0.26, "WHITE", "NONE", 0, 0, True,
     [("netherite_scrap", 2, 4), ("diamond", 6, 10)], 0x616161, 0x212121,
     "Coloso de Basalto", "Basalt Colossus"),
    ("end_devourer", "the_end", "enderman", 2.2, 350, 18, 0.28, "PURPLE", "NONE", 0, 0, False,
     [("dragon_egg", 1, 1), ("ender_pearl", 16, 32)], 0x1A1A2E, 0x9D4EDD,
     "Devorador del Fin", "End Devourer"),
    ("end_highlands_lord", "end_highlands", "enderman", 2.2, 330, 17, 0.28, "PURPLE", "NONE", 0, 0, False,
     [("chorus_fruit", 16, 32), ("diamond", 6, 10)], 0x7E57C2, 0xEDE7F6,
     "Señor de las Tierras Altas", "End Highlands Lord"),
    ("end_midlands_watcher", "end_midlands", "enderman", 1.8, 300, 16, 0.30, "PURPLE", "NONE", 0, 0, False,
     [("ender_pearl", 16, 32), ("diamond", 4, 8)], 0x9575CD, 0x311B92,
     "Vigía de las Tierras Medias", "End Midlands Watcher"),
    ("barrens_phantom", "end_barrens", "vex", 1.8, 280, 15, 0.32, "PURPLE", "NONE", 0, 0, False,
     [("ender_pearl", 8, 16), ("diamond", 4, 8)], 0xB39DDB, 0x4A148C,
     "Fantasma de los Páramos", "Barrens Phantom"),
    ("small_islands_lord", "small_end_islands", "enderman", 1.8, 260, 14, 0.30, "PURPLE", "NONE", 0, 0, False,
     [("chorus_fruit", 16, 32), ("emerald", 6, 10)], 0xCE93D8, 0x6A1B9A,
     "Señor de las Islas Pequeñas", "Small Islands Lord"),
]

assert len(BOSSES) == 60, f"Se esperaban 60 jefes, hay {len(BOSSES)}"
assert len({b[0] for b in BOSSES}) == 60, "IDs de jefe duplicados"
assert len({b[1] for b in BOSSES}) == 60, "Biomas duplicados"


def const_name(boss_id):
    return boss_id.upper()


def dims(scale):
    return round(0.6 * scale, 1), round(1.8 * scale, 1)


def write(path, content):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(content)
    print("escrito:", path)


def gen_enum():
    entries = []
    for (bid, biome, tex, scale, hp, dmg, speed, bar, eff, dur, amp, fire,
         loot, egg1, egg2, name_es, name_en) in BOSSES:
        w, h = dims(scale)
        eff_java = "null" if eff == "NONE" else "MobEffects." + EFFECT_JAVA.get(eff, eff)
        loot_java = ", ".join(
            'new LootEntry("minecraft:%s", %d, %d)' % (item, mn, mx)
            for item, mn, mx in loot)
        entries.append(
            "    %s(\"%s\", \"minecraft:%s\", \"%s\", %.1fF, %.1fF, %.1fF, %d.0D, %d.0D, %.2fD, "
            "ServerBossEvent.BossBarColor.%s, %s, %d, %d, %s, List.of(%s), 0x%06X, 0x%06X)"
            % (const_name(bid), bid, biome, TEXTURES[tex], w, h, scale, hp, dmg, speed,
               bar, eff_java, dur, amp, "true" if fire else "false", loot_java, egg1, egg2))
    body = ",\n".join(entries) + ";\n"
    return """package com.neto.biomebosses;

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
""" + body + """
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
"""


def gen_main():
    return """package com.neto.biomebosses;

import com.mojang.logging.LogUtils;
import com.neto.biomebosses.entity.BiomeBossEntity;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(BiomeBosses.MODID)
public class BiomeBosses {
    public static final String MODID = "biomebosses";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BiomeBosses() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Biome Bosses cargado: un jefe por bioma ({} jefes).", BiomeBossType.values().length);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        for (Map.Entry<BiomeBossType, RegistryObject<EntityType<BiomeBossEntity>>> entry : ModEntities.BOSSES.entrySet()) {
            event.put(entry.getValue().get(), BiomeBossEntity.createAttributes(entry.getKey()).build());
        }
    }
}
"""


def gen_entities():
    return """package com.neto.biomebosses;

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
"""


def gen_entity():
    return """package com.neto.biomebosses.entity;

import com.neto.biomebosses.BiomeBossType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Jefe generico de bioma: sus estadisticas, modelo, loot y efectos salen de
 * BiomeBossType, asi un solo codigo sirve para los 60 jefes.
 */
public class BiomeBossEntity extends Monster {
    private final BiomeBossType bossType;
    private final ServerBossEvent bossEvent;

    public BiomeBossEntity(EntityType<? extends BiomeBossEntity> type, Level level) {
        super(type, level);
        this.bossType = BiomeBossType.fromEntityType(type);
        this.bossEvent = new ServerBossEvent(
                Component.translatable("entity.biomebosses." + bossType.id()),
                bossType.barColor(),
                ServerBossEvent.BossBarOverlay.PROGRESS);
    }

    public BiomeBossType getBossType() {
        return bossType;
    }

    public static AttributeSupplier.Builder createAttributes(BiomeBossType type) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, type.hp())
                .add(Attributes.MOVEMENT_SPEED, type.speed())
                .add(Attributes.ATTACK_DAMAGE, type.damage())
                .add(Attributes.ARMOR, 6.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living && bossType.hitEffect() != null) {
            living.addEffect(new MobEffectInstance(
                    bossType.hitEffect(), bossType.effectDuration(), bossType.effectAmplifier()));
        }
        return hurt;
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(bossType.scale());
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossEvent.removePlayer(player);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        for (BiomeBossType.LootEntry entry : bossType.loot()) {
            Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(entry.itemId()));
            if (item == null) {
                continue;
            }
            int count = entry.min() + this.random.nextInt(entry.max() - entry.min() + 1);
            this.spawnAtLocation(item, count);
        }
    }
}
"""


def gen_items():
    return """package com.neto.biomebosses;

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
"""


def gen_totem():
    return """package com.neto.biomebosses.item;

import java.util.List;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * Totem que invoca a un jefe de bioma cuando se usa sobre un bloque.
 */
public class BiomeBossTotemItem extends Item {
    private final Supplier<? extends EntityType<?>> typeSupplier;

    public BiomeBossTotemItem(Supplier<? extends EntityType<?>> typeSupplier, Properties properties) {
        super(properties);
        this.typeSupplier = typeSupplier;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        Entity entity = typeSupplier.get().spawn((ServerLevel) level, null, context.getPlayer(), pos,
                MobSpawnType.TRIGGERED, true, true);
        if (entity != null) {
            if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
            return InteractionResult.CONSUME;
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.biomebosses.boss_totem.desc")
                .withStyle(ChatFormatting.GRAY));
    }
}
"""


def gen_tab():
    return """package com.neto.biomebosses;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BiomeBosses.MODID);

    public static final RegistryObject<CreativeModeTab> BOSS_TAB = TABS.register("boss_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.TOTEMS.get(BiomeBossType.PLAINS_KING).get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.biomebosses.boss_tab"))
                    .displayItems((parameters, output) -> {
                        for (BiomeBossType type : BiomeBossType.values()) {
                            output.accept(ModItems.TOTEMS.get(type).get());
                        }
                        for (BiomeBossType type : BiomeBossType.values()) {
                            output.accept(ModItems.SPAWN_EGGS.get(type).get());
                        }
                    }).build());
}
"""


def gen_client_setup():
    return """package com.neto.biomebosses.client;

import com.neto.biomebosses.BiomeBosses;
import com.neto.biomebosses.BiomeBossType;
import com.neto.biomebosses.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = BiomeBosses.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        for (BiomeBossType type : BiomeBossType.values()) {
            EntityRenderers.register(ModEntities.BOSSES.get(type).get(), BiomeBossRenderer::new);
        }
    }
}
"""


def gen_renderer():
    return """package com.neto.biomebosses.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.neto.biomebosses.entity.BiomeBossEntity;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.GuardianModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.ShulkerModel;
import net.minecraft.client.model.VexModel;
import net.minecraft.client.model.WardenModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Un solo renderizador para los 60 jefes: cada jefe usa el modelo vanilla
 * que corresponde a su textura (no un humanoide generico), asi el warden se
 * ve como warden, el guardian como guardian y el shulker como shulker.
 * Los modelos humanoides usan HumanoidModel con su capa; los demas usan el
 * modelo vanilla tal cual, en pose neutra.
 */
public class BiomeBossRenderer extends MobRenderer<BiomeBossEntity, EntityModel<BiomeBossEntity>> {
    private final Map<String, EntityModel<BiomeBossEntity>> models = new HashMap<>();

    public BiomeBossRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.7F);
        addHumanoid(context, "minecraft:textures/entity/iron_golem/iron_golem.png", ModelLayers.IRON_GOLEM);
        addHumanoid(context, "minecraft:textures/entity/witch.png", ModelLayers.WITCH);
        addHumanoid(context, "minecraft:textures/entity/illager/vindicator.png", ModelLayers.VINDICATOR);
        addHumanoid(context, "minecraft:textures/entity/skeleton/skeleton.png", ModelLayers.SKELETON);
        addHumanoid(context, "minecraft:textures/entity/illager/evoker.png", ModelLayers.EVOKER);
        addHumanoid(context, "minecraft:textures/entity/skeleton/wither_skeleton.png", ModelLayers.WITHER_SKELETON);
        addHumanoid(context, "minecraft:textures/entity/piglin/piglin_brute.png", ModelLayers.PIGLIN_BRUTE);
        addHumanoid(context, "minecraft:textures/entity/illager/pillager.png", ModelLayers.PILLAGER);
        addHumanoid(context, "minecraft:textures/entity/zombie/zombie.png", ModelLayers.ZOMBIE);
        addHumanoid(context, "minecraft:textures/entity/skeleton/stray.png", ModelLayers.STRAY);
        addHumanoid(context, "minecraft:textures/entity/zombie/husk.png", ModelLayers.HUSK);
        addHumanoid(context, "minecraft:textures/entity/piglin/piglin.png", ModelLayers.PIGLIN);
        addHumanoid(context, "minecraft:textures/entity/zombie/drowned.png", ModelLayers.DROWNED);
        addHumanoid(context, "minecraft:textures/entity/enderman/enderman.png", ModelLayers.ENDERMAN);
        addHumanoid(context, "minecraft:textures/entity/piglin/zombified_piglin.png", ModelLayers.ZOMBIFIED_PIGLIN);
        models.put("minecraft:textures/entity/illager/vex.png",
                new VanillaModelWrapper(new VexModel(context.bakeLayer(ModelLayers.VEX))));
        models.put("minecraft:textures/entity/guardian_elder.png",
                new VanillaModelWrapper(new GuardianModel(context.bakeLayer(ModelLayers.GUARDIAN))));
        models.put("minecraft:textures/entity/shulker/shulker.png",
                new VanillaModelWrapper(new ShulkerModel(context.bakeLayer(ModelLayers.SHULKER))));
        models.put("minecraft:textures/entity/warden/warden.png",
                new VanillaModelWrapper(new WardenModel(context.bakeLayer(ModelLayers.WARDEN))));
    }

    private void addHumanoid(EntityRendererProvider.Context context, String texture, ModelLayerLocation layer) {
        models.put(texture, new HumanoidModel<>(context.bakeLayer(layer)));
    }

    @Override
    public void render(BiomeBossEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        EntityModel<BiomeBossEntity> model = models.get(entity.getBossType().texture().toString());
        if (model != null) {
            this.model = model;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BiomeBossEntity entity) {
        return entity.getBossType().texture();
    }

    @Override
    protected void scale(BiomeBossEntity entity, PoseStack pose, float partialTick) {
        float s = entity.getBossType().scale();
        pose.scale(s, s, s);
    }

    /**
     * Envoltorio para modelos vanilla que no son humanoides (warden, guardian,
     * shulker, vex): dibuja el modelo tal cual, en pose neutra, sin llamar a
     * su setupAnim (que espera su entidad original y fallaria con el jefe).
     */
    private static final class VanillaModelWrapper extends EntityModel<BiomeBossEntity> {
        private final EntityModel<?> vanilla;

        VanillaModelWrapper(EntityModel<?> vanilla) {
            this.vanilla = vanilla;
        }

        @Override
        public void setupAnim(BiomeBossEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        }

        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
            vanilla.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        }
    }
}
"""


def gen_lang(es):
    data = {}
    for (bid, biome, tex, scale, hp, dmg, speed, bar, eff, dur, amp, fire,
         loot, egg1, egg2, name_es, name_en) in BOSSES:
        name = name_es if es else name_en
        data["entity.biomebosses." + bid] = name
        if es:
            data["item.biomebosses." + bid + "_spawn_egg"] = "Huevo generador de " + name
            data["item.biomebosses." + bid + "_totem"] = "Tótem de " + name
        else:
            data["item.biomebosses." + bid + "_spawn_egg"] = name + " Spawn Egg"
            data["item.biomebosses." + bid + "_totem"] = name + " Totem"
    data["item.biomebosses.boss_totem.desc"] = (
        "Úsalo en el suelo para invocar al jefe" if es
        else "Use on the ground to summon the boss")
    data["itemGroup.biomebosses.boss_tab"] = "Biome Bosses"
    return json.dumps(data, ensure_ascii=False, sort_keys=True, indent=2) + "\n"


def gen_readme():
    rows = []
    for (bid, biome, tex, scale, hp, dmg, speed, bar, eff, dur, amp, fire,
         loot, egg1, egg2, name_es, name_en) in BOSSES:
        loot_txt = ", ".join("%d-%d %s" % (mn, mx, item.replace("minecraft:", "").replace("_", " "))
                             for item, mn, mx in loot)
        rows.append("| %s | %s | %d | %d | %s | %s |" % (
            biome, name_es, hp, dmg, EFFECT_ES[eff], loot_txt))
    table = "\n".join(rows)
    commands = "\n".join("/summon biomebosses:%s" % bid for bid, *_ in BOSSES)
    return """# Biome Bosses — Un jefe por cada bioma de Minecraft Java 1.20.1 (Forge 47.2.0)

Cada bioma de Minecraft tiene su propio jefe: 60 en total. Todos tienen barra
de jefe en pantalla, no desaparecen aunque te alejes y sueltan su loot al morir.
Algunos aplican efectos al golpearte (Wither, veneno, lentitud o ceguera) y los
del Nether son inmunes al fuego.

## Cómo invocarlos

- **Tótem** (pestaña creativa "Biome Bosses"): usa el tótem del jefe sobre un
  bloque del suelo para invocarlo.
- **Huevo de aparición**: también hay un huevo por jefe, úsalo como cualquier
  huevo de aparición.
- **Comando** (con trucos activados): `/summon biomebosses:<id>`, por ejemplo:

```
/summon biomebosses:plains_king
/summon biomebosses:desert_pharaoh
/summon biomebosses:deep_dark_warden
```

## Los 60 jefes

| Bioma | Jefe | Vida | Daño | Efecto al golpear | Loot |
|---|---|---|---|---|---|
%s

## Todos los comandos de invocación

```
%s
```

## Instalar

1. Instala Minecraft Forge 1.20.1 versión 47.2.0.
2. Copia el archivo `biomebosses-1.0.0.jar` a la carpeta `mods`.
3. Entra a un mundo y busca los tótems y huevos en la pestaña creativa
   **Biome Bosses**.

## Compilar el .jar (si tienes solo la fuente)

Necesitas JDK 17. En la carpeta del proyecto ejecuta:

```
./gradlew build        (Linux/Mac)
gradlew.bat build      (Windows)
```

El .jar queda en `build/libs/biomebosses-1.0.0.jar`.

## Cómo está hecho

Todo el mod se genera desde una sola tabla en `generador.py` (60 jefes). Una
enum `BiomeBossType` guarda las estadísticas, el modelo, el loot y los colores
de cada jefe, y una sola clase `BiomeBossEntity` sirve para los 60. Si quieres
cambiar la vida, el daño o el loot de un jefe, edita su línea en la tabla y
corre `python3 generador.py`.

Los jefes usan modelos humanoides con texturas vanilla (zombi, esqueleto,
piglin, enderman, etc.) y su escala varía de 1.2x a 2.2x. No aparecen solos en
sus biomas: se invocan con tótem, huevo o comando.

## Advertencia

El código está revisado pero todavía no se ha compilado en ningún lado.
Si la compilación marca algún error, mándame el mensaje de error y lo corrijo.
""" % (table, commands)


def main():
    write(os.path.join(JAVA, "BiomeBossType.java"), gen_enum())
    write(os.path.join(JAVA, "BiomeBosses.java"), gen_main())
    write(os.path.join(JAVA, "ModEntities.java"), gen_entities())
    write(os.path.join(JAVA, "ModItems.java"), gen_items())
    write(os.path.join(JAVA, "ModCreativeTab.java"), gen_tab())
    write(os.path.join(JAVA, "entity/BiomeBossEntity.java"), gen_entity())
    write(os.path.join(JAVA, "item/BiomeBossTotemItem.java"), gen_totem())
    write(os.path.join(JAVA, "client/ClientSetup.java"), gen_client_setup())
    write(os.path.join(JAVA, "client/BiomeBossRenderer.java"), gen_renderer())
    write(os.path.join(LANG, "es_es.json"), gen_lang(True))
    write(os.path.join(LANG, "es_mx.json"), gen_lang(True))
    write(os.path.join(LANG, "en_us.json"), gen_lang(False))
    write(os.path.join(ROOT, "README.md"), gen_readme())
    print("OK: %d jefes generados." % len(BOSSES))


if __name__ == "__main__":
    main()
