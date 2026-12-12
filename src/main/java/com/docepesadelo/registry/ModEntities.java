package com.docepesadelo.registry;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.entity.FofinhoEntity;
import com.docepesadelo.entity.PesadeloEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DocePesadelo.MOD_ID);

    public static final RegistryObject<EntityType<FofinhoEntity>> FOFINHO = ENTITIES.register("fofinho",
            () -> EntityType.Builder.of(FofinhoEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 1.0F)
                    .clientTrackingRange(10)
                    .build("fofinho"));

    public static final RegistryObject<EntityType<PesadeloEntity>> PESADELO = ENTITIES.register("pesadelo",
            () -> EntityType.Builder.of(PesadeloEntity::new, MobCategory.MONSTER)
                    .sized(0.8F, 2.4F)
                    .clientTrackingRange(10)
                    .build("pesadelo"));
}
