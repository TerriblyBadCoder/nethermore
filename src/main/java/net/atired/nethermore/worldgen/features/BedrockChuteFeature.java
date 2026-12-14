package net.atired.nethermore.worldgen.features;

import com.mojang.serialization.Codec;
import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.misc.NMsimplexNoise;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredBlock;

public class BedrockChuteFeature extends Feature<NoneFeatureConfiguration> {
    public BedrockChuteFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> featurePlaceContext) {
        WorldGenLevel level = featurePlaceContext.level();
        BlockPos pos = featurePlaceContext.origin();
        RandomSource randumb = featurePlaceContext.random();
        float absed =(NMsimplexNoise.sampleNoise3D(pos.getX(),pos.getY(),pos.getZ(),100.0f));
        if(absed>0.1){

            boolean tru=false;
            int off = 0;
            for (int i = 0; i < 20; i++) {
                boolean truth = true;
                for (int x = -1; x <=1; x++) {
                    for (int z = -1; z <=1; z++) {
                        BlockPos pos1 = pos.offset(x,-i,z);
                        truth = truth&&!level.getBlockState(pos1.above()).isEmpty()&&level.getBlockState(pos1).isEmpty()&&level.getBlockState(pos1.below()).isEmpty();
                    }
                }
                tru =truth;
                if(tru){
                    off=i;
                    break;
                }
            }
            pos=pos.below(off);

            int height = level.dimensionType().logicalHeight()-pos.getY();
            if(tru){

                if(pos.getX()%9==0&&pos.getZ()%9==0){
                    int width = (int)((3+randumb.nextInt(3)));
                    int yOff = randumb.nextInt(7)+2;
                    for (int i = -1-yOff; i < height; i+=1) {
                        for (int x = -width-1; x <= width+1; x++) {
                            for (int z = -width-1; z <= width+1; z++) {
                                BlockPos pos1 = pos.offset(0,(i),0).offset(x,0,z);
                                if(Math.abs(x)==width||Math.abs(z)==width){
                                    if(Math.abs(x)+Math.abs(z)>=width*2-1||i>-yOff&&i%4==0){
                                        level.setBlock(pos1, NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(),2);
                                    }else if(i>=-yOff){
                                        level.setBlock(pos1, Blocks.BEDROCK.defaultBlockState(),2);
                                    }
                                }else if(Math.abs(x)<width&&Math.abs(z)<width){
                                    level.setBlock(pos1,Blocks.AIR.defaultBlockState(),2);
                                } else if (i<2-yOff) {
                                    level.setBlock(pos1, Blocks.BEDROCK.defaultBlockState(),2);
                                }
                            }
                        }
                    }

                    for (int x = -width-2; x <= width+2; x++) {
                        if(Math.abs(width-1)<Math.abs(x)){

                            DeferredBlock<Block> block =  (Math.abs(width+2)==Math.abs(x)?NMBlockInit.CHISELED_BEDROCK_LAMP:NMBlockInit.CHISELED_BEDROCK);
                            if(block==NMBlockInit.CHISELED_BEDROCK_LAMP){
                                for (int i = 0; i < 5; i++) {
                                    BlockPos pos1 = pos.offset(0,height-1+i,0).offset(x,0,width+2);
                                    level.setBlock(pos1,Blocks.BEDROCK.defaultBlockState(),2);
                                    pos1 = pos.offset(0,height-1+i,0).offset(x,0,-width-2);
                                    level.setBlock(pos1,Blocks.BEDROCK.defaultBlockState(),2);
                                }
                                BlockPos pos1 = pos.offset(0,height-1+5,0).offset(x,0,width+2);
                                level.setBlock(pos1,NMBlockInit.CHISELED_BEDROCK_LAMP.get().defaultBlockState(),2);
                                pos1 = pos.offset(0,height-1+5,0).offset(x,0,-width-2);
                                level.setBlock(pos1, NMBlockInit.CHISELED_BEDROCK_LAMP.get().defaultBlockState(),2);
                            }else{
                                BlockPos pos1 = pos.offset(0,height-1,0).offset(x,0,width+2);
                                level.setBlock(pos1,NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(),2);
                                pos1 = pos.offset(0,height-1,0).offset(x,0,-width-2);
                                level.setBlock(pos1,NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(),2);
                            }
                        }

                    }
                    for (int z = -width-1; z <= width+1; z++) {

                        if(Math.abs(width-1)<Math.abs(z)) {

                            BlockPos pos1 = pos.offset(0, height - 1, 0).offset(width + 2, 0, z);
                            level.setBlock(pos1, NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(), 2);

                            pos1 = pos.offset(0, height - 1, 0).offset(-width - 2, 0, z);
                            level.setBlock(pos1, NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(), 2);
                        }

                    }
                    //level.setBlock( pos.offset(0,height+5,0), NMBlockInit.CHISELED_BEDROCK_LAMP.get().defaultBlockState(),2);
                    for(int i = height+12; i >-32-yOff*2 ; i-=1) {
                        BlockPos pos1 = pos.offset(0,i,0);
                        if(level.getBlockState(pos1).isEmpty()){
                            level.setBlock(pos1, NMBlockInit.CABLE.get().defaultBlockState(),2);
                        }else{
                            break;
                        }
                    }
                }
                return true;
            }
        }else if(absed<-0.2){
            pos=pos.atY(level.dimensionType().logicalHeight());
        }

        return false;
    }
}
