package net.atired.nethermore.entity;

import net.atired.nethermore.networking.payloads.VelSyncPayload;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.network.PacketDistributor;

public class SteamProjectileEntity extends Entity {
public LivingEntity ownerUsual = null;
public float length=40f;
    private static final EntityDataAccessor<Float> XROT= SynchedEntityData.defineId(SteamProjectileEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> YROT= SynchedEntityData.defineId(SteamProjectileEntity.class, EntityDataSerializers.FLOAT);

public SteamProjectileEntity(EntityType<?> entityType, Level level) {
    super(entityType, level);
}
public float getXEvil(){
    return entityData.get(XROT);
}
public void setXEvil(float XEvil) {
    entityData.set(XROT, XEvil);
}
public float getYEvil(){
    return entityData.get(YROT);
}
public void setYEvil(float YEvil){
    entityData.set(YROT,YEvil);
}


@Override
public void tick() {

    super.tick();
    if(this.tickCount>1&&this.tickCount<34){
        for (int i = 0; i < (int)(length)/4; i++) {
            float customPitch = - getXEvil();
            float customYaw = -getYEvil();
            Vec3 godir2 = new Vec3(0, 0, 1).xRot(customPitch / 180.0f * 3.14f).yRot(customYaw / 180.0f * 3.14f).scale(Math.random()*(this.length+1.4f+2));
            level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE,getX()+godir2.x,getY()+0.2+godir2.y,getZ()+godir2.z,0.0,0.05+Math.random()/20.0f,0.0);
        }
    }
    if(tickCount==1){

        //playSound(CFSoundInit.SHOT.value(),0.8f,0.6f+(float)Math.random()/2f);
        float customPitch = - getXEvil();
        float customYaw = -getYEvil();
        Vec3 godir2 = new Vec3(0, 0, 1).xRot(customPitch / 180.0f * 3.14f).yRot(customYaw / 180.0f * 3.14f).scale(8);

        BlockHitResult result = level().clip(new ClipContext(getPosition(1).add(0,0.2,0), getPosition(1).add(0,0.2,0).add(godir2), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        Vec3 start = result.getLocation();
        this.length=(float)result.getLocation().distanceTo(this.getPosition(1).add(0,0.2,0));
    }
    if(this.tickCount==5){
        float customPitch = -getXRot();
        float customYaw = -getYRot();
        if(level() instanceof ServerLevel serverLevel) {

            Vec3 godir = new Vec3(0, 0, 1).xRot(customPitch / 180 * 3.14f).yRot(customYaw / 180.0f * 3.14f).scale(this.length / 2f);

            float yawCos = (float) Math.cos(customYaw / 180 * 3.14f);
            float yawSin = (float) Math.sin(customYaw / 180 * 3.14f);
            float pitchCos = (float) Math.cos(customPitch / 180 * 3.14f);
            float pitchSin = (float) Math.sin(customPitch / 180 * 3.14f);
            for (Entity other : serverLevel.getEntitiesOfClass(Entity.class, getBoundingBox().inflate(this.length), Entity::isAlive)) {
                if (other == this || this.ownerUsual == other) {
                    continue;
                }
                double translatedX = other.getX() - (this.getX() + godir.x());
                double translatedY = other.getY() + other.getBbHeight() / 2 - (this.getY() + 0.2 + godir.y());
                double translatedZ = other.getZ() - (this.getZ() + godir.z());
                double x1 = translatedX * yawCos - translatedZ * yawSin;
                double z1 = translatedX * yawSin + translatedZ * yawCos;
                double y1 = translatedY;
                double y2 = y1 * pitchCos - z1 * pitchSin;
                double z2 = y1 * pitchSin + z1 * pitchCos;
                double x2 = x1;
                if ((Math.abs(x2) <= 0.9) && (Math.abs(y2) <= 0.44 + other.getBbHeight() / 2) && (Math.abs(z2) <= this.length / 2f+0.8f)) {
                    other.hurt(damageSources().mobProjectile(this, ownerUsual), 6.5f);
                    Vec3 added = godir.multiply(1,0.2,1).normalize().scale(2).subtract(other.getDeltaMovement()).add(0, 0.4, 0);
                    other.addDeltaMovement(added);
                    PacketDistributor.sendToPlayersTrackingEntity(this, new VelSyncPayload(other.getId(), added.x, added.y, added.z));

                    if (other instanceof LivingEntity i && this.hasLineOfSight(i)) {
                        i.setRemainingFireTicks(i.getRemainingFireTicks()+80);
                        i.hurtTime = 0;
                        i.invulnerableTime = 0;
                        i.hurtMarked = false;
                        i.hurtDuration = 0;
                    }
                }
            }
        }
    }
    if(tickCount>40){
        discard();
    }
}
public boolean hasLineOfSight(Entity entity) {
    if (entity.level() != this.level()) {
        return false;
    } else {
        Vec3 vec3 = new Vec3(this.getX(), this.getEyeY(), this.getZ());
        Vec3 vec31 = new Vec3(entity.getX(), entity.getEyeY(), entity.getZ());
        return vec31.distanceTo(vec3) > 128.0 ? false : this.level().clip(new ClipContext(vec3, vec31, ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
    }
}
@Override
public boolean shouldRender(double x, double y, double z) {
    return true;
}

@Override
public void load(CompoundTag compound) {
    super.load(compound);
}

@Override
public boolean save(CompoundTag compound) {
    return super.save(compound);
}

@Override
protected void defineSynchedData(SynchedEntityData.Builder builder) {
    builder.define(XROT,0.0f);
    builder.define(YROT,0.0f);
}

@Override
protected void readAdditionalSaveData(CompoundTag compoundTag) {

}

@Override
protected void addAdditionalSaveData(CompoundTag compoundTag) {

}
}
