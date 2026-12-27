package com.neto.pesadilla.item;

import com.neto.pesadilla.entity.GhostEntity;
import com.neto.pesadilla.entity.ShadeEntity;
import com.neto.pesadilla.entity.StalkerEntity;
import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Vela Bendita: al usarla con clic derecho repele a las criaturas de la
 * pesadilla que esten cerca (les hace dano y aleja al Acechador).
 * Tiene 8 usos y 5 segundos de enfriamiento.
 */
public class BlessedCandleItem extends Item {
    public BlessedCandleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            List<Mob> horrors = level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(12.0D),
                    e -> e instanceof StalkerEntity || e instanceof GhostEntity || e instanceof ShadeEntity);
            DamageSources sources = level.damageSources();
            for (Mob horror : horrors) {
                if (horror instanceof StalkerEntity stalker) {
                    double x = stalker.getX() + (stalker.getRandom().nextDouble() - 0.5D) * 40.0D;
                    double z = stalker.getZ() + (stalker.getRandom().nextDouble() - 0.5D) * 40.0D;
                    stalker.randomTeleport(x, stalker.getY(), z, true);
                }
                horror.hurt(sources.magic(), 10.0F);
                horror.setDeltaMovement(horror.getDeltaMovement().add(
                        (horror.getX() - player.getX()) * 0.1D, 0.3D, (horror.getZ() - player.getZ()) * 0.1D));
            }
            if (!horrors.isEmpty()) {
                ((ServerLevel) level).sendParticles(ParticleTypes.SOUL, player.getX(), player.getY() + 1.0D, player.getZ(), 30, 2.0D, 1.0D, 2.0D, 0.05D);
                level.playSound(null, player.blockPosition(), SoundEvents.BLOCK_BELL_USE, SoundSource.PLAYERS, 1.0F, 1.2F);
                player.displayClientMessage(Component.translatable("item.pesadilla.blessed_candle.repel"), true);
            } else {
                level.playSound(null, player.blockPosition(), SoundEvents.BLOCK_BELL_USE, SoundSource.PLAYERS, 0.5F, 1.2F);
            }
            player.getCooldowns().addCooldown(this, 100);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
