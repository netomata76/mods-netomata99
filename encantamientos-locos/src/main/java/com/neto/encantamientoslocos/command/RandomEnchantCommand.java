package com.neto.encantamientoslocos.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.neto.encantamientoslocos.enchant.RandomEnchant;
import java.util.Optional;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

/**
 * /randomenchant: encanta el objeto de la mano con un encantamiento aleatorio
 * de nivel 11 a 30. Acepta un rango propio: /randomenchant <min> <max>.
 */
public final class RandomEnchantCommand {
    private RandomEnchantCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("randomenchant")
                .requires(source -> source.hasPermission(2))
                .executes(context -> enchant(context.getSource(), 11, 30))
                .then(Commands.argument("min", IntegerArgumentType.integer(1, 100))
                        .then(Commands.argument("max", IntegerArgumentType.integer(1, 100))
                                .executes(context -> enchant(context.getSource(),
                                        IntegerArgumentType.getInteger(context, "min"),
                                        IntegerArgumentType.getInteger(context, "max"))))));
    }

    private static int enchant(CommandSourceStack source, int min, int max) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) {
            source.sendFailure(Component.translatable("message.encantamientoslocos.no_item"));
            return 0;
        }
        if (max < min) {
            int temp = min;
            min = max;
            max = temp;
        }
        Optional<RandomEnchant.Result> result =
                RandomEnchant.applyRandom(stack, min, max, player.getRandom());
        if (result.isEmpty()) {
            source.sendFailure(Component.translatable("message.encantamientoslocos.no_compatible"));
            return 0;
        }
        RandomEnchant.Result applied = result.get();
        source.sendSuccess(() -> Component.translatable("message.encantamientoslocos.success",
                stack.getHoverName(), applied.enchantment().getFullname(applied.level())), false);
        return 1;
    }
}
