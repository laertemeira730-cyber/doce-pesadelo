package com.docepesadelo.story;

import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.registry.ModItems;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import javax.annotation.Nullable;

public class FofinhoDialogue {
    public static final String[] AMBIENT_DAY = {
            "dialogue.docepesadelo.fofinho.day.0",
            "dialogue.docepesadelo.fofinho.day.1",
            "dialogue.docepesadelo.fofinho.day.2",
            "dialogue.docepesadelo.fofinho.day.3"
    };

    public static final String[] AMBIENT_NIGHT = {
            "dialogue.docepesadelo.fofinho.night.0",
            "dialogue.docepesadelo.fofinho.night.1",
            "dialogue.docepesadelo.fofinho.night.2",
            "dialogue.docepesadelo.fofinho.night.3"
    };

    public static void send(ServerPlayer player, LivingEntity speaker, String key) {
        MutableComponent message = Component.literal("<Fofinho> ")
                .withStyle(ChatFormatting.LIGHT_PURPLE);
        message.append(Component.translatable(key).withStyle(ChatFormatting.WHITE));
        player.sendSystemMessage(message);
        speaker.level().playSound(null, speaker.blockPosition(), ModSounds.FOFINHO_AMBIENT.get(),
                SoundSource.NEUTRAL, 0.6F, 1.5F);
    }

    public static void sendRandom(ServerPlayer player, LivingEntity speaker, String[] keys) {
        send(player, speaker, keys[speaker.getRandom().nextInt(keys.length)]);
    }

    public static void sendToNearby(net.minecraft.server.level.ServerLevel level, LivingEntity speaker,
                                    double radius, String key) {
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(speaker) <= radius * radius) {
                send(player, speaker, key);
            }
        }
    }

    public static void giveReward(ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }

    @Nullable
    public static FofinhoEntity spawnRebornFofinho(net.minecraft.server.level.ServerLevel level,
                                                   ServerPlayer owner, double x, double y, double z) {
        FofinhoEntity fofinho = com.docepesadelo.registry.ModEntities.FOFINHO.get().create(level);
        if (fofinho == null) {
            return null;
        }
        fofinho.moveTo(x, y, z, owner.getYRot(), 0.0F);
        fofinho.tame(owner);
        fofinho.setPersistenceRequired();
        fofinho.setCustomName(Component.translatable("entity.docepesadelo.fofinho.reborn"));
        level.addFreshEntity(fofinho);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.HEART,
                x, y + 1.0D, z, 12, 0.3D, 0.5D, 0.3D, 0.01D);
        return fofinho;
    }
}
