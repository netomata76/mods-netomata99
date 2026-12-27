package com.neto.pesadilla;

import com.neto.pesadilla.entity.GhostEntity;
import com.neto.pesadilla.entity.ShadeEntity;
import com.neto.pesadilla.entity.StalkerEntity;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Director de terror: cada 10 segundos, de noche, si un jugador esta a oscuras
 * en el Overworld, hay susurros y una probabilidad de que aparezca una criatura
 * de la pesadilla cerca de el. Tambien aparece de vez en cuando sin mas aviso.
 */
public class HorrorDirector {
    private static final SoundEvent[] WHISPERS = new SoundEvent[] {
            SoundEvents.AMBIENT_CAVE,
            SoundEvents.ENTITY_ENDERMAN_STARE,
            SoundEvents.ENTITY_WARDEN_HEARTBEAT,
            SoundEvents.ENTITY_PHANTOM_AMBIENT
    };

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        MinecraftServer server = event.getServer();
        if (server.getTickCount() % 200 != 0) {
            return;
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            ServerLevel level = player.serverLevel();
            if (level.dimension() != Level.OVERWORLD) {
                continue;
            }
            if (level.getDifficulty() == Difficulty.PEACEFUL) {
                continue;
            }
            if (!level.isNight()) {
                continue;
            }
            RandomSource random = level.getRandom();
            BlockPos pos = player.blockPosition();
            // Susurros en la oscuridad, aunque no aparezca nada
            if (random.nextFloat() < 0.4F) {
                SoundEvent whisper = WHISPERS[random.nextInt(WHISPERS.length)];
                level.playSound(null, pos, whisper, SoundSource.AMBIENT, 0.7F, 0.8F + random.nextFloat() * 0.4F);
            }
            // Las criaturas solo aparecen si el jugador esta a oscuras
            if (level.getMaxLocalRawBrightness(pos) > 4) {
                continue;
            }
            List<Mob> nearby = level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(32.0D),
                    e -> e instanceof StalkerEntity || e instanceof GhostEntity || e instanceof ShadeEntity);
            if (nearby.size() >= 2) {
                continue;
            }
            if (random.nextFloat() >= 0.5F) {
                continue;
            }
            // Que aparece: sombra 50%, alma 30%, acechador 20%
            EntityType<?> type;
            float roll = random.nextFloat();
            if (roll < 0.5F) {
                type = ModEntities.SHADE.get();
            } else if (roll < 0.8F) {
                type = ModEntities.WAILING_SPIRIT.get();
            } else {
                type = ModEntities.STALKER.get();
            }
            double angle = random.nextDouble() * Math.PI * 2.0D;
            double dist = 12.0D + random.nextDouble() * 8.0D;
            int x = pos.getX() + (int) Math.round(Math.cos(angle) * dist);
            int z = pos.getZ() + (int) Math.round(Math.sin(angle) * dist);
            BlockPos ground = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, new BlockPos(x, pos.getY(), z));
            Mob entity = (Mob) type.spawn(level, ground.above(), MobSpawnType.EVENT);
            if (entity != null) {
                level.playSound(null, ground, SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundSource.HOSTILE, 0.8F, 0.5F);
                if (random.nextFloat() < 0.5F) {
                    player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
                }
            }
        }
    }
}
