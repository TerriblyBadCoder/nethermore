package net.atired.nethermore.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.atired.nethermore.Nethermore;
import net.atired.nethermore.accessors.GameRendererResourceManagerAccessor;
import net.atired.nethermore.accessors.PostChainDepthPassAccessor;
import net.atired.nethermore.blockentities.BannerPinBlockEntity;
import net.atired.nethermore.blockentities.InfusingStandMenu;
import net.atired.nethermore.client.particles.*;
import net.atired.nethermore.client.renderers.*;
import net.atired.nethermore.client.renderers.blockentities.BannerPinBlockEntityRenderer;
import net.atired.nethermore.client.renderers.blockentities.InfusingStandBlockEntityRenderer;
import net.atired.nethermore.client.renderers.models.*;
import net.atired.nethermore.client.screens.InfusingStandScreen;
import net.atired.nethermore.entity.ObserverEntity;
import net.atired.nethermore.init.NMBlockEntityInit;
import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.init.NMEntityInit;
import net.atired.nethermore.init.NMParticleInit;
import net.atired.nethermore.misc.NMsimplexNoise;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.joml.Matrix4f;

import java.awt.*;
import java.io.IOException;

@Mod(value = Nethermore.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Nethermore.MODID, value = Dist.CLIENT)
public class NethermoreClient {
    public static NMClientProxy PROXY = new NMClientProxy();
    public static ResourceLocation TARREDEFFECT = Nethermore.getId("shaders/post/tarred.json");
    public static PostChain TARRED = null;
    public static ResourceLocation TUMOREFFECT = Nethermore.getId("shaders/post/tumor.json");
    public static PostChain TUMOR = null;
    public static ResourceLocation SALTEDEFFECT = Nethermore.getId("shaders/post/salted.json");
    public static PostChain SALTED = null;
    public static ResourceLocation SCRAMBLEDEFFECT = Nethermore.getId("shaders/post/scrambled.json");
    public static PostChain SCRAMBLED = null;
    public static ResourceLocation CHERRYEFFECT = Nethermore.getId("shaders/post/cherry.json");
    public static PostChain CHERRY = null;

    public static ResourceLocation GAZINGEFFECT = Nethermore.getId("shaders/post/gazing.json");
    public static PostChain GAZING = null;
    public NethermoreClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

    }
    public static int[] SIZED = {160,90};
    protected static final ResourceLocation CLOUDS_LOCATION = ResourceLocation.withDefaultNamespace("textures/environment/clouds.png");
    public static void renderHauntedCragsSky(PoseStack poseStack){

        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);

        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, CLOUDS_LOCATION);
        float light = (float)Math.pow(PROXY.lightNess,0.5);
        float off = (float)Math.pow(PROXY.lightNess,0.2);
        float timed=-(float)Math.pow(PROXY.lightNess,1.0)/20.0f;

        Tesselator tesselator = Tesselator.getInstance();
        for(int i = 5; i >=0; --i) {
            poseStack.pushPose();
            poseStack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));
            Matrix4f matrix4f = poseStack.last().pose();
            BufferBuilder bufferbuilder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            float v = -10.0F - i * 5;
            bufferbuilder.addVertex(matrix4f, -200.0F, v, -200.0F).setUv(0.0F+i/8.0f+timed, 0.0F+i/8.0f+timed).setColor(0,0.0f,0,light);
            bufferbuilder.addVertex(matrix4f, -200.0F, v, 200.0F).setUv(0.0F+i/8.0f+timed, 1.0F+i/8.0f+timed).setColor(0,0.0f,0,light);
            bufferbuilder.addVertex(matrix4f, 200.0F, v, 200.0F).setUv(1.0F+i/8.0f+timed, 1.0F+i/8.0f+timed).setColor(0,0.0f,0,light);
            bufferbuilder.addVertex(matrix4f, 200.0F, v, -200.0F).setUv(1.0F+i/8.0f+timed, 0.0F+i/8.0f+timed).setColor(0,0.0f,0,light);
            BufferUploader.drawWithShader(bufferbuilder.buildOrThrow());
            poseStack.popPose();
        }

        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    @SubscribeEvent
    public static void world(RenderLevelStageEvent renderLevelStageEvent){
        if(renderLevelStageEvent.getStage()== RenderLevelStageEvent.Stage.AFTER_SKY&&PROXY.lightNess>0.0){
//            PoseStack posestack = new PoseStack();
//            posestack.mulPose(renderLevelStageEvent.getModelViewMatrix());
//            renderHauntedCragsSky(posestack);
        }
        if(renderLevelStageEvent.getStage()== RenderLevelStageEvent.Stage.AFTER_ENTITIES&&DEPTH_TARGET!=null){
            PostChain[] chains = {TUMOR,SCRAMBLED,SALTED};
            DEPTH_TARGET.copyDepthFrom(Minecraft.getInstance().getMainRenderTarget());

            //RESET
            Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
            for(PostChain i : chains){
                if(i instanceof PostChainDepthPassAccessor accessor){
                    accessor.depthEmPostPasses("TrueDepthSampler",DEPTH_TARGET);
                }
            }

            Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
//            if( NethermoreClient.PROXY.blueNess>0.01f){
//
//            }
        }
    }
    public static RenderTarget DEPTH_TARGET = null;
    public static RenderTarget ARM_DEPTH_TARGET = null;
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(NMBlockEntityInit.BANNER_PIN_ENTITY.get(), BannerPinBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(NMBlockEntityInit.INFUSING_STAND_ENTITY.get(), InfusingStandBlockEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.UNPHEASANT.get(), UnpheasantEntityRenderer::new);

        event.registerEntityRenderer(NMEntityInit.NOO.get(), NooEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.EGO_MASK.get(), EgoMaskEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.EGO.get(), EgoEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.PYLON.get(), PylonEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.SOUL.get(), SoulProjEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.ASH_BALL.get(), AshBallEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.ONLOOKER.get(), OnlookerEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.BEHOLDER.get(), ObserverEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.ECT.get(), EctEntityRenderer::new);

        event.registerEntityRenderer(NMEntityInit.TARLING.get(), TarlingEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.SLITHER.get(), SlitherEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.MORBID_PIGLIN.get(), MorbidPiglinEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.DISGUSTLING.get(), DisgustlingEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.DISGUSTLING_HEAD.get(), EmptyEntityRenderer::new);

        event.registerEntityRenderer(NMEntityInit.STEAMED.get(), SteamedEntityRenderer::new);
        event.registerEntityRenderer(NMEntityInit.STEAM.get(), SteamProjectileEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((a, b) -> {
            return 0x999999;
        }, NMBlockInit.GARBAGE_HEAP.get().asItem());
    }
    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {

        event.register((blockState, blockAndTintGetter, blockPos, tintIndex) -> {
            if(blockPos!=null){
                float minimal = Math.min(1.0f,0.8f+ NMsimplexNoise.sampleNoise3D(blockPos.getX(),blockPos.getY()/4.0f,blockPos.getZ(),90.0f)%0.2f);
                int a = (int)(minimal*255);
                minimal = Math.min(1.0f,0.8f+ NMsimplexNoise.sampleNoise3D(blockPos.getX(),blockPos.getY()/3.0f,blockPos.getZ()/2.0f,90.0f)%0.2f);
                int b = (int)(minimal*255);
                minimal = Math.min(1.0f,0.8f+ NMsimplexNoise.sampleNoise3D(blockPos.getX()/2.0f,blockPos.getY()/5.0f,blockPos.getZ()+400,90.0f)%0.2f);
                int c = (int)(minimal*255);
                return new Color(a,b,c,255).getRGB();
            }
            return 0xAAAAAAAA;
        }, NMBlockInit.IRIDESCENT_SAND.get(),NMBlockInit.IRIDESCENT_WEED.get());
        event.register((blockState, blockAndTintGetter, blockPos, tintIndex) -> {
            if(blockPos!=null){
                float minimal = Math.min(1.0f,0.9f+ NMsimplexNoise.sampleNoise3D(blockPos.getX(),blockPos.getY()*4.0f,blockPos.getZ(),4.0f)/12.5f);
                int a = (int)(minimal*255);
                 minimal = Math.min(1.0f,0.6f+ NMsimplexNoise.sampleNoise3D(blockPos.getX(),blockPos.getY()*3.0f,blockPos.getZ()/2.0f,4.0f)/12.5f);
                int b = (int)(minimal*255);
                 minimal = Math.min(1.0f,0.6f+ NMsimplexNoise.sampleNoise3D(blockPos.getX()/2.0f,blockPos.getY()*5.0f,blockPos.getZ()+400,4.0f)/12.5f);
                int c = (int)(minimal*255);
                return new Color(a,b,c,255).getRGB();
            }
            return 0xAA9999FF;
        }, NMBlockInit.GARBAGE_HEAP.get());
        event.register((blockState, blockAndTintGetter, blockPos, tintIndex) -> {
            if(blockPos!=null){
                float minimal = Math.min(1.0f,1.0f+ NMsimplexNoise.sampleNoise3D(blockPos.getX(),blockPos.getY()*4.0f,blockPos.getZ(),14.0f)/4.0f);
                int a = (int)(minimal*255);
                return new Color(255,a,a,255).getRGB();
            }
            return 0xFFFFFFFF;
        }, NMBlockInit.SOUL_LINING_BLOCK.get(), NMBlockInit.SOUL_CRYSTAL_BLOCK.get());
    }
    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(NMParticleInit.PAPER_TRAIL_PARTICLE.get(), PaperTrailParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.TAR_POP_PARTICLE.get(), TarParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.TAR_SLOP_PARTICLE.get(), TarSlopParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.HEXATED_SPIKE_PARTICLE.get(), HexatedSpikeParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.HEXATED_POP_CIRCLE_PARTICLE.get(), HexatedPopCircleParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.WHISPER_PARTICLE.get(), WhisperParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.SOUL_PARTICLE.get(), SoulParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.OPEN_PARTICLE.get(), OpenParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.RUNE_PARTICLE.get(), RuneParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.TEAR_PARTICLE.get(), TearParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.SOUL_BOOM_PARTICLE.get(), SoulBoomParticle.Provider::new);
        event.registerSpriteSet(NMParticleInit.IRIDESCENT_POWDER_PARTICLE.get(), IridescentPowderParticle.Provider::new);
    }
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(UnpheasantEntityModel.LAYER_LOCATION, UnpheasantEntityModel::createBodyLayer);


        event.registerLayerDefinition(NooEntityModel.LAYER_LOCATION, NooEntityModel::createBodyLayer);
        event.registerLayerDefinition(OnlookerEntityModel.LAYER_LOCATION, OnlookerEntityModel::createBodyLayer);
        event.registerLayerDefinition(ObserverEntityModel.LAYER_LOCATION, ObserverEntityModel::createBodyLayer);
        event.registerLayerDefinition(EgoEntityModel.LAYER_LOCATION, EgoEntityModel::createBodyLayer);
        event.registerLayerDefinition(PylonEntityModel.LAYER_LOCATION, PylonEntityModel::createBodyLayer);


        event.registerLayerDefinition(TarlingEntityModel.LAYER_LOCATION, TarlingEntityModel::createBodyLayer);
        event.registerLayerDefinition(SlitherEntityModel.LAYER_LOCATION, SlitherEntityModel::createBodyLayer);
        event.registerLayerDefinition(MorbidPiglinEntityModel.LAYER_LOCATION, MorbidPiglinEntityModel::createBodyLayer);
        event.registerLayerDefinition(DisgustlingEntityModel.LAYER_LOCATION, DisgustlingEntityModel::createBodyLayer);
        event.registerLayerDefinition(SteamedEntityModel.LAYER_LOCATION, SteamedEntityModel::createBodyLayer);
    }
    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(NMBlockEntityInit.INFUSING_MENU.get(), InfusingStandScreen::new);
    }
    @SubscribeEvent
    public static void registerShaders(RegisterShadersEvent event) throws IOException {
        if (Minecraft.getInstance().gameRenderer instanceof GameRendererResourceManagerAccessor accessor) {
            SIZED= new int[]{Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight()};
            TARRED= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), TARREDEFFECT);
            TARRED.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            SCRAMBLED= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), SCRAMBLEDEFFECT);
            SCRAMBLED.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            SALTED= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), SALTEDEFFECT);
            SALTED.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            CHERRY= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), CHERRYEFFECT);
            CHERRY.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            TUMOR= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), TUMOREFFECT);
            TUMOR.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            GAZING= new PostChain(Minecraft.getInstance().getTextureManager(), accessor.nethermore$myPrecious(), Minecraft.getInstance().getMainRenderTarget(), GAZINGEFFECT);
            GAZING.resize(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            TUMOR.addTempTarget("depthtumortarget",Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            DEPTH_TARGET=TUMOR.getTempTarget("depthtumortarget");
            TUMOR.addTempTarget("armdepthtumortarget",Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight());
            ARM_DEPTH_TARGET=TUMOR.getTempTarget("armdepthtumortarget");

        }
    }
    @SubscribeEvent
    public static void clientTickEvent(ClientTickEvent.Pre post) throws IOException {
        if((SIZED[0]!=Minecraft.getInstance().getWindow().getWidth()||
                SIZED[1]!=Minecraft.getInstance().getWindow().getHeight())&&
                TUMOR!=null) {
            SIZED[0] = Minecraft.getInstance().getWindow().getWidth();
            SIZED[1] = Minecraft.getInstance().getWindow().getHeight();
            TUMOR.resize(SIZED[0],SIZED[1]);
            TARRED.resize(SIZED[0],SIZED[1]);
            SCRAMBLED.resize(SIZED[0],SIZED[1]);
            GAZING.resize(SIZED[0],SIZED[1]);
            CHERRY.resize(SIZED[0],SIZED[1]);
            SALTED.resize(SIZED[0],SIZED[1]);
            if(DEPTH_TARGET!=null){

                ARM_DEPTH_TARGET.resize(SIZED[0],SIZED[1],true);
                DEPTH_TARGET.resize(SIZED[0],SIZED[1],true);
            }

        }
    }



    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }
}
