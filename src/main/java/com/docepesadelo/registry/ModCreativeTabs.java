package com.docepesadelo.registry;

import com.docepesadelo.DocePesadelo;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DocePesadelo.MOD_ID);

    public static final RegistryObject<CreativeModeTab> DOCE_PESADELO_TAB = TABS.register("doce_pesadelo",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.docepesadelo.doce_pesadelo"))
                    .icon(() -> new ItemStack(ModItems.PELUCIA_FOFINHO.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.DOCE.get());
                        output.accept(ModItems.DOCE_MALDITO.get());
                        output.accept(ModItems.PELUCIA_FOFINHO.get());
                        output.accept(ModItems.CHAVE_PESADELO.get());
                        output.accept(ModItems.BLOCO_DOCE_MOFADO.get());
                        output.accept(ModItems.FOFINHO_SPAWN_EGG.get());
                        output.accept(ModItems.PESADELO_SPAWN_EGG.get());
                        output.accept(ModItems.MAE_PESADELO_SPAWN_EGG.get());
                    })
                    .build());
}
