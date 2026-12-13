package com.docepesadelo.entity;

import com.docepesadelo.Config;
import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModItems;
import com.docepesadelo.registry.ModSounds;
import com.docepesadelo.story.FofinhoDialogue;
import com.docepesadelo.story.QuestManager;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import javax.annotation.Nullable;

public class FofinhoEntity extends TamableAnimal {
    private static final Ingredient CANDY = Ingredient.of(ModItems.DOCE.get());

    private boolean wasNight = false;
    private int dialogueDelay;
    private int candyScanDelay;

    public FofinhoEntity(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
        this.dialogueDelay = 4800 + this.random.nextInt(9600);
        this.candyScanDelay = 100;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.4D));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.1D, CANDY, false));
        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1.0D, 6.0F, 2.0F, true));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    public static boolean checkFofinhoSpawnRules(EntityType<FofinhoEntity> type, LevelAccessor level,
                                                 MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return level.getDifficulty() != Difficulty.PEACEFUL && level.canSeeSky(pos.above());
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide) {
            return;
        }
        boolean night = this.level().isNight();
        this.tickStory(night);
        if (night && !this.isProtectedFromTransformation()
                && this.random.nextInt(Config.transformChance()) == 0) {
            transformIntoPesadelo();
        }
    }

    private boolean isProtectedFromTransformation() {
        return this.isTame()
                && this.getOwner() instanceof ServerPlayer owner
                && QuestManager.isStoryDone(owner);
    }

    private void tickStory(boolean night) {
        if (!this.isTame() || !(this.getOwner() instanceof ServerPlayer owner)) {
            this.wasNight = night;
            return;
        }

        if (night && !this.wasNight) {
            FofinhoDialogue.send(owner, this,
                    FofinhoDialogue.AMBIENT_NIGHT[this.random.nextInt(FofinhoDialogue.AMBIENT_NIGHT.length)]);
            if (QuestManager.getStage(owner) == QuestManager.STAGE_SURVIVE_NIGHT) {
                owner.getPersistentData().putInt(QuestManager.NIGHT_FLAG, 1);
            }
        } else if (!night && this.wasNight
                && QuestManager.getStage(owner) == QuestManager.STAGE_SURVIVE_NIGHT
                && owner.getPersistentData().getInt(QuestManager.NIGHT_FLAG) == 1) {
            owner.getPersistentData().putInt(QuestManager.NIGHT_FLAG, 0);
            QuestManager.completeQuest(owner, this);
        }
        this.wasNight = night;

        if (QuestManager.getStage(owner) == QuestManager.STAGE_COLLECT_CANDIES
                && --this.candyScanDelay <= 0) {
            this.candyScanDelay = 100;
            int candies = 0;
            for (ItemStack stack : owner.getInventory().items) {
                if (stack.is(ModItems.DOCE.get())) {
                    candies += stack.getCount();
                }
            }
            if (candies >= QuestManager.CANDIES_NEEDED) {
                QuestManager.completeQuest(owner, this);
            }
        }

        if (--this.dialogueDelay <= 0) {
            FofinhoDialogue.sendRandom(owner, this,
                    night ? FofinhoDialogue.AMBIENT_NIGHT : FofinhoDialogue.AMBIENT_DAY);
            this.dialogueDelay = night
                    ? 2400 + this.random.nextInt(4800)
                    : 4800 + this.random.nextInt(9600);
        }
    }

    private void transformIntoPesadelo() {
        if (!(this.level() instanceof ServerLevel server)) {
            return;
        }
        PesadeloEntity pesadelo = ModEntities.PESADELO.get().create(server);
        if (pesadelo != null) {
            pesadelo.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
            pesadelo.setPersistenceRequired();
            if (this.hasCustomName()) {
                pesadelo.setCustomName(this.getCustomName());
            }
            server.addFreshEntity(pesadelo);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getEyeY(), this.getZ(),
                    20, 0.3D, 0.4D, 0.3D, 0.02D);
            server.playSound(null, this.blockPosition(), ModSounds.TRANSFORM_HORROR.get(),
                    SoundSource.HOSTILE, 1.0F, 1.0F);
            FofinhoDialogue.sendToNearby(server, this, 24.0D,
                    "dialogue.docepesadelo.fofinho.transform_scream");
            for (ServerPlayer player : server.players()) {
                if (player.distanceToSqr(this) <= 24.0D * 24.0D
                        && QuestManager.getStage(player) == QuestManager.STAGE_WITNESS_TRANSFORM) {
                    QuestManager.completeQuest(player, null);
                }
            }
        }
        this.discard();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(ModItems.DOCE.get()) && !this.isTame()) {
            if (!this.level().isClientSide) {
                this.tame(player);
                this.setOrderedToSit(false);
                this.level().broadcastEntityEvent(this, (byte) 7);
                if (this.level() instanceof ServerLevel server) {
                    server.playSound(null, this.blockPosition(), ModSounds.FOFINHO_TAME.get(),
                            SoundSource.NEUTRAL, 0.8F, 1.4F);
                }
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (stack.is(ModItems.DOCE.get()) && this.isTame() && this.isOwnedBy(player)) {
            if (!this.level().isClientSide) {
                this.heal(4.0F);
                this.level().broadcastEntityEvent(this, (byte) 7);
                if (player instanceof ServerPlayer serverPlayer
                        && QuestManager.getStage(serverPlayer) == QuestManager.STAGE_FEED_CANDY) {
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                    QuestManager.completeQuest(serverPlayer, this);
                } else if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.FOFINHO_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.FOFINHO_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.FOFINHO_DEATH.get();
    }

    @Override
    public float getVoicePitch() {
        return 1.3F;
    }
}
