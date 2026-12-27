package com.neto.pesadilla.entity;

import com.neto.pesadilla.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * El Acechador: una figura alta y oscura que te observa desde la oscuridad.
 * Te caza siempre, y si lo miras fijamente se esfuma con un susurro y te deja a oscuras.
 * Vida 120, dano 9, barra de jefe.
 */
public class StalkerEntity extends EnderMan {
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.pesadilla.stalker"),
            ServerBossEvent.BossBarColor.RED,
            ServerBossEvent.BossBarOverlay.PROGRESS);

    public StalkerEntity(EntityType<? extends EnderMan> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return EnderMan.createAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.ARMOR, 2.0D);
    }

    @Override
    protected void registerGoals() {
        // No se llama a super: asi no toma ni pone bloques, solo te caza.
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(1.15F);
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
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            Player player = this.level().getNearestPlayer(this, 32.0D);
            if (player != null && this.isLookingAtMe(player)) {
                // Si lo miras fijamente, se esfuma con un susurro y te deja a oscuras
                if (this.random.nextFloat() < 0.03F) {
                    double x = this.getX() + (this.random.nextDouble() - 0.5D) * 32.0D;
                    double y = this.getY() + this.random.nextInt(8) - 4;
                    double z = this.getZ() + (this.random.nextDouble() - 0.5D) * 32.0D;
                    if (this.randomTeleport(x, y, z, true)) {
                        this.level().playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.HOSTILE, 0.8F, 0.6F);
                        player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0));
                    }
                }
            }
        }
    }

    private boolean isLookingAtMe(Player player) {
        net.minecraft.world.phys.Vec3 look = player.getViewVector(1.0F).normalize();
        net.minecraft.world.phys.Vec3 toMe = new net.minecraft.world.phys.Vec3(
                this.getX() - player.getX(),
                this.getEyeY() - player.getEyeY(),
                this.getZ() - player.getZ()).normalize();
        return look.dot(toMe) > 0.85D && player.hasLineOfSight(this);
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        this.spawnAtLocation(Items.ENDER_PEARL, 2 + this.random.nextInt(3));
        this.spawnAtLocation(ModItems.DARK_EYE.get(), 1 + this.random.nextInt(2));
    }
}
