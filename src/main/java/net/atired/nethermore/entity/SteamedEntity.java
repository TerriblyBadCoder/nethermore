package net.atired.nethermore.entity;

import net.atired.nethermore.init.NMEntityInit;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class SteamedEntity extends Monster {
    public boolean canMove=true;
    public int attackDelay = 40;
    private static final EntityDataAccessor<Float> RELEASE= SynchedEntityData.defineId(SteamedEntity.class, EntityDataSerializers.FLOAT);
    public SteamedEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void tick() {
        this.canMove=true;
        if(this.getRelease()>0.2f){
            Vec3 dir = getViewVector(1).yRot((float)Math.random()-0.5f).xRot((float)Math.random()-0.5f).zRot((float)Math.random()-0.5f);
            Vec3 pos = getPosition(1).add(0,getBbHeight()/2.0f,0).add(getViewVector(1).multiply(1,0,1).normalize().yRot(3.14f/2.0f*0.9f).scale(0.73));
            dir=dir.scale(Math.random()/4.0f+0.1f);
            level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE,pos.x,pos.y,pos.z,dir.x,dir.y,dir.z);
        }
        if(getTarget()!=null&&this.attackDelay>0){
            this.attackDelay-=1;
            if(this.attackDelay<15){
                float angleTo=0f;
                float angleToX=0f;
                Vec3 pos = getPosition(1).add(0,getBbHeight()/2.0f,0).add(getViewVector(1).multiply(1,0,1).normalize().yRot(3.14f/2.0f*0.9f).scale(0.73));

                if(this.attackDelay==7&&level() instanceof ServerLevel serverLevel){

                    Vec3 dirTo=getTarget().getPosition(1).subtract(pos).multiply(1,0,1).normalize();
                    double sourceAngle=-getYRot()/180f*3.14f;
                    double targetAngle=Mth.atan2(dirTo.x,dirTo.z);
                    double sin = Math.sin(targetAngle - sourceAngle);
                    double cos = Math.cos(targetAngle - sourceAngle);
                    angleTo=(float)Math.atan2(sin,cos);
                    angleTo*=-1f;
                    angleTo=Mth.clamp(angleTo,-0.25f,0.25f);

                    dirTo=getTarget().getPosition(1).add(0,getTarget().getBbHeight()*0.5,0).subtract(pos).multiply(1,1,1).normalize();
                    sourceAngle=-getXRot()/180f*3.14f;
                    targetAngle=Math.asin(dirTo.y);
                    angleToX=(float)Math.sin(targetAngle-sourceAngle);
                    angleToX*=-1f;

                    angleToX=Mth.clamp(angleToX,-0.25f,0.25f);
                    SteamProjectileEntity bulletEntity=new SteamProjectileEntity(NMEntityInit.STEAM.get(),serverLevel);
                    bulletEntity.ownerUsual=this;
                    serverLevel.addFreshEntity(bulletEntity);
                    bulletEntity.setPos(pos.add((Math.random()-0.5)/6f,(Math.random()-0.5)*0.2f,(Math.random()-0.5)/6f));
                    bulletEntity.setYRot(getYRot()+angleTo/3.14f*180f);
                    bulletEntity.setXRot(getXRot()+angleToX/3.14f*180f);
                    bulletEntity.setXEvil(bulletEntity.getXRot());
                    bulletEntity.setYEvil(bulletEntity.getYRot());
                }
                this.setRelease(Mth.lerp(0.33f,this.getRelease(),1.0f));
            }else{
                this.attackDelay-=1;
                this.setRelease(Mth.lerp(0.33f,this.getRelease(),0.0f));
            }

            if(this.attackDelay<126&&this.getPosition(1).multiply(1,0,1).distanceTo(getTarget().getPosition(1).multiply(1,0,1))<8){
                this.lookAt(getTarget(),150.0f,150.0f);
                this.stopInPlace();
                this.lookAt(getTarget(),150.0f,150.0f);
                this.canMove=false;
                this.attackDelay=Math.max(this.attackDelay-7,Math.min(this.attackDelay,15));
            }
            if(this.attackDelay<=0){
                if(Math.random()>0.1){
                    this.attackDelay=160;
                }else{
                    this.attackDelay=23;
                }
            }
        }else if(level() instanceof ServerLevel serverLevel){
            this.setRelease(Mth.lerp(0.5f,this.getRelease(),0.0f));
        }
        float yRot = getYRot();
        float xRot = getXRot();
        super.tick();
        if(!this.canMove&&this.attackDelay<14){
            setYRot(yRot);
            setXRot(xRot);
        }
    }

    @Override
    public float getSpeed() {
        if(!this.canMove){
            return 0.0f;
        }
        return super.getSpeed();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.2));

        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(3, new AvoidEntityGoal(this, Player.class,16.0f,1.0f,1.0f,(a)->{return this.attackDelay>130;}));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.0f,false));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this, new Class[0])).setAlertOthers(new Class[0]));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));

        super.registerGoals();
    }
    public static AttributeSupplier.Builder createSteamedAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.39).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.MAX_HEALTH,30);
    }
    public float getRelease(){
        return entityData.get(RELEASE);
    }
    public void setRelease(float release){
        entityData.set(RELEASE,release);
    }
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(RELEASE,0.0f);
        super.defineSynchedData(builder);
    }
}
