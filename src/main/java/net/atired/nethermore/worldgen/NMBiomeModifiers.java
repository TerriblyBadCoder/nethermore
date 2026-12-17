package net.atired.nethermore.worldgen;

import net.atired.nethermore.Nethermore;
import net.atired.nethermore.init.NMBiomeInit;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.BasaltPillarFeature;
import net.minecraft.world.level.levelgen.feature.GeodeFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class NMBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_TUMOR = registerKey("add_tumor");
    public static final ResourceKey<BiomeModifier> ADD_SMALL_TUMOR = registerKey("add_small_tumor");
    public static final ResourceKey<BiomeModifier> ADD_TUMOR_PILLAR = registerKey("add_tumor_pillar");
    public static final ResourceKey<BiomeModifier> ADD_BASALT_LINES = registerKey("add_basalt_lines");
    public static final ResourceKey<BiomeModifier> ADD_CRIMSON_BUMP = registerKey("add_crimson_bump");
    public static final ResourceKey<BiomeModifier> ADD_WHISPERING_THORN = registerKey("add_whispering_thorn");
    public static final ResourceKey<BiomeModifier> ADD_SOUL_BUMP = registerKey("add_soul_bump");
    public static final ResourceKey<BiomeModifier> ADD_SHATTER = registerKey("add_shatter");
    public static final ResourceKey<BiomeModifier> ADD_BRICK_ROAD = registerKey("add_brick_road");
    public static final ResourceKey<BiomeModifier> ADD_SLAG = registerKey("add_slag");
    public static final ResourceKey<BiomeModifier> ADD_BILESTONE = registerKey("add_bilestone");
    public static final ResourceKey<BiomeModifier> ADD_IRON_RAFTERS = registerKey("add_iron_rafters");
    public static final ResourceKey<BiomeModifier> ADD_SC_MR = registerKey("add_sc_mr");
    public static final ResourceKey<BiomeModifier> ADD_SILL_SHROOM = registerKey("add_sill_shroom");
    public static final ResourceKey<BiomeModifier> ADD_CREEPING_IVY = registerKey("add_creeping_ivy");
    public static final ResourceKey<BiomeModifier> ADD_CORKBORED = registerKey("add_corkbored");
    public static final ResourceKey<BiomeModifier> ADD_OUTCROP = registerKey("add_outcrop");
    public static final ResourceKey<BiomeModifier> ADD_SALT = registerKey("add_salt");
    public static final ResourceKey<BiomeModifier> ADD_WS = registerKey("add_ws");
    public static final ResourceKey<BiomeModifier> ADD_SALT_PILLARS = registerKey("add_salt_pillars");
    public static final ResourceKey<BiomeModifier> ADD_BEDROCK_CHUTE = registerKey("add_bedrock_chute");
    public static final ResourceKey<BiomeModifier> ADD_BEDROCK_PIPELINE = registerKey("add_bedrock_pipeline");


    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<PlacedFeature>placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        context.register(ADD_TUMOR, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.TUMOR_PK)),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES));
        context.register(ADD_SMALL_TUMOR, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SMALL_TUMOR_PK)),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES));
        context.register(ADD_BASALT_LINES, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.BASALT_LINES_PK)),
                GenerationStep.Decoration.LAKES));
        context.register(ADD_TUMOR_PILLAR, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.TUMOR_PILLAR_PK)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS));
        context.register(ADD_CRIMSON_BUMP, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.CRIMSON_BUMP_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_WHISPERING_THORN, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.CRIMSON_FOREST)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.WHISPERING_THORN_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_SOUL_BUMP, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SOUL_BUMP_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_SHATTER, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SHATTER_PK)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION));
        context.register(ADD_BRICK_ROAD, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.BRICK_ROAD_PK)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION));
        context.register(ADD_SLAG, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SLAG_PK)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION));
        context.register(ADD_BILESTONE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.BILESTONE_PK)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION));
        context.register(ADD_IRON_RAFTERS, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.IRON_RAFTERS_PK)),
                GenerationStep.Decoration.TOP_LAYER_MODIFICATION));
        context.register(ADD_SC_MR, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SC_MR_PK)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION));
        context.register(ADD_SILL_SHROOM, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SILL_SHROOM_PK)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_CREEPING_IVY, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SCRAMBLED_PITS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.CREEPING_IVY_PK)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_CORKBORED, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.CORKBORED_PK)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_OUTCROP, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.HAUNTED_CRAGS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.OUTCROP_PK)),
                GenerationStep.Decoration.TOP_LAYER_MODIFICATION));
        context.register(ADD_SALT, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.NETHER_WASTES)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SALT_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_WS, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SALT_FLATS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.WARBLE_STREAK_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_SALT_PILLARS, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SALT_FLATS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.SALT_PILLARS_PK)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
        context.register(ADD_BEDROCK_CHUTE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SALT_FLATS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.BEDROCK_CHUTE_PK)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_BEDROCK_PIPELINE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(NMBiomeInit.SALT_FLATS)),
                HolderSet.direct(placedFeatures.getOrThrow(NMPlacedFeatures.BEDROCK_PIPELINE_PK)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Nethermore.getId(name));
    }
}
