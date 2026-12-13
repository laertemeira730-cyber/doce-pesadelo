package com.docepesadelo.block;

import com.docepesadelo.entity.MaePesadeloEntity;
import com.docepesadelo.entity.PesadeloEntity;
import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModItems;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import javax.annotation.Nullable;

public class MoldyCandyBlock extends Block {
    public MoldyCandyBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state,
                              @Nullable BlockEntity blockEntity, ItemStack tool) {
        super.playerDestroy(level, player, pos, state, blockEntity, tool);
        if (!level.isClientSide && level.isNight() && level instanceof net.minecraft.server.level.ServerLevel server) {
            PesadeloEntity pesadelo = ModEntities.PESADELO.get().create(server);
            if (pesadelo != null) {
                pesadelo.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, 0.0F, 0.0F);
                server.addFreshEntity(pesadelo);
                server.playSound(null, pos, ModSounds.TRANSFORM_HORROR.get(), SoundSource.HOSTILE, 1.0F, 1.0F);
                player.displayClientMessage(Component.translatable("message.docepesadelo.moldy_block"), true);
            }
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(ModItems.DOCE_MALDITO.get()) && level.isNight() && !level.isClientSide
                && level instanceof net.minecraft.server.level.ServerLevel server) {
            MaePesadeloEntity boss = ModEntities.MAE_PESADELO.get().create(server);
            if (boss != null) {
                boss.moveTo(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, 0.0F, 0.0F);
                server.addFreshEntity(boss);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                server.playSound(null, pos, ModSounds.MAE_ROAR.get(), SoundSource.HOSTILE, 2.0F, 1.0F);
                player.displayClientMessage(Component.translatable("message.docepesadelo.boss_summon"), true);
                return InteractionResult.CONSUME;
            }
        }
        return super.use(state, level, pos, player, hand, hit);
    }
}
