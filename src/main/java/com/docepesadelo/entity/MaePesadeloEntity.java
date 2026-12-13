package com.docepesadelo.entity;

import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class MaePesadeloEntity extends Monster {
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            this.getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);
    private int summonDelay = 200;
    private int teleportDelay = 160;

    public MaePesadeloEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 150;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 160.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.26D)
                .add(Attributes.ATTACK_DAMAGE, 10.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9D)
                .add(Attributes.ARMOR, 4.0D);
    }

    public static boolean checkMaeSpawnRules(EntityType<? extends Monster> type, LevelAccessor level,
                                             MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return level.getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide) {
            return;
        }
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
        if (--this.teleportDelay <= 0) {
            this.teleportDelay = 160 + this.random.nextInt(160);
            this.teleportBehindTarget();
        }
        if (--this.summonDelay <= 0) {
            this.summonDelay = 300 + this.random.nextInt(300);
            this.summonMinion();
        }
    }

    private void teleportBehindTarget() {
        LivingEntity target = this.getTarget();
        if (target == null) {
            return;
        }
        Vec3 behind = target.position().subtract(target.getLookAngle().normalize().scale(3.0D));
        if (this.randomTeleport(behind.x, target.getY(), behind.z, true)) {
            this.level().playSound(null, this.blockPosition(), ModSounds.PESADELO_AMBIENT.get(),
                    SoundSource.HOSTILE, 1.5F, 0.5F);
            if (target instanceof ServerPlayer player) {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0), this);
            }
        }
    }

    private void summonMinion() {
        if (!(this.level() instanceof ServerLevel server)) {
            return;
        }
        int nearby = server.getEntitiesOfClass(PesadeloEntity.class, this.getBoundingBox().inflate(24.0D)).size();
        if (nearby >= 3) {
            return;
        }
        PesadeloEntity minion = ModEntities.PESADELO.get().create(server);
        if (minion == null) {
            return;
        }
        double angle = this.random.nextDouble() * Math.PI * 2.0D;
        minion.moveTo(this.getX() + Math.cos(angle) * 4.0D, this.getY(), this.getZ() + Math.sin(angle) * 4.0D,
                0.0F, 0.0F);
        server.addFreshEntity(minion);
        server.sendParticles(ParticleTypes.LARGE_SMOKE, minion.getX(), minion.getY() + 1.0D, minion.getZ(),
                15, 0.4D, 0.6D, 0.4D, 0.03D);
        server.playSound(null, this.blockPosition(), ModSounds.TRANSFORM_HORROR.get(),
                SoundSource.HOSTILE, 1.0F, 0.7F);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 260, 0), this);
            living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 1), this);
        }
        return hit;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void checkDespawn() {
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.MAE_ROAR.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.PESADELO_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.MAE_ROAR.get();
    }

    @Override
    public float getVoicePitch() {
        return 0.6F;
    }

    @Override
    protected float getSoundVolume() {
        return 2.0F;
    }
}
