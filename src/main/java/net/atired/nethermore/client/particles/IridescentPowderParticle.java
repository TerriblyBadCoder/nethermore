package net.atired.nethermore.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class IridescentPowderParticle extends TextureSheetParticle {
    private SpriteSet spriteSet;
    private int sprOff = 0;
    protected IridescentPowderParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprite) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.lifetime=40;
        this.yd=ySpeed;
        this.xd=xSpeed;
        this.zd=zSpeed;
        this.xd*=0.28f;
        this.zd*=0.28f;
        this.gravity=-0.02f-(float)Math.random()/7.0f;
        this.quadSize*=2.6f;
        this.sprOff=(int)(Math.random()*50);
        this.spriteSet=sprite;
        this.roll = (float)(Math.random()-0.5)/4.0f;
        this.oRoll=this.roll;
        this.alpha=0;
        this.setSpriteFromAge(spriteSet);
    }

    @Override
    public void tick() {
        this.oRoll=roll;
        float tempA =Math.min((1.0f-(float)((float)this.age/(float)this.lifetime))*6.0f,1.0f);
        this.alpha= Mth.lerp(0.4f,this.alpha,tempA);
        this.setSpriteFromAge(spriteSet);
        super.tick();
    }

    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {

        super.render(buffer, renderInfo, partialTicks);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<BlockParticleOption> {
        private final SpriteSet sprite;

        public Provider(SpriteSet sprites) {
            this.sprite = sprites;
        }

        public Particle createParticle(BlockParticleOption type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            IridescentPowderParticle flameparticle = new IridescentPowderParticle(level, x, y, z, xSpeed, ySpeed, zSpeed,sprite);
            BlockState blockstate = type.getState();
            BlockPos blockpos = type.getPos();
            int i = Minecraft.getInstance().getBlockColors().getColor(blockstate, level, blockpos,0);

            float f = (float)(i >> 16 & 0xFF) / 255.0F;
            float f1 = (float)(i >> 8 & 0xFF) / 255.0F;
            float f2 = (float)(i & 0xFF) / 255.0F;
            flameparticle.setColor(f,f1,f2);
            return flameparticle;
        }
    }
}
