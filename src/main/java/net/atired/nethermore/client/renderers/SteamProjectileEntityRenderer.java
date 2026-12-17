package net.atired.nethermore.client.renderers;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.atired.nethermore.Nethermore;
import net.atired.nethermore.client.NMRenderLayers;
import net.atired.nethermore.entity.SteamProjectileEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class SteamProjectileEntityRenderer extends EntityRenderer<SteamProjectileEntity> {
    private static final ResourceLocation STEAM_LOCATION = Nethermore.getId("textures/entity/steam.png");

    public SteamProjectileEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(SteamProjectileEntity p_entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(p_entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        if(p_entity.tickCount<4)return;
        float len = p_entity.length+1.4f;
        poseStack.pushPose();
        poseStack.translate(0,0.1,0);
        Vec3 dir = new Vec3(0,0,len).xRot(-p_entity.getXRot()/180f*3.14f).yRot(-entityYaw/180.f*3.14f);
        VertexConsumer consumer = bufferSource.getBuffer(NMRenderLayers.ENTITY_TRANSLUCENT.apply(STEAM_LOCATION));
        Vec3 scaleY=new Vec3(0,Math.clamp(Mth.sin((p_entity.tickCount-4+partialTick)/38.0f*3.14f)*4.0f,0f,1f),0).xRot(-p_entity.getXRot()/180f*3.14f).yRot(-entityYaw/180.f*3.14f);
        float aged = ((int)(p_entity.tickCount/4))*-0.2f;
        len/=2.0f;

        float alpha = Math.min(1f,(float)scaleY.y*4.0f);
        alpha*=(Math.clamp((40.0f-(p_entity.tickCount+partialTick))/6.0f,0.0f,1.0f));
        scaleY=scaleY.scale(0.5);
        Vec3 normDir = dir.normalize().scale(-2);
        poseStack.translate(-normDir.x,-normDir.y,-normDir.z);
        PoseStack.Pose pose = poseStack.last();

        vertex(pose,consumer,scaleY.x,scaleY.y,scaleY.z,aged,0,0,0,1,packedLight,alpha);
        vertex(pose,consumer,-scaleY.x,-scaleY.y,-scaleY.z,aged,1,0,0,1,packedLight,alpha);
        vertex(pose,consumer,normDir.x,normDir.y-scaleY.y,normDir.z,aged-1,1,0,0,1,packedLight,0);
        vertex(pose,consumer,normDir.x,normDir.y+scaleY.y,normDir.z,aged-1,0,0,0,1,packedLight,0);


        vertex(pose,consumer,scaleY.x,scaleY.y,scaleY.z,aged,0,0,0,1,packedLight,alpha);
        vertex(pose,consumer,-scaleY.x,-scaleY.y,-scaleY.z,aged,1,0,0,1,packedLight,alpha);
        vertex(pose,consumer,dir.x-scaleY.x,dir.y-scaleY.y,dir.z-scaleY.z,len+aged,1,0,0,1,packedLight,alpha);
        vertex(pose,consumer,dir.x+scaleY.x,dir.y+scaleY.y,dir.z+scaleY.z,len+aged,0,0,0,1,packedLight,alpha);

        vertex(pose,consumer,dir.x+scaleY.x-normDir.x*0.5,dir.y+scaleY.y-normDir.y*0.5,dir.z+scaleY.z-normDir.z*0.5,0.5f+len+aged,0,0,0,1,packedLight,0);
        vertex(pose,consumer,dir.x-scaleY.x-normDir.x*0.5,dir.y-scaleY.y-normDir.y*0.5,dir.z-scaleY.z-normDir.z*0.5,0.5f+len+aged,1,0,0,1,packedLight,0);
        vertex(pose,consumer,dir.x-scaleY.x,dir.y-scaleY.y,dir.z-scaleY.z,len+aged,1,0,0,1,packedLight,alpha);
        vertex(pose,consumer,dir.x+scaleY.x,dir.y+scaleY.y,dir.z+scaleY.z,len+aged,0,0,0,1,packedLight,alpha);

        poseStack.popPose();

    }

    @Override
    public boolean shouldRender(SteamProjectileEntity livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(SteamProjectileEntity entity) {
        return STEAM_LOCATION;
    }
    public void vertex(PoseStack.Pose pose, VertexConsumer consumer, double x, double y, double z, float u, float v, int normalX, int normalY, int normalZ, int packedLight, float alpha) {
        consumer.addVertex(pose, (float)x, (float)y, (float)z).setColor(1.0f,alpha,alpha,alpha).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, (float)normalX, (float)normalZ, (float)normalY);
    }
}
