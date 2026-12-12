package com.docepesadelo;

import com.docepesadelo.registry.ModBlocks;
import com.docepesadelo.registry.ModCreativeTabs;
import com.docepesadelo.registry.ModEntities;
import com.docepesadelo.registry.ModItems;
import com.docepesadelo.registry.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DocePesadelo.MOD_ID)
public class DocePesadelo {
    public static final String MOD_ID = "docepesadelo";

    public DocePesadelo() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
