package com.docepesadelo.client.renderer;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.client.ClientSetup;
import com.docepesadelo.client.model.FofinhoModel;
import com.docepesadelo.entity.FofinhoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FofinhoRenderer extends MobRenderer<FofinhoEntity, FofinhoModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(DocePesadelo.MOD_ID, "textures/entity/fofinho.png");

    public FofinhoRenderer(EntityRendererProvider.Context context) {
        super(context, new FofinhoModel(context.bakeLayer(ClientSetup.FOFINHO_LAYER)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(FofinhoEntity entity) {
        return TEXTURE;
    }
}
