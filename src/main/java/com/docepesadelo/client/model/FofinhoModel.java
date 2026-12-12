package com.docepesadelo.client.model;

import com.docepesadelo.entity.FofinhoEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class FofinhoModel extends HierarchicalModel<FofinhoEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart earLeft;
    private final ModelPart earRight;
    private final ModelPart legFrontLeft;
    private final ModelPart legFrontRight;
    private final ModelPart legBackLeft;
    private final ModelPart legBackRight;

    public FofinhoModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.earLeft = this.head.getChild("ear_left");
        this.earRight = this.head.getChild("ear_right");
        this.legFrontLeft = root.getChild("leg_front_left");
        this.legFrontRight = root.getChild("leg_front_right");
        this.legBackLeft = root.getChild("leg_back_left");
        this.legBackRight = root.getChild("leg_back_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -9.0F, -5.0F, 10, 9, 10),
                PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8),
                PartPose.offset(0.0F, 16.0F, -3.0F));

        head.addOrReplaceChild("ear_left",
                CubeListBuilder.create().texOffs(40, 0).addBox(-1.0F, -2.0F, -1.0F, 2, 2, 1),
                PartPose.offset(-2.5F, -6.5F, 0.5F));

        head.addOrReplaceChild("ear_right",
                CubeListBuilder.create().texOffs(48, 0).addBox(-1.0F, -2.0F, -1.0F, 2, 2, 1),
                PartPose.offset(2.5F, -6.5F, 0.5F));

        root.addOrReplaceChild("leg_front_left",
                CubeListBuilder.create().texOffs(0, 36).addBox(-1.0F, 0.0F, -2.0F, 2, 3, 2),
                PartPose.offset(-3.0F, 21.0F, -3.0F));
        root.addOrReplaceChild("leg_front_right",
                CubeListBuilder.create().texOffs(8, 36).addBox(-1.0F, 0.0F, -2.0F, 2, 3, 2),
                PartPose.offset(3.0F, 21.0F, -3.0F));
        root.addOrReplaceChild("leg_back_left",
                CubeListBuilder.create().texOffs(16, 36).addBox(-1.0F, 0.0F, -2.0F, 2, 3, 2),
                PartPose.offset(-3.0F, 21.0F, 3.0F));
        root.addOrReplaceChild("leg_back_right",
                CubeListBuilder.create().texOffs(24, 36).addBox(-1.0F, 0.0F, -2.0F, 2, 3, 2),
                PartPose.offset(3.0F, 21.0F, 3.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(FofinhoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);

        float wiggle = Mth.cos(ageInTicks * 0.2F) * 0.15F;
        this.earLeft.zRot = -0.25F + wiggle;
        this.earRight.zRot = 0.25F - wiggle;

        float swing = Mth.cos(limbSwing * 0.6662F) * 1.2F * limbSwingAmount;
        this.legFrontLeft.xRot = swing;
        this.legBackRight.xRot = swing;
        this.legFrontRight.xRot = -swing;
        this.legBackLeft.xRot = -swing;
    }
}
