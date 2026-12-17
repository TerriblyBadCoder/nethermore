package net.atired.nethermore.worldgen;

import net.atired.nethermore.Nethermore;
import net.atired.nethermore.worldgen.features.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class NMFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, Nethermore.MODID);
    public static final Supplier<Feature<NoneFeatureConfiguration>> TUMOR_FEATURE =
            FEATURES.register("tumor_feature", () -> new TumorFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SMALL_TUMOR_FEATURE =
            FEATURES.register("small_tumor_feature", () -> new TumorFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> TUMOR_PILLAR_FEATURE =
            FEATURES.register("tumor_pillar_feature", () -> new TumorPillarFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> BASALT_LINES_FEATURE =
            FEATURES.register("basalt_lines_feature", () -> new BasaltLinesFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> CRIMSON_BUMP_FEATURE =
            FEATURES.register("crimson_bump_feature", () -> new CrimsonBumpFeature(NoneFeatureConfiguration.CODEC));


    public static final Supplier<Feature<NoneFeatureConfiguration>> WHISPERING_THORN_FEATURE =
            FEATURES.register("whispering_thorn_feature", () -> new WhisperingThornFeature(NoneFeatureConfiguration.CODEC));


    public static final Supplier<Feature<NoneFeatureConfiguration>> SOUL_BUMP_FEATURE =
            FEATURES.register("soul_bump_feature", () -> new SoulStackedBumpFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SHATTER_FEATURE =
            FEATURES.register("shatter_feature", () -> new CerebroCollumnFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> BRICK_ROAD_FEATURE =
            FEATURES.register("brick_road_feature", () -> new BrickRoadFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SLAG_FEATURE =
            FEATURES.register("slag_feature", () -> new ShatterFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> BILESTONE_FEATURE =
            FEATURES.register("bilestone_feature", () -> new BileStoneFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> IRON_RAFTERS_FEATURE =
            FEATURES.register("iron_rafters_feature", () -> new IronRaftersFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SC_MR_FEATURE =
            FEATURES.register("sc_mr_feature", () -> new ScrambledPitsMonsterRoom(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SILL_SHROOM_FEATURE =
            FEATURES.register("sill_shroom_feature", () -> new SillShroomFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> CREEPING_IVY_FEATURE =
            FEATURES.register("creeping_ivy_feature", () -> new CreepingIvyFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> CORKBORED_FEATURE =
            FEATURES.register("corkbored_feature", () -> new CorkBoredFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> OUTCROP_FEATURE =
            FEATURES.register("outcrop_feature", () -> new BasaltOutcropFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SALT_FEATURE =
            FEATURES.register("salt_feature", () -> new SaltOutcropFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> WS_FEATURE =
            FEATURES.register("ws_feature", () -> new WarbleStreaksFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> SALT_PILLARS_FEATURE =
            FEATURES.register("salt_pillars_feature", () -> new SaltPillarsFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> BEDROCK_CHUTE_FEATURE =
            FEATURES.register("bedrock_chute_feature", () -> new BedrockChuteFeature(NoneFeatureConfiguration.CODEC));
    public static final Supplier<Feature<NoneFeatureConfiguration>> BEDROCK_PIPELINE_FEATURE =
            FEATURES.register("bedrock_pipeline_feature", () -> new BedrockPipelineFeature(NoneFeatureConfiguration.CODEC));

}
