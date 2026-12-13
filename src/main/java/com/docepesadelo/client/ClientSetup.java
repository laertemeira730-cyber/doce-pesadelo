package com.docepesadelo.client;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.client.model.FofinhoModel;
import com.docepesadelo.client.renderer.FofinhoRenderer;
import com.docepesadelo.client.renderer.PesadeloRenderer;
import com.docepesadelo.registry.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DocePesadelo.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    public static final ModelLayerLocation FOFINHO_LAYER =
            new ModelLayerLocation(new ResourceLocation(DocePesadelo.MOD_ID, "fofinho"), "main");

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FOFINHO_LAYER, FofinhoModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FOFINHO.get(), FofinhoRenderer::new);
        event.registerEntityRenderer(ModEntities.PESADELO.get(), PesadeloRenderer::new);
        event.registerEntityRenderer(ModEntities.MAE_PESADELO.get(), com.docepesadelo.client.renderer.MaePesadeloRenderer::new);
    }
}
