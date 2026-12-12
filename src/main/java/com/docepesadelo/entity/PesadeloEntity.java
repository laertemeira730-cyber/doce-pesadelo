package com.docepesadelo.entity;

import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PesadeloEntity extends Monster {
    public PesadeloEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D);
    }

    public static boolean checkPesadeloSpawnRules(EntityType<? extends Monster> type, net.minecraft.server.level.ServerLevelAccessor level,
                                                  net.minecraft.world.entity.MobSpawnType spawnType,
                                                  net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
        return Monster.checkMonsterSpawnRules(type, level, spawnType, pos, random);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide && this.level().isDay() && this.random.nextInt(600) == 0) {
            revertToFofinho();
        }
    }

    private void revertToFofinho() {
        if (!(this.level() instanceof ServerLevel server)) {
            return;
        }
        FofinhoEntity fofinho = ModEntities.FOFINHO.get().create(server);
        if (fofinho != null) {
            fofinho.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
            if (this.hasCustomName()) {
                fofinho.setCustomName(this.getCustomName());
            }
            server.addFreshEntity(fofinho);
            server.sendParticles(ParticleTypes.POOF, this.getX(), this.getEyeY(), this.getZ(),
                    20, 0.3D, 0.4D, 0.3D, 0.02D);
            server.playSound(null, this.blockPosition(), ModSounds.FOFINHO_AMBIENT.get(),
                    SoundSource.NEUTRAL, 1.0F, 0.8F);
        }
        this.discard();
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 0), this);
        }
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.PESADELO_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.PESADELO_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.PESADELO_DEATH.get();
    }

    @Override
    public float getVoicePitch() {
        return 0.8F;
    }
}
