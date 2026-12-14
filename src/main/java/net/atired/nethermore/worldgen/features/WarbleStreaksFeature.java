package net.atired.nethermore.worldgen.features;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.serialization.Codec;
import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.misc.NMsimplexNoise;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class WarbleStreaksFeature extends Feature<NoneFeatureConfiguration> {
    public WarbleStreaksFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> featurePlaceContext) {
        WorldGenLevel level = featurePlaceContext.level();
        BlockPos pos = featurePlaceContext.origin();
        int yOff= 0;
        if(Math.random()>0.6){
            pos=pos.above(25);
            yOff=25;
        }
        if(Math.random()>0.8){
            pos=pos.atY(110);
            yOff=53;
        }

        for (int x = -8; x <= 8; x++) {
            for (int z = -8; z <= 8; z++) {
                float moveThisTimeAround = 1.0f;
                int moveLeft = 4;
                for (int y = -8; y <= 8; y++) {
                    BlockPos pos1 = pos.offset(x,y,z);
                    float place= Math.abs(NMsimplexNoise.sampleNoise3D(pos1.getX(),pos1.getY()/3.0f,pos1.getZ(),90));
                    float place3= Math.abs(NMsimplexNoise.sampleNoise3D(pos1.getX(),pos1.getY()/12.0f,pos1.getZ(),30));
                    place=(place%0.16f)*Math.clamp((60+yOff-(pos.getY()+y))/8.0f,0.0f,1.2f)*Math.clamp(((pos.getY()+y)-40-yOff)/4.0f,0.0f,1.0f);
                    float place2= Math.abs(NMsimplexNoise.sampleNoise3D(pos1.getX(),pos1.getY()/2.0f,pos1.getZ()+4294,90));
                    if(place3<0.25&&place2>0.4&&moveLeft>0&&level.getBlockState(pos1).is(NMBlockInit.IRIDESCENT_SAND)&&level.getBlockState(pos1.above()).isEmpty()){
                        boolean oldOne = level.getBlockState(pos1.below()).is(NMBlockInit.IRIDESCENT_SAND)&&level.getBlockState(pos1.below(2)).is(NMBlockInit.WARBLE);
                        if(!oldOne){
                            level.setBlock(pos1,  NMBlockInit.WARBLE.get().defaultBlockState(),2);
                            moveLeft-=1;
                            level.setBlock(pos1.above(),  NMBlockInit.IRIDESCENT_SAND.get().defaultBlockState(),2);
                            if(moveLeft==0){
                                level.setBlock(pos1.above(2),  NMBlockInit.IRIDESCENT_SAND.get().defaultBlockState(),2);
                            }
                        }
                    } else if(place*(float)Math.pow(place2,0.33f)>0.096f&&!level.getBlockState(pos1).isEmpty()&&(((level.getBlockState(pos1).is(BlockTags.NETHER_CARVER_REPLACEABLES)||level.getBlockState(pos1).is(NMBlockInit.SMOKED_SALT_BLOCK))&&level.getBlockState(pos1).is(BlockTags.MINEABLE_WITH_PICKAXE)))&&level.getBlockState(pos1).getFluidState().isEmpty()){
                        level.setBlock(pos1, NMBlockInit.WARBLE.get().defaultBlockState(),2);
                    }
                    else if(place*(float)Math.pow(place2,0.33f)>0.026f&&!level.getBlockState(pos1).isEmpty()&&(((level.getBlockState(pos1).is(BlockTags.NETHER_CARVER_REPLACEABLES)||level.getBlockState(pos1).is(NMBlockInit.SMOKED_SALT_BLOCK))&&level.getBlockState(pos1).is(BlockTags.MINEABLE_WITH_PICKAXE)))&&level.getBlockState(pos1).getFluidState().isEmpty()){
                        level.setBlock(pos1, Blocks.BLACKSTONE.defaultBlockState(),2);

                    }
                    if(level.getBlockState(pos1).isEmpty()&&level.getBlockState(pos1.below()).is(NMBlockInit.IRIDESCENT_SAND)&&place2>0.3&& Math.random()>0.85){
                        level.setBlock(pos1, NMBlockInit.IRIDESCENT_WEED.get().defaultBlockState(),2);

                    }
                }
            }
        }
        return true;
    }
}
