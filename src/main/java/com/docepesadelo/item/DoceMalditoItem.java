package com.docepesadelo.item;

import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModSounds;
import com.docepesadelo.entity.PesadeloEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;

public class DoceMalditoItem extends Item {
    public DoceMalditoItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide && entity instanceof Player player && level.isNight()
                && level instanceof ServerLevel server) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 400, 0), entity);
            spawnPesadelo(server, player);
            server.playSound(null, player.blockPosition(), ModSounds.TRANSFORM_HORROR.get(),
                    SoundSource.PLAYERS, 1.0F, 0.7F);
            player.displayClientMessage(Component.translatable("message.docepesadelo.cursed_candy"), true);
        }
        return result;
    }

    private void spawnPesadelo(ServerLevel level, Player player) {
        RandomSource random = level.random;
        for (int attempt = 0; attempt < 8; attempt++) {
            int dx = random.nextInt(17) - 8;
            int dz = random.nextInt(17) - 8;
            net.minecraft.core.BlockPos pos = player.blockPosition().offset(dx, 0, dz);
            PesadeloEntity pesadelo = ModEntities.PESADELO.get().create(level);
            if (pesadelo == null) {
                return;
            }
            pesadelo.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, random.nextFloat() * 360.0F, 0.0F);
            level.addFreshEntity(pesadelo);
            return;
        }
    }
}
