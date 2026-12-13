package com.docepesadelo.events;

import com.docepesadelo.Config;
import com.docepesadelo.DocePesadelo;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.joml.Vector3f;

@Mod.EventBusSubscriber(modid = DocePesadelo.MOD_ID)
public class HorrorEventsHandler {
    private static int tickCounter = 600;
    private static final DustParticleOptions EYE_DUST =
            new DustParticleOptions(new Vector3f(0.55F, 0.0F, 0.05F), 1.2F);

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !Config.horrorEventsEnabled()) {
            return;
        }
        tickCounter++;
        if (tickCounter < Config.horrorIntervalTicks()) {
            return;
        }
        tickCounter = 0;
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return;
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.level().isNight() && player.getRandom().nextFloat() < 0.5F) {
                trigger(player);
            }
        }
    }

    private static void trigger(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        RandomSource random = player.getRandom();
        Vec3 look = player.getLookAngle();
        Vec3 behind = player.position().subtract(look.x * 2.5D, 0.0D, look.z * 2.5D);

        switch (random.nextInt(4)) {
            case 0 -> whisperBehind(level, player, behind);
            case 1 -> eyesInTheDark(level, player, look);
            case 2 -> footstepsBehind(level, player, behind);
            default -> {
                level.playSound(null, behind.x, player.getY(), behind.z, ModSounds.WHISPER.get(),
                        SoundSource.AMBIENT, 1.2F, 0.8F);
                sendCreepyMessage(player);
            }
        }
    }

    private static void whisperBehind(ServerLevel level, ServerPlayer player, Vec3 behind) {
        level.playSound(null, behind.x, player.getY(), behind.z, ModSounds.WHISPER.get(),
                SoundSource.AMBIENT, 0.9F, 1.1F);
        sendCreepyMessage(player);
    }

    private static void eyesInTheDark(ServerLevel level, ServerPlayer player, Vec3 look) {
        Vec3 right = new Vec3(-look.z, 0.0D, look.x).normalize();
        Vec3 front = player.position().add(look.x * 6.0D, 0.0D, look.z * 6.0D);
        double eyeY = player.getEyeY() + 0.2D;
        Vec3 eye1 = front.add(right.scale(0.3D));
        Vec3 eye2 = front.subtract(right.scale(0.3D));
        level.sendParticles(EYE_DUST, eye1.x, eyeY, eye1.z, 2, 0.08D, 0.15D, 0.08D, 0.0D);
        level.sendParticles(EYE_DUST, eye2.x, eyeY, eye2.z, 2, 0.08D, 0.15D, 0.08D, 0.0D);
        level.playSound(null, front.x, player.getY(), front.z, ModSounds.WHISPER.get(),
                SoundSource.AMBIENT, 0.5F, 0.6F);
    }

    private static void footstepsBehind(ServerLevel level, ServerPlayer player, Vec3 behind) {
        level.playSound(null, behind.x, player.getY(), behind.z, ModSounds.STEP_CREEP.get(),
                SoundSource.AMBIENT, 1.5F, 0.8F);
        sendCreepyMessage(player);
    }

    private static void sendCreepyMessage(ServerPlayer player) {
        RandomSource random = player.getRandom();
        String key = "message.docepesadelo.horror." + random.nextInt(6);
        player.sendSystemMessage(Component.translatable(key)
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
    }
}
