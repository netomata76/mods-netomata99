package com.neto.encantamientoslocos.item;

import com.neto.encantamientoslocos.enchant.RandomEnchant;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

/**
 * Tomo del Caos: con clic derecho aplica un encantamiento aleatorio de nivel
 * 11 a 30 al objeto que lleves en la otra mano. Se consume al usarse.
 */
public class ChaosTomeItem extends Item {
    public ChaosTomeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack tome = player.getItemInHand(hand);
        ItemStack target = hand == InteractionHand.MAIN_HAND
                ? player.getOffhandItem()
                : player.getMainHandItem();

        if (target.isEmpty()) {
            if (!level.isClientSide()) {
                player.displayClientMessage(
                        Component.translatable("message.encantamientoslocos.no_target"), true);
            }
            return InteractionResultHolder.fail(tome);
        }

        if (level.isClientSide()) {
            return InteractionResultHolder.success(tome);
        }

        Optional<RandomEnchant.Result> result =
                RandomEnchant.applyRandom(target, 11, 30, player.getRandom());
        if (result.isEmpty()) {
            player.displayClientMessage(
                    Component.translatable("message.encantamientoslocos.no_compatible"), true);
            return InteractionResultHolder.fail(tome);
        }

        RandomEnchant.Result applied = result.get();
        player.displayClientMessage(Component.translatable("message.encantamientoslocos.success",
                target.getHoverName(), applied.enchantment().getFullname(applied.level())), false);

        BlockPos pos = player.blockPosition();
        level.playSound(null, pos, SoundEvents.ENCHANTMENT_TABLE_USE,
                SoundSource.PLAYERS, 1.0F, 1.0F);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.ENCHANT,
                    player.getX(), player.getY() + 1.0D, player.getZ(),
                    30, 0.5D, 0.5D, 0.5D, 0.5D);
        }

        if (!player.getAbilities().instabuild) {
            tome.shrink(1);
        }
        return InteractionResultHolder.consume(tome);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.encantamientoslocos.chaos_tome.desc")
                .withStyle(ChatFormatting.GRAY));
    }
}
