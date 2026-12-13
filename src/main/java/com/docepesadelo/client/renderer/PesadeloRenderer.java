package com.docepesadelo.client.renderer;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.client.model.PesadeloModel;
import com.docepesadelo.entity.PesadeloEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PesadeloRenderer extends MobRenderer<PesadeloEntity, PesadeloModel<PesadeloEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(DocePesadelo.MOD_ID, "textures/entity/pesadelo.png");

    public PesadeloRenderer(EntityRendererProvider.Context context) {
        super(context, new PesadeloModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(PesadeloEntity entity) {
        return TEXTURE;
    }
}
