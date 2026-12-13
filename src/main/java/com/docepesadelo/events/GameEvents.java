package com.docepesadelo.events;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.entity.PesadeloEntity;
import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModItems;
import com.docepesadelo.story.FofinhoDialogue;
import com.docepesadelo.story.QuestManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.item.EntityItemPickupEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DocePesadelo.MOD_ID)
public class GameEvents {

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        if (player.getPersistentData().getInt(QuestManager.INTRO_DONE) == 1) {
            return;
        }
        player.getPersistentData().putInt(QuestManager.INTRO_DONE, 1);

        FofinhoEntity fofinho = ModEntities.FOFINHO.get().create(level);
        if (fofinho == null) {
            return;
        }
        fofinho.moveTo(player.getX() + 1.5D, player.getY(), player.getZ(), player.getYRot(), 0.0F);
        fofinho.tame(player);
        fofinho.setPersistenceRequired();
        level.addFreshEntity(fofinho);

        FofinhoDialogue.send(player, fofinho, "dialogue.docepesadelo.fofinho.intro.1");
        FofinhoDialogue.send(player, fofinho, "dialogue.docepesadelo.fofinho.intro.2");
        FofinhoDialogue.send(player, fofinho, "dialogue.docepesadelo.fofinho.intro.3");
    }

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItem().getItem();
        if (player.level().isClientSide
                || QuestManager.getStage(player) != QuestManager.STAGE_COLLECT_CANDIES
                || !stack.is(ModItems.DOCE.get())) {
            return;
        }
        int count = player.getPersistentData().getInt(QuestManager.CANDY_COUNT) + stack.getCount();
        player.getPersistentData().putInt(QuestManager.CANDY_COUNT, count);
        if (count >= QuestManager.CANDIES_NEEDED && player instanceof ServerPlayer serverPlayer) {
            player.getPersistentData().putInt(QuestManager.CANDY_COUNT, 0);
            QuestManager.completeQuest(serverPlayer, null);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        if (event.getEntity() instanceof FofinhoEntity fofinho
                && fofinho.isTame()
                && fofinho.getOwner() instanceof ServerPlayer owner) {
            FofinhoDialogue.send(owner, fofinho, "dialogue.docepesadelo.fofinho.owner_death");
            return;
        }
        if (event.getEntity() instanceof PesadeloEntity
                && event.getSource().getEntity() instanceof ServerPlayer killer
                && QuestManager.getStage(killer) == QuestManager.STAGE_KILL_PESADELO) {
            QuestManager.completeQuest(killer, null);
            FofinhoDialogue.spawnRebornFofinho(killer.serverLevel(), killer,
                    event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
            FofinhoDialogue.send(killer, killer, "dialogue.docepesadelo.fofinho.reborn");
        }
    }
}
