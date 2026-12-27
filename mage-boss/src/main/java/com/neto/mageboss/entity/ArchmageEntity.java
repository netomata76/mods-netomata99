package com.neto.mageboss.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.projectile.DragonFireball;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * El Archimago Oscuro: un jefe mago que ataca solo con magia.
 * Es un evocador gigante: lanza colmillos magicos desde el suelo, invoca
 * vexes, y cada pocos segundos dispara un rayo magico de aliento de dragon.
 */
public class ArchmageEntity extends Evoker {
    private final ServerBossEvent bossEvent;

    public ArchmageEntity(EntityType<? extends ArchmageEntity> type, Level level) {
        super(type, level);
        this.bossEvent = new ServerBossEvent(
                Component.translatable("entity.mageboss.archmage"),
                ServerBossEvent.BossBarColor.PURPLE,
                ServerBossEvent.BossBarOverlay.PROGRESS);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 350.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .add(Attributes.ARMOR, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // Rayo magico de aliento de dragon cada 3 segundos (prioridad 1, como los hechizos).
        this.goalSelector.addGoal(1, new MagicBoltGoal(this));
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(1.5F);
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
    protected int getExperienceReward() {
        return 150;
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        // Loot magico del Archimago
        this.spawnAtLocation(Items.TOTEM_OF_UNDYING, 1);
        this.spawnAtLocation(Items.NETHERITE_INGOT, 1 + this.random.nextInt(2));
        this.spawnAtLocation(Items.BLAZE_ROD, 3 + this.random.nextInt(3));
        this.spawnAtLocation(Items.ENCHANTED_GOLDEN_APPLE, 1);
        this.spawnAtLocation(Items.EXPERIENCE_BOTTLE, 3 + this.random.nextInt(3));
    }

    /**
     * Objetivo de ataque magico a distancia: dispara una bola de aliento de
     * dragon (orbe magico morado) al objetivo cada 3 segundos, si esta a
     * menos de 32 bloques y a la vista.
     */
    private static class MagicBoltGoal extends Goal {
        private final ArchmageEntity mage;
        private int cooldown;

        MagicBoltGoal(ArchmageEntity mage) {
            this.mage = mage;
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mage.getTarget();
            return target != null && target.isAlive()
                    && mage.distanceTo(target) <= 32.0D
                    && mage.hasLineOfSight(target);
        }

        @Override
        public void tick() {
            LivingEntity target = mage.getTarget();
            if (target == null || !target.isAlive()) {
                return;
            }
            if (--cooldown > 0) {
                return;
            }
            cooldown = 60;
            if (mage.distanceTo(target) > 32.0D || !mage.hasLineOfSight(target)) {
                return;
            }
            double dx = target.getX() - mage.getX();
            double dy = target.getY(0.5D) - mage.getY(0.5D);
            double dz = target.getZ() - mage.getZ();
            DragonFireball bolt = new DragonFireball(mage.level(), mage, dx, dy, dz);
            bolt.setPos(mage.getX(), mage.getY() + mage.getEyeHeight(), mage.getZ());
            mage.level().addFreshEntity(bolt);
            mage.playSound(SoundEvents.EVOKER_CAST_SPELL, 1.0F, 1.0F);
        }
    }
}
