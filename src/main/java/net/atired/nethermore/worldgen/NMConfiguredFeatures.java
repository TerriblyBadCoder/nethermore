package net.atired.nethermore.worldgen;
import net.atired.nethermore.Nethermore;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

public class NMConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> TUMOR_KEY = registerKey("tumor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_TUMOR_KEY = registerKey("small_tumor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUMOR_PILLAR_KEY = registerKey("tumor_pillar");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BASALT_LINES_KEY = registerKey("basalt_lines");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_BUMP_KEY = registerKey("crimson_bump");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHISPERING_THORN_KEY = registerKey("whispering_thorn");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SOUL_BUMP_KEY = registerKey("soul_bump");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHATTER_KEY = registerKey("shatter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRICK_ROAD_KEY = registerKey("brick_road");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SLAG_KEY = registerKey("slag");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BILESTONE_KEY = registerKey("bilestone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRON_RAFTERS_KEY = registerKey("iron_rafters");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SC_MR_KEY = registerKey("sc_mr");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SILL_SHROOM_KEY = registerKey("sill_shroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CREEPING_IVY_KEY = registerKey("creeping_ivy");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CORKBORED_KEY = registerKey("corkbored");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OUTCROP_KEY = registerKey("outcrop");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_KEY = registerKey("salt");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WS_KEY = registerKey("ws");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_PILLARS_KEY = registerKey("salt_pillars");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BEDROCK_CHUTE_KEY = registerKey("bedrock_chute");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BEDROCK_PIPELINE_KEY = registerKey("bedrock_pipeline");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        register(context, TUMOR_KEY,NMFeatures.TUMOR_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SMALL_TUMOR_KEY,NMFeatures.SMALL_TUMOR_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, TUMOR_PILLAR_KEY,NMFeatures.TUMOR_PILLAR_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, BASALT_LINES_KEY,NMFeatures.BASALT_LINES_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, CRIMSON_BUMP_KEY,NMFeatures.CRIMSON_BUMP_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, WHISPERING_THORN_KEY,NMFeatures.WHISPERING_THORN_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SOUL_BUMP_KEY,NMFeatures.SOUL_BUMP_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SHATTER_KEY,NMFeatures.SHATTER_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, BRICK_ROAD_KEY,NMFeatures.BRICK_ROAD_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SLAG_KEY,NMFeatures.SLAG_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, BILESTONE_KEY,NMFeatures.BILESTONE_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, IRON_RAFTERS_KEY,NMFeatures.IRON_RAFTERS_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SC_MR_KEY,NMFeatures.SC_MR_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SILL_SHROOM_KEY,NMFeatures.SILL_SHROOM_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, CREEPING_IVY_KEY,NMFeatures.CREEPING_IVY_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, CORKBORED_KEY,NMFeatures.CORKBORED_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, OUTCROP_KEY,NMFeatures.OUTCROP_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SALT_KEY,NMFeatures.SALT_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, WS_KEY,NMFeatures.WS_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, SALT_PILLARS_KEY,NMFeatures.SALT_PILLARS_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, BEDROCK_CHUTE_KEY,NMFeatures.BEDROCK_CHUTE_FEATURE.get(), new NoneFeatureConfiguration());
        register(context, BEDROCK_PIPELINE_KEY,NMFeatures.BEDROCK_PIPELINE_FEATURE.get(), new NoneFeatureConfiguration());


    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE,  Nethermore.getId(name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
