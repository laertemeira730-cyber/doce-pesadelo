package com.docepesadelo.item;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

public class ChavePesadeloItem extends Item {
    private static final String RETURN_X = "docepesadelo:return_x";
    private static final String RETURN_Y = "docepesadelo:return_y";
    private static final String RETURN_Z = "docepesadelo:return_z";

    public ChavePesadeloItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer sp) {
            ServerLevel pesadelo = sp.server.getLevel(DocePesadelo.PESADELO_DIMENSION);
            if (pesadelo != null) {
                if (sp.level() == pesadelo) {
                    returnToOverworld(sp, sp.server);
                } else {
                    enterPesadelo(sp, pesadelo);
                }
                player.getCooldowns().addCooldown(this, 100);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private static void enterPesadelo(ServerPlayer player, ServerLevel pesadelo) {
        player.getPersistentData().putDouble(RETURN_X, player.getX());
        player.getPersistentData().putDouble(RETURN_Y, player.getY());
        player.getPersistentData().putDouble(RETURN_Z, player.getZ());
        BlockPos spawn = findGround(pesadelo, player.blockPosition());
        player.teleportTo(pesadelo, spawn.getX() + 0.5D, spawn.getY(), spawn.getZ() + 0.5D,
                player.getYRot(), 0.0F);
        player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
        pesadelo.playSound(null, spawn, ModSounds.TRANSFORM_HORROR.get(), SoundSource.AMBIENT, 1.0F, 0.6F);
        player.sendSystemMessage(Component.translatable("message.docepesadelo.dimension_enter"));
    }

    private static void returnToOverworld(ServerPlayer player, MinecraftServer server) {
        ServerLevel overworld = server.overworld();
        double x = player.getPersistentData().getDouble(RETURN_X);
        double y = player.getPersistentData().getDouble(RETURN_Y);
        double z = player.getPersistentData().getDouble(RETURN_Z);
        if (y == 0.0D) {
            BlockPos spawn = findGround(overworld, overworld.getSharedSpawnPos());
            x = spawn.getX() + 0.5D;
            y = spawn.getY();
            z = spawn.getZ() + 0.5D;
        }
        player.teleportTo(overworld, x, y, z, player.getYRot(), 0.0F);
        player.sendSystemMessage(Component.translatable("message.docepesadelo.dimension_exit"));
    }

    private static BlockPos findGround(ServerLevel level, BlockPos pos) {
        level.getChunk(pos.getX() >> 4, pos.getZ() >> 4);
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
        return new BlockPos(pos.getX(), Math.max(y, level.getMinBuildHeight() + 1), pos.getZ());
    }
}
