package net.atired.nethermore.worldgen.features;

import com.mojang.serialization.Codec;
import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.misc.NMsimplexNoise;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class SaltPillarsFeature extends Feature<NoneFeatureConfiguration> {
    public SaltPillarsFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> featurePlaceContext) {
        WorldGenLevel level = featurePlaceContext.level();
        BlockPos pos = featurePlaceContext.origin();
        RandomSource randumb = featurePlaceContext.random();
        int yOff = 0;
        if(Math.random()>0.3){
            pos=pos.below(40);
            yOff=-40;
        }
        if(!level.getBlockState(pos.above()).isEmpty()&&level.getBlockState(pos).isEmpty()){
            float absed = Math.abs(NMsimplexNoise.sampleNoise3D(pos.getX(),pos.getY(),pos.getZ(),10.0f));
            if(absed<0.2){
                return false;
            }else{
                absed = 0.5f+absed*0.5f;
            }
            int height = (int)((8+randumb.nextInt(10))*absed);
            if(yOff<0){
                height=Math.max(height-4,0)+2;
            }
            for (int i = 0; i < height; i+=1) {
                int width = (int)Math.pow( (height-i),0.5);
                int oX = randumb.nextIntBetweenInclusive(-width,width);
                int oZ = randumb.nextIntBetweenInclusive(-width,width);
                for (int x = -width; x < width; x++) {
                    for (int z = -width; z < width; z++) {
                        for (int y = -width+1; y <= width; y++) {
                            BlockPos pos1 = pos.offset(oX,(int)(-i*2),oZ).offset(x,y,z);
                            if((i/(float)height)+NMsimplexNoise.sampleNoise3D(pos1.getX(),pos1.getY()+4000,pos1.getZ(),20)/4.0f>0.8){

                                level.setBlock(pos1,NMBlockInit.SALT_BLOCK.get().defaultBlockState(),2);
                            }else{

                                level.setBlock(pos1,NMBlockInit.SMOKED_SALT_BLOCK.get().defaultBlockState(),2);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
