package com.neto.encantamientoslocos.enchant;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Logica del encantamiento aleatorio: elige un encantamiento vanilla compatible
 * con el objeto y lo aplica a un nivel por encima de 10 (11 a 30 por defecto).
 * Los niveles se guardan en el NBT del objeto, asi el juego los aplica aunque
 * superen el nivel maximo normal del encantamiento.
 */
public final class RandomEnchant {
    private RandomEnchant() {
    }

    /** Encantamiento aplicado y nivel que recibio. */
    public record Result(Enchantment enchantment, int level) {
    }

    /** Aplica un encantamiento aleatorio al objeto. Vacio si ya no admite mas. */
    public static Optional<Result> applyRandom(ItemStack stack, int minLevel, int maxLevel, RandomSource random) {
        Optional<Enchantment> picked = pickRandomEnchantment(stack, random);
        if (picked.isEmpty()) {
            return Optional.empty();
        }
        Enchantment enchantment = picked.get();
        int level = minLevel + random.nextInt(maxLevel - minLevel + 1);
        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        enchantments.put(enchantment, level);
        EnchantmentHelper.setEnchantments(enchantments, stack);
        return Optional.of(new Result(enchantment, level));
    }

    /** Elige un encantamiento vanilla al azar que el objeto pueda recibir. */
    private static Optional<Enchantment> pickRandomEnchantment(ItemStack stack, RandomSource random) {
        Map<Enchantment, Integer> existing = EnchantmentHelper.getEnchantments(stack);
        List<Enchantment> candidates = ForgeRegistries.ENCHANTMENTS.getValues().stream()
                .filter(enchantment -> !enchantment.isCurse())
                .filter(enchantment -> enchantment.canEnchant(stack))
                .filter(enchantment -> !existing.containsKey(enchantment))
                .filter(enchantment -> existing.keySet().stream()
                        .allMatch(other -> enchantment.isCompatibleWith(other)
                                && other.isCompatibleWith(enchantment)))
                .toList();
        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(candidates.get(random.nextInt(candidates.size())));
    }
}
