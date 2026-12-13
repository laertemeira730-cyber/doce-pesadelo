package com.docepesadelo.registry;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.block.MoldyCandyBlock;
import com.docepesadelo.item.DoceMalditoItem;
import com.docepesadelo.item.PeluciaItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DocePesadelo.MOD_ID);

    public static final RegistryObject<Item> DOCE = ITEMS.register("doce",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.1F)
                            .fast()
                            .build())));

    public static final RegistryObject<Item> DOCE_MALDITO = ITEMS.register("doce_maldito",
            () -> new DoceMalditoItem(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationMod(0.2F)
                            .alwaysEat()
                            .build())));

    public static final RegistryObject<Item> PELUCIA_FOFINHO = ITEMS.register("pelucia_fofinho",
            () -> new PeluciaItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> CHAVE_PESADELO = ITEMS.register("chave_pesadelo",
            () -> new com.docepesadelo.item.ChavePesadeloItem(
                    new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.EPIC)));

    public static final RegistryObject<Item> FOFINHO_SPAWN_EGG = ITEMS.register("fofinho_spawn_egg",
            () -> new ForgeSpawnEggItem(() -> ModEntities.FOFINHO.get(), 0xF2A7C3, 0xFFF0F5, new Item.Properties()));

    public static final RegistryObject<Item> PESADELO_SPAWN_EGG = ITEMS.register("pesadelo_spawn_egg",
            () -> new ForgeSpawnEggItem(() -> ModEntities.PESADELO.get(), 0x1C1024, 0xFF2A3C, new Item.Properties()));

    public static final RegistryObject<Item> MAE_PESADELO_SPAWN_EGG = ITEMS.register("mae_pesadelo_spawn_egg",
            () -> new ForgeSpawnEggItem(() -> ModEntities.MAE_PESADELO.get(), 0x2B0A33, 0xFF2A3C, new Item.Properties()));

    public static final RegistryObject<Item> BLOCO_DOCE_MOFADO = ITEMS.register("bloco_doce_mofado",
            () -> new BlockItem(ModBlocks.BLOCO_DOCE_MOFADO.get(), new Item.Properties()));
}
