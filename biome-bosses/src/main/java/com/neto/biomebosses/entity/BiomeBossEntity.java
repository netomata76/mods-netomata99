package com.neto.biomebosses.entity;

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
