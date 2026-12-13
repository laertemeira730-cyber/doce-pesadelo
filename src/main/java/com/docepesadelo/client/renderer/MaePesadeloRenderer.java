package com.docepesadelo.client.renderer;

import com.docepesadelo.DocePesadelo;
import com.docepesadelo.client.model.PesadeloModel;
import com.docepesadelo.entity.MaePesadeloEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MaePesadeloRenderer extends MobRenderer<MaePesadeloEntity, PesadeloModel<MaePesadeloEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(DocePesadelo.MOD_ID, "textures/entity/mae_pesadelo.png");

    public MaePesadeloRenderer(EntityRendererProvider.Context context) {
        super(context, new PesadeloModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 1.3F);
    }

    @Override
    protected void scale(MaePesadeloEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(1.6F, 1.6F, 1.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(MaePesadeloEntity entity) {
        return TEXTURE;
    }
}
