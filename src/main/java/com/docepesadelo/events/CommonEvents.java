package com.docepesadelo.events;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.entity.PesadeloEntity;
import com.docepesadelo.registry.ModEntities;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DocePesadelo.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonEvents {

    @SubscribeEvent
    public static void onEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.FOFINHO.get(), FofinhoEntity.createAttributes().build());
        event.put(ModEntities.PESADELO.get(), PesadeloEntity.createAttributes().build());
        event.put(ModEntities.MAE_PESADELO.get(), com.docepesadelo.entity.MaePesadeloEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(ModEntities.FOFINHO.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                FofinhoEntity::checkFofinhoSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.PESADELO.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PesadeloEntity::checkPesadeloSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.MAE_PESADELO.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.docepesadelo.entity.MaePesadeloEntity::checkMaeSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}
