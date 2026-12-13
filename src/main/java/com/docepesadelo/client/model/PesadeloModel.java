package com.docepesadelo.client.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class PesadeloModel<T extends LivingEntity> extends HumanoidModel<T> {
    public PesadeloModel(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float twitch = Mth.cos(ageInTicks * 0.35F) * 0.12F;
        this.rightArm.xRot = -1.35F + twitch;
        this.leftArm.xRot = -1.35F - twitch;
        this.rightArm.yRot = -0.15F;
        this.leftArm.yRot = 0.15F;
    }
}
