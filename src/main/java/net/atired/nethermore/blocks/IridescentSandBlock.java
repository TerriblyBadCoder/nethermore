package net.atired.nethermore.blocks;

import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.init.NMParticleInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class IridescentSandBlock extends ColoredFallingBlock {
    public IridescentSandBlock(ColorRGBA dustColor, Properties properties) {
        super(dustColor, properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if(random.nextFloat()<0.8){
            return;
        }
        Vec3 vecPos = pos.getCenter().add(Math.random()-0.5,0.5,Math.random()-0.5);
        level.addParticle(new BlockParticleOption(NMParticleInit.IRIDESCENT_POWDER_PARTICLE.get(),state).setPos(pos), vecPos.x,vecPos.y,vecPos.z,0.0,0.0,0.0);
        super.animateTick(state, level, pos, random);
    }
}
