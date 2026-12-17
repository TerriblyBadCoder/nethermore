
package net.atired.nethermore.client.renderers.models;

import net.atired.nethermore.Nethermore;
import net.atired.nethermore.entity.SteamedEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SteamedEntityModel<T extends SteamedEntity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Nethermore.getId("steamedentitymodel"), "main");

	private final ModelPart root;
	@Override
	public ModelPart root() {
		return root;
	}
	private final ModelPart truebody;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart whiskers;
	private final ModelPart pincer;
	private final ModelPart pincer_up;
	private final ModelPart pincer2;
	private final ModelPart tail;
	private final ModelPart l_fr_leg;
	private final ModelPart r_back_leg;
	private final ModelPart l_back_leg;
	private final ModelPart r_front_leg;

	public SteamedEntityModel(ModelPart root) {
		this.root=root;
		this.truebody = root.getChild("truebody");
		this.body = this.truebody.getChild("body");
		this.head = this.body.getChild("head");
		this.whiskers = this.head.getChild("whiskers");
		this.pincer = this.body.getChild("pincer");
		this.pincer_up = this.pincer.getChild("pincer_up");
		this.pincer2 = this.body.getChild("pincer2");
		this.tail = this.truebody.getChild("tail");
		this.l_fr_leg = root.getChild("l_fr_leg");
		this.r_back_leg = root.getChild("r_back_leg");
		this.l_back_leg = root.getChild("l_back_leg");
		this.r_front_leg = root.getChild("r_front_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition truebody = partdefinition.addOrReplaceChild("truebody", CubeListBuilder.create().texOffs(52, 13).addBox(-4.0F, -5.0F, -4.0F, 8.0F, 7.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 7.0F));
		PartDefinition body = truebody.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0, 0.0F, 0.0F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(50, 39).addBox(-5.0F, -6.0F, -13.0F, 10.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, -3.4F, -10.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 63).addBox(-2.0F, -12.0F, -13.0F, 6.0F, 9.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition whiskers = head.addOrReplaceChild("whiskers", CubeListBuilder.create(), PartPose.offset(1.0F, 0.4F, -13.9F));

		PartDefinition cube_r3 = whiskers.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(38, 99).mirror().addBox(-6.2238F, -0.6536F, -3.2483F, 6.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 0.3F, 1.0F, 0.9722F, -1.1461F, -1.1146F));

		PartDefinition cube_r4 = whiskers.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(38, 99).addBox(0.2237F, -0.6536F, -3.2483F, 6.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.3F, 1.0F, 0.9722F, 1.1461F, 1.1146F));

		PartDefinition pincer = body.addOrReplaceChild("pincer", CubeListBuilder.create().texOffs(0, 39).addBox(-3.0F, 0.0F, -18.0F, 7.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -2.0F, -11.0F, 1.2217F, -0.0873F, 0.0F));

		PartDefinition pincer_up = pincer.addOrReplaceChild("pincer_up", CubeListBuilder.create().texOffs(0, 13).addBox(-3.0F, -7.0F, -19.0F, 7.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition pincer2 = body.addOrReplaceChild("pincer2", CubeListBuilder.create().texOffs(0, 39).mirror().addBox(-4.0F, 0.0F, -18.0F, 7.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0F, -2.0F, -11.0F, 0.0F, 0.8727F, 0.0F));

		PartDefinition cube_r6 = pincer2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 13).mirror().addBox(-4.0F, -7.0F, -19.0F, 7.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition tail = truebody.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -1.5F, 6.5F));

		PartDefinition cube_r7 = tail.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 0.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition l_fr_leg = partdefinition.addOrReplaceChild("l_fr_leg", CubeListBuilder.create(), PartPose.offset(3.9F, 19.9F, 4.0F));

		PartDefinition cube_r8 = l_fr_leg.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, -1.0036F));

		PartDefinition r_back_leg = partdefinition.addOrReplaceChild("r_back_leg", CubeListBuilder.create(), PartPose.offset(-3.9F, 19.9F, 10.0F));

		PartDefinition cube_r9 = r_back_leg.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 1.0036F));

		PartDefinition l_back_leg = partdefinition.addOrReplaceChild("l_back_leg", CubeListBuilder.create(), PartPose.offset(3.9F, 19.9F, 10.0F));

		PartDefinition cube_r10 = l_back_leg.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, -1.0036F));

		PartDefinition r_front_leg = partdefinition.addOrReplaceChild("r_front_leg", CubeListBuilder.create(), PartPose.offset(-3.9F, 19.9F, 4.0F));

		PartDefinition cube_r11 = r_front_leg.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, 1.0036F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(SteamedEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.pincer2.yScale=0;
		this.pincer2.xScale=0;
		this.pincer2.zScale=0;
		this.root.z=-5.0f;
		limbSwingAmount=Math.max(limbSwingAmount-0.2f,0.0f)/0.8f;
		limbSwingAmount=(float)Math.pow(limbSwingAmount,0.5);
		this.truebody.yRot=Mth.sin(ageInTicks/12.0f)/20.0f;
		this.truebody.zRot=Mth.cos(ageInTicks/12.0f)/30.0f+Mth.sin(limbSwing)*limbSwingAmount*0.2f;
		this.truebody.xRot=-Mth.cos(ageInTicks/16.0f)/30.0f;
		this.body.yRot=Mth.sin(ageInTicks/12.0f)/15.0f;
		this.pincer.xRot=entity.getRelease()*1.5f;
		this.pincer_up.xRot=-entity.getRelease()*1.5f*2.0f;
		this.body.xRot=headPitch/180.0f*3.14f/20.0f-3.14f/4.0f*(1.0f-limbSwingAmount*1.4f)+Mth.cos(ageInTicks/12.0f)/15.0f;
		this.head.xRot=headPitch/180.0f*3.14f/20.0f+3.14f/4.0f*(1.0f-limbSwingAmount);
		this.head.yRot=netHeadYaw/180.0f*3.14f/7.0f+Mth.sin(ageInTicks/12.0f)/5.0f;
		this.l_back_leg.zRot= Mth.sin(limbSwing*2.0f)*limbSwingAmount*0.3f;
		this.r_back_leg.zRot=-Mth.sin(limbSwing*2.0f)*limbSwingAmount*0.3f;
		this.l_fr_leg.zRot= Mth.cos(limbSwing*2.0f)*limbSwingAmount*0.3f;
		this.r_front_leg.zRot=-Mth.cos(limbSwing*2.0f)*limbSwingAmount*0.3f;
		this.tail.xRot=-Mth.cos(limbSwing*1.0f)*limbSwingAmount*0.2f+Mth.sin(ageInTicks/6.0f)/7.0f;
		this.tail.zRot=Mth.sin(limbSwing*1.0f)*limbSwingAmount*0.2f;
		this.pincer.xRot=-Mth.cos(limbSwing)*limbSwingAmount*0.1f+3.14f/2.3f*(1.0f-limbSwingAmount);
		this.pincer.xRot-=entity.getRelease()*0.3f;
		this.pincer_up.xRot=-entity.getRelease()*0.6f*1.4f;
		this.pincer.z=-11.0f+14.0f*limbSwingAmount;
	}

}