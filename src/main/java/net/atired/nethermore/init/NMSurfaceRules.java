package net.atired.nethermore.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.minecraft.world.level.levelgen.SurfaceRules.state;

public class NMSurfaceRules {

    private static SurfaceRules.RuleSource block(Block block) {
        return state(block.defaultBlockState());
    }
    private static SurfaceRules.RuleSource block(DeferredBlock<Block> block) {
        return state(block.get().defaultBlockState());
    }
    public static SurfaceRules.RuleSource nether() {
        SurfaceRules.ConditionSource surfacerules$conditionsource2 = SurfaceRules.yStartCheck(VerticalAnchor.absolute(30), 0);
        SurfaceRules.ConditionSource surfacerules$conditionsource3 = SurfaceRules.not(SurfaceRules.yStartCheck(VerticalAnchor.absolute(35), 0));
        SurfaceRules.ConditionSource surfacerules$conditionsource8 = SurfaceRules.noiseCondition(Noises.PATCH, -0.012);
        SurfaceRules.ConditionSource surfacerules$conditionsource11 = SurfaceRules.noiseCondition(Noises.NETHER_STATE_SELECTOR, 0.1);
        SurfaceRules.ConditionSource surfacerules$conditionsource12 = SurfaceRules.noiseCondition(Noises.NETHER_STATE_SELECTOR, -0.2);
        SurfaceRules.RuleSource surfacerules$rulesource = SurfaceRules.ifTrue(
                surfacerules$conditionsource8, SurfaceRules.ifTrue(surfacerules$conditionsource2, SurfaceRules.ifTrue(surfacerules$conditionsource3, block(Blocks.GRAVEL)))
        );

        SurfaceRules.RuleSource saltFlats = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(NMBiomeInit.SALT_FLATS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue((SurfaceRules.yStartCheck(VerticalAnchor.absolute(83), 0)),SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_CEILING,
                                SurfaceRules.ifTrue(surfacerules$conditionsource12,
                                        block(NMBlockInit.SMOKED_SALT_BLOCK))
                        )),
                        SurfaceRules.ifTrue( SurfaceRules.not(SurfaceRules.yStartCheck(VerticalAnchor.absolute(45), 0)),SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                SurfaceRules.ifTrue(surfacerules$conditionsource12,
                                        block(NMBlockInit.IRIDESCENT_SAND))
                        )),
                        SurfaceRules.ifTrue((SurfaceRules.yStartCheck(VerticalAnchor.absolute(60), 0)),SurfaceRules.ifTrue( SurfaceRules.not(SurfaceRules.yStartCheck(VerticalAnchor.absolute(85), 0)),SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                SurfaceRules.ifTrue(surfacerules$conditionsource12,
                                        block(NMBlockInit.IRIDESCENT_SAND))
                        )))
                )
        );
        SurfaceRules.RuleSource scrambledPits = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(NMBiomeInit.SCRAMBLED_PITS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.verticalGradient("bedrock_roof", VerticalAnchor.belowTop(5), VerticalAnchor.top())), block(Blocks.BEDROCK))
                        ,SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_CEILING, SurfaceRules.sequence(SurfaceRules.ifTrue(surfacerules$conditionsource11, block(Blocks.SOUL_SAND)), block(Blocks.SOUL_SOIL))
                        ),
                        SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                SurfaceRules.sequence(surfacerules$rulesource, SurfaceRules.ifTrue(surfacerules$conditionsource11, block(Blocks.SOUL_SAND)), block(Blocks.SOUL_SOIL))
                        )
                )
        );
        SurfaceRules.RuleSource hauntedCrags = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(NMBiomeInit.HAUNTED_CRAGS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.verticalGradient("bedrock_roof", VerticalAnchor.belowTop(5), VerticalAnchor.top())), block(Blocks.BEDROCK))
                        ,SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_CEILING, block(Blocks.BASALT)
                        ),
                        SurfaceRules.ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                block(Blocks.BASALT)
                        )
                )
        );
        System.out.println("I AM LOSING IT!");
        return SurfaceRules.sequence(scrambledPits,hauntedCrags,saltFlats);
    }

}
