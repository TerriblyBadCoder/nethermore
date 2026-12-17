package net.atired.nethermore.worldgen.features;

import com.mojang.serialization.Codec;
import net.atired.nethermore.init.NMBlockInit;
import net.atired.nethermore.misc.NMsimplexNoise;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredBlock;

public class BedrockPipelineFeature extends Feature<NoneFeatureConfiguration> {

    public BedrockPipelineFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> featurePlaceContext) {
        WorldGenLevel level = featurePlaceContext.level();
        BlockPos pos = featurePlaceContext.origin();
        RandomSource randumb = featurePlaceContext.random();
        float absed = (NMsimplexNoise.sampleNoise3D(pos.getX(), pos.getY(), pos.getZ(), 100.0f));
        if (absed > 0.15) {
            DeferredBlock<Block> block = Math.random()>0.8?NMBlockInit.CHISELED_BEDROCK_LAMP:NMBlockInit.CHISELED_BEDROCK;
            int height = level.dimensionType().logicalHeight()-pos.getY();
            if(level.getBlockState(pos).isEmpty()&&pos.getX()%2==0&&pos.getZ()%2==0){
                Direction dir = Direction.WEST;
                int randum = randumb.nextInt(4);
                for (int i = 0; i < randum; i++) {
                    dir=dir.getClockWise();
                }
                for (int i = 0; i < height; i++) {
                    BlockPos pos1= pos.offset(0,i,0);
                    if(i>4){
                        level.setBlock(pos1, NMBlockInit.BEDROCK_TILES.get().defaultBlockState(),2);
                    }else{
                        level.setBlock(pos1, Blocks.BEDROCK.defaultBlockState(),2);
                    }
                }

                level.setBlock(pos, block.get().defaultBlockState(),2);
                for (int i = 0; i < 12; i++) {

                    pos=pos.relative(dir);
                    if(i==0||i==10){
                        level.setBlock(pos, NMBlockInit.CHISELED_BEDROCK.get().defaultBlockState(),2);
                    }else{
                        level.setBlock(pos, Blocks.BEDROCK.defaultBlockState(),2);
                    }

                }
                level.setBlock(pos, block.get().defaultBlockState(),2);
                for (int i = 1; i < height; i++) {
                    BlockPos pos1= pos.offset(0,i,0);
                    level.setBlock(pos1, Blocks.BEDROCK.defaultBlockState(),2);
                }
            }
            return true;
        }else if(absed<-0.6){
            pos=pos.atY(30+randumb.nextInt(30));
            double added = randumb.nextDouble()*3.0f;
            float rotten = randumb.nextFloat()*3.14f*4.0f;
            for (int z = -12; z < 12; z++) {
                for (int x = -12; x < 12; x++) {
                    int counted = 3;
                    label1: for (int y = 4; y > -4; y--) {
                        Vec3 norm= new Vec3(x,0,z).normalize();
                        double len = new Vec3(x,0,z).length();
                        BlockPos pos1 = pos.offset(x,y,z);
                        float noisy = Math.abs(NMsimplexNoise.sampleNoise3D(pos1.getX(),pos1.getY()/6.0f-3000,pos1.getZ(),45.0f));
                        if(noisy%0.3>0.12+(pos1.getY()-30)/40.0f){
                            if(!level.getBlockState(pos1).isEmpty()&&level.getBlockState(pos1.above()).isEmpty()&&!level.getBlockState(pos1.below()).isEmpty()){
                                Direction dir = Direction.WEST;
                                for (int i = 0; i < 4; i++) {
                                    if(level.getBlockState(pos1.relative(dir)).isEmpty()){
                                        continue label1;
                                    }
                                    dir=dir.getClockWise();
                                }
                                level.setBlock(pos1,Blocks.LAVA.defaultBlockState(),2);
                            }
                        }

                    }
                }
            }
        }
        return false;
    }
}
