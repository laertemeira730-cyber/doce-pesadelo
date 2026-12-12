package com.docepesadelo.item;

import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class PeluciaItem extends Item {
    public PeluciaItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if (!level.isClientSide && player != null && level instanceof ServerLevel server) {
            FofinhoEntity fofinho = ModEntities.FOFINHO.get().create(server);
            if (fofinho == null) {
                return InteractionResult.FAIL;
            }
            fofinho.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, player.getYRot(), 0.0F);
            fofinho.tame(player);
            if (stack.hasCustomHoverName()) {
                fofinho.setCustomName(stack.getHoverName());
            }
            server.addFreshEntity(fofinho);
            server.playSound(null, pos, ModSounds.FOFINHO_AMBIENT.get(), SoundSource.NEUTRAL, 0.8F, 1.2F);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            player.getCooldowns().addCooldown(this, 30);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
