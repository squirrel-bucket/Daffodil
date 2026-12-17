package com.squirrelbucket.daffodil.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class NetherTropicalFish extends EntityModel<NetherTropicalFishRenderState> {

    private final ModelPart cinderfish_tail;
    private final ModelPart cinderfish_head_fin;
    private final ModelPart cinderfish;

    private final ModelPart flamefin;
    private final ModelPart flamefin_tail;

    public NetherTropicalFish(ModelPart root) {
        super(root);
        this.cinderfish = root.getChild("cinderfish");
        this.cinderfish_head_fin = this.cinderfish.getChild("cinderfish_head_fin");
        this.cinderfish_tail = this.cinderfish.getChild("cinderfish_tail");
        this.flamefin = root.getChild("flamefin");
        this.flamefin_tail = this.flamefin.getChild("flamefin_tail");
    }

    public static ModelLayerLocation layerLocation() {
        return new ModelLayerLocation(
                Identifier.fromNamespaceAndPath("daffodil", "nether_tropical_fish"), "main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition cinderfish = partdefinition.addOrReplaceChild("cinderfish", CubeListBuilder.create()
                            .texOffs(0, 0).addBox(-4.0F, -0.5F, 1.0F, 8.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                            .texOffs(0, 5).addBox(-4.0F, -0.5F, 0.0F, 8.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(-1.0F, 20.5F, 0.0F, 0.0F, 1.5708F, 0.0F));

        cinderfish.addOrReplaceChild("cinderfish_head_fin", CubeListBuilder.create()
                            .texOffs(0, 10).addBox(-3.0F, -1.5F, 1.0F, 6.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
                    PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_fin = cinderfish.addOrReplaceChild("cinderfish_left_fin", CubeListBuilder.create(), PartPose.offset(0.5F, 0.5F, 1.0F));

        left_fin.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                            .texOffs(12, 11).addBox(-1.0F, -2.0F, 3.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                            .texOffs(4, 11).addBox(0.0F, -2.0F, 3.1F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(-1.5F, 3.0F, -2.0F, 0.0436F, 0.0F, 0.0F));

        cinderfish.addOrReplaceChild("cinderfish_tail", CubeListBuilder.create()
                            .texOffs(8, 11).addBox(-2.5F, -1.0F, 1.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                            .texOffs(10, 11).addBox(-3.5F, -1.0F, 1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)),
                    PartPose.offset(-2.5F, 1.5F, 0.0F));

        PartDefinition right_fin = cinderfish.addOrReplaceChild("cinderfish_right_fin", CubeListBuilder.create(), PartPose.offset(1.5F, 0.5F, -1.0F));

        right_fin.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                            .texOffs(0, 11).addBox(0.0F, -2.0F, 0.9F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                            .texOffs(12, 10).addBox(-1.0F, -2.0F, 0.9F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(-2.5F, 3.0F, 0.0F, -0.0436F, 0.0F, 0.0F));


        PartDefinition flamefin = partdefinition.addOrReplaceChild(
                    "flamefin", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        flamefin.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                            .texOffs(0, 0).addBox(-1.0F, -10.0F, -4.0F, 2.0F, 7.0F, 9.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));

        flamefin.addOrReplaceChild("flamefin_right_fin", CubeListBuilder.create()
                            .texOffs(22, 0).addBox(-0.27F, -1.5F, -3.0F, 0.0F, 3.0F, 5.0F,
                                    new CubeDeformation(0.0F))
                            .texOffs(8, 24).addBox(-0.27F, -1.5F, 2.0F, 0.0F, 2.0F, 2.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(-1.0F, -5.5F, 1.0F, 0.0F, -0.0873F, 0.0F));

        flamefin.addOrReplaceChild("flamefin_left_fin", CubeListBuilder.create()
                            .texOffs(14, 16).addBox(0.27F, -1.5F, -3.0F, 0.0F, 3.0F, 5.0F,
                                    new CubeDeformation(0.0F))
                            .texOffs(4, 24).addBox(0.27F, -1.5F, 2.0F, 0.0F, 2.0F, 2.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offsetAndRotation(1.0F, -5.5F, 1.0F, 0.0F, 0.0873F, 0.0F));

        flamefin.addOrReplaceChild("flamefin_tail", CubeListBuilder.create()
                            .texOffs(0, 24).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 2.0F,
                                    new CubeDeformation(0.0F))
                            .texOffs(22, 13).addBox(0.0F, 1.5F, 0.0F, 0.0F, 1.0F, 1.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offset(0.0F, -7.5F, 5.0F));

        flamefin.addOrReplaceChild("flamefin_top_fin", CubeListBuilder.create()
                            .texOffs(0, 16).addBox(0.0F, -11.0F, -2.0F, 0.0F, 1.0F, 7.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offset(0.0F, 0.0F, 0.0F));

        flamefin.addOrReplaceChild("flamefin_bottom_fin", CubeListBuilder.create()
                            .texOffs(22, 8).addBox(0.0F, -3.0F, -2.0F, 0.0F, 1.0F, 4.0F,
                                    new CubeDeformation(0.0F)),
                    PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(NetherTropicalFishRenderState state) {
        super.setupAnim(state);

        boolean cinderfishVariant = state.variant.species() == NetherTropicalFishEntity.Species.CINDERFISH;
        this.cinderfish.visible = cinderfishVariant;
        this.flamefin.visible = !cinderfishVariant;

        if (cinderfishVariant) {
            float speed = 0.25F + (state.walkAnimationSpeed * 0.5F);
            float time = state.ageInTicks * speed;

            // Tail wag side-to-side (Y-axis)
            this.cinderfish_tail.yRot = Mth.sin(time) * 0.35F;

            // Subtle dorsal/head fin ripple (Z-axis or X-axis tilt)
            this.cinderfish_head_fin.xRot = Mth.sin(time * 0.8F) * 0.08F;
        } else {
            float speed = 0.25F + state.walkAnimationSpeed * 0.5F;
            float time = state.ageInTicks * speed;
            this.flamefin_tail.yRot = Mth.sin(time) * 0.35F;
        }

    }
}
