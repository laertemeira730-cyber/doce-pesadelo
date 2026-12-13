package com.docepesadelo.story;

import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import javax.annotation.Nullable;

public class QuestManager {
    public static final String QUEST_STAGE = "docepesadelo:quest_stage";
    public static final String CANDY_COUNT = "docepesadelo:candy_count";
    public static final String NIGHT_FLAG = "docepesadelo:night_flag";
    public static final String INTRO_DONE = "docepesadelo:intro_done";
    public static final String STORY_DONE = "docepesadelo:story_done";

    public static final int STAGE_NOT_STARTED = 0;
    public static final int STAGE_FEED_CANDY = 1;
    public static final int STAGE_COLLECT_CANDIES = 2;
    public static final int STAGE_SURVIVE_NIGHT = 3;
    public static final int STAGE_WITNESS_TRANSFORM = 4;
    public static final int STAGE_KILL_PESADELO = 5;
    public static final int STAGE_FINALE = 6;

    public static final int CANDIES_NEEDED = 5;

    public static int getStage(Player player) {
        return player.getPersistentData().getInt(QUEST_STAGE);
    }

    public static void setStage(Player player, int stage) {
        player.getPersistentData().putInt(QUEST_STAGE, stage);
    }

    public static boolean isStoryDone(Player player) {
        return player.getPersistentData().getInt(STORY_DONE) == 1;
    }

    public static void completeQuest(ServerPlayer player, @Nullable FofinhoEntity speaker) {
        int stage = getStage(player);
        if (stage < STAGE_FEED_CANDY || stage >= STAGE_FINALE) {
            return;
        }
        int next = stage + 1;
        setStage(player, next);

        if (speaker != null) {
            FofinhoDialogue.send(player, speaker, "dialogue.docepesadelo.fofinho.quest" + stage + "_done");
        } else {
            FofinhoDialogue.send(player, player, "dialogue.docepesadelo.fofinho.quest" + stage + "_done");
        }

        if (next == STAGE_FINALE) {
            finishStory(player);
        } else {
            FofinhoDialogue.send(player, speaker != null ? speaker : player,
                    "dialogue.docepesadelo.fofinho.quest" + next + "_start");
        }
    }

    private static void finishStory(ServerPlayer player) {
        player.getPersistentData().putInt(STORY_DONE, 1);
        FofinhoDialogue.giveReward(player, new ItemStack(ModItems.PELUCIA_FOFINHO.get()));
        FofinhoDialogue.giveReward(player, new ItemStack(ModItems.DOCE.get(), 8));
        player.sendSystemMessage(Component.translatable("message.docepesadelo.story_complete")
                .withStyle(net.minecraft.ChatFormatting.GOLD));
    }
}
