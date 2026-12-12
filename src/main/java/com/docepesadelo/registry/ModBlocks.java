package com.docepesadelo.registry;

import com.docepesadelo.DocePesadelo;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DocePesadelo.MOD_ID);

    public static final RegistryObject<Block> BLOCO_DOCE_MOFADO = BLOCKS.register("bloco_doce_mofado",
            () -> new com.docepesadelo.block.MoldyCandyBlock(
                    net.minecraft.world.level.block.state.BlockBehaviour.Properties.of()
                            .strength(0.8F)
                            .sound(net.minecraft.world.level.block.SoundType.WOOL)));
}
