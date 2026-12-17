package net.atired.nethermore.blocks;

import net.atired.nethermore.init.NMParticleInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class WetSaltBlock extends Block {
    public WetSaltBlock(Properties properties) {
        super(properties);
    }
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if(random.nextFloat()>0.01f){
            level.addParticle(ParticleTypes.DRIPPING_WATER, pos.getX()+Math.random()*0.7+0.15,pos.getY(),pos.getZ()+Math.random()*0.7+0.15,0,0,0);
            level.addParticle(ParticleTypes.FALLING_WATER, pos.getX()+Math.random()*0.7+0.15,pos.getY(),pos.getZ()+Math.random()*0.7+0.15,0,0,0);

        }
        super.animateTick(state, level, pos, random);
    }
}
