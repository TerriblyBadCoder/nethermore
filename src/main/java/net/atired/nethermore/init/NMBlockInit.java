package net.atired.nethermore.init;

import net.atired.nethermore.Nethermore;
import net.atired.nethermore.blocks.*;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class NMBlockInit {

    public static final DeferredRegister.Blocks
            BLOCKS = DeferredRegister.createBlocks(Nethermore.MODID);
    public static final DeferredBlock<Block> BILE_GROWTH = registerBlock("bile_growth",
            () -> new GrowthBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_YELLOW)));
    public static final DeferredBlock<Block> YELLOWED_BILESTONE = registerBlock("yellowed_bilestone",
            () -> new SoulSandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_YELLOW)));
    public static final DeferredBlock<Block> BILESTONE = registerBlock("bilestone",
            () -> new SoulSandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final DeferredBlock<Block> BILE_BRICKS = registerBlock("bile_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final DeferredBlock<Block> WARBLE = registerBlock("warble",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.TERRACOTTA_WHITE)));
    public static final DeferredBlock<Block> IRIDESCENT_SAND = registerBlock("iridescent_sand",
            () -> new IridescentSandBlock(new ColorRGBA(0xbacecaFF),BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> IRIDESCENT_WEED = registerBlock("iridescent_weed",
            () -> new GrowthBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> CHISELED_BEDROCK = registerBlock("chiseled_bedrock",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)));
    public static final DeferredBlock<Block> BEDROCK_TILES = registerBlock("bedrock_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)));
    public static final DeferredBlock<Block> CHISELED_BEDROCK_LAMP = registerBlock("chiseled_bedrock_lamp",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).lightLevel((state) -> {
                return 15;
            })));
    public static final DeferredBlock<Block> CABLE = registerBlock("cable",
            () -> new CableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SCAFFOLDING)));
    public static final DeferredBlock<Block> SMOKED_SALT_BLOCK = registerBlock("smoked_salt_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT).mapColor(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<Block> SALT_BLOCK = registerBlock("salt_block",
            () -> new WetSaltBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT).mapColor(MapColor.COLOR_PINK)));
    public static final DeferredBlock<Block> CHISELED_SMOKED_SALT_BLOCK = registerBlock("chiseled_smoked_salt_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT).mapColor(MapColor.COLOR_ORANGE)));
    public static final BooleanProperty FRUITING = BooleanProperty.create("fruiting");
    public static final DeferredBlock<Block> CREEPING_IV = registerBlock((String)"creeping_iv",  ()->new CreepingIvBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WEEPING_VINES).mapColor(MapColor.NETHER).randomTicks().noCollission().instabreak().pushReaction(PushReaction.DESTROY).lightLevel((state) -> {
        return state.hasProperty(FRUITING)?(state.getValue(FRUITING)?15:0):0;
    })));

    public static final DeferredBlock<Block> CREEPING_IV_PLANT = registerBlock((String)"creeping_iv_plant", ()->new CreepingIvPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WEEPING_VINES_PLANT).mapColor(MapColor.NETHER).noCollission().instabreak().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> TOPPED_BILESTONE = registerBlock("topped_bilestone",
            () -> new SoulSandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_RED)));
    public static final DeferredBlock<Block> BLUE_ASH_SHINGLES = registerBlock("blue_ash_shingles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL).mapColor(MapColor.TERRACOTTA_WHITE)));
    public static final DeferredBlock<Block> BIG_BLUE_ASH_SHINGLES = registerBlock("big_blue_ash_shingles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL).mapColor(MapColor.TERRACOTTA_WHITE)));

    public static final DeferredBlock<Block> ECT = registerBlock("ect",
            () -> new ECTBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TNT).mapColor(MapColor.COLOR_LIGHT_BLUE)));
    public static final DeferredBlock<Block> SOUL_LINING_BLOCK = registerBlock("soul_lining",
            () -> new SoulLiningBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).isValidSpawn((a,b,c,d)->{return false;}).lightLevel((p_50872_) -> {
                return 13;
            }).mapColor(MapColor.COLOR_LIGHT_BLUE).sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> SOUL_CRYSTAL_BLOCK = registerBlock("soul_crystal",
            () -> new SoulLiningBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).isValidSpawn((a,b,c,d)->{return false;}).lightLevel((p_50872_) -> {
                return 13;
            }).mapColor(MapColor.COLOR_LIGHT_BLUE).sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> BLUE_ASH = registerBlock("blue_ash",
            () -> new BlueAshLayerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL).requiresCorrectToolForDrops().mapColor(MapColor.SNOW)));
    public static final DeferredBlock<Block> TRASH_BAG = registerBlock("trash_bag",
            () -> new TrashBagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DRIED_KELP_BLOCK).sound(SoundType.SCULK_SENSOR).instabreak().mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> GARBAGE_HEAP = registerBlock("garbage_heap",
            () -> new GarbageHeapBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DRIED_KELP_BLOCK).sound(SoundType.SCULK_SENSOR).friction(0.9f).instabreak().mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> INFLAMED_EYE = registerBlock("inflamed_eye",
            () -> new InflamedEyeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_RED).lightLevel((p_50872_) -> {
                return p_50872_.getValue(InflamedEyeBlock.COVERED)?0:15;
            }).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final DeferredBlock<Block> BLUE_ASH_BLOCK = registerBlock("blue_ash_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL).requiresCorrectToolForDrops().mapColor(MapColor.SNOW)));
    public static final DeferredBlock<Block> BLUE_SLAG_BLOCK = registerBlock("blue_slag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL).requiresCorrectToolForDrops().mapColor(MapColor.SNOW)));
    public static final DeferredBlock<Block> HEXATED_BLOCK = registerBlock("hexated_block",
            () -> new HexatedBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).mapColor(MapColor.COLOR_GREEN).lightLevel((a)->{return 11;})));
    public static final DeferredBlock<Block> HEXATED_BASALT = registerBlock("hexated_basalt",
            () -> new HexatedBasaltBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT).mapColor(MapColor.COLOR_GREEN).lightLevel((a)->
            {return a.getValue(HexatedBasaltBlock.AMOUNT)*3+4;})));

    public static final DeferredBlock<Block> TUMOR_BLOCK = registerBlock("tumor_block",
            () -> new TumorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).mapColor(MapColor.TERRACOTTA_CYAN).sound(SoundType.HONEY_BLOCK)));
    public static final DeferredBlock<Block> EYE_TUMOR_BLOCK = registerBlock("eye_tumor_block",
            () -> new TumorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).mapColor(MapColor.TERRACOTTA_CYAN).sound(SoundType.MOSS)));
    public static final DeferredBlock<Block> FUSED_TAR_BLOCK = registerBlock("fused_tar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_BLACK).sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> BIG_IRON_RAFTER = registerBlock("big_iron_rafter",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GRAY)));
    public static final DeferredBlock<Block> IRON_RAFTER = registerBlock("iron_rafter",
            () -> new IronRafterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GRAY).noOcclusion()));
    public static final DeferredBlock<Block> SYRINGE = registerBlock("syringe",
            () -> new SyringeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GRAY).lightLevel((p_50872_) -> {
                return 15;
            }).noOcclusion(),true));
    public static final DeferredBlock<Block> EMPTY_SYRINGE = registerBlock("empty_syringe",
            () -> new SyringeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_GRAY).lightLevel((p_50872_) -> {
                return 7;
            }).noOcclusion(),false));
    public static final DeferredBlock<Block> INFUSING_STAND = registerBlock("infusing_stand",
            () -> new InfusingStandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BREWING_STAND).mapColor(MapColor.COLOR_GRAY).noOcclusion()));
    public static final DeferredBlock<Block> SOFT_TAR_BLOCK = registerBlock("soft_tar",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).randomTicks().strength(0.5F).mapColor(MapColor.COLOR_BLACK).sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> SILL_SHROOM_BLOCK = registerBlock("sill_shroom",
            () -> new SillShroomBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_MUSHROOM_BLOCK).randomTicks().strength(0.5F).mapColor(MapColor.TERRACOTTA_PURPLE)));
    public static final DeferredBlock<Block> SILL_SHROOM_INNER_BLOCK = registerBlock("sill_shroom_inner",
            () -> new SillShroomBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_MUSHROOM_BLOCK).randomTicks().strength(0.5F).mapColor(MapColor.TERRACOTTA_WHITE)));
    public static final DeferredBlock<Block> CORKBORED_BLOCK = registerBlock("corkbored",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.SNARE).strength(1.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> PIN = registerBlock("pin",
            () -> new PinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.COLOR_RED).noOcclusion()));
    public static final DeferredBlock<BannerPinBlock> BANNER_PIN = registerBlock("banner_pin",
            () -> new BannerPinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.COLOR_YELLOW).noOcclusion()));
    public static final DeferredBlock<Block> COLD_FUSED_TAR_BLOCK = registerBlock("cold_fused_tar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_BLACK).sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> MORGUE_CABINET_BLOCK = registerBlock("morgue_cabinet",
            () -> new MorgueCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).mapColor(MapColor.COLOR_BLACK).sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> FAT_TUMOR_BLOCK = registerBlock("fat_tumor_block",
            () -> new TumorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).mapColor(MapColor.GLOW_LICHEN).sound(SoundType.HONEY_BLOCK).lightLevel((p_50872_) -> {
                return 9;
            })));
    public static final DeferredBlock<Block> MAW_TUMOR_BLOCK = registerBlock("maw_tumor_block",
            () -> new MawTumorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK).mapColor(MapColor.TERRACOTTA_WHITE).strength(0.6F)));
    public static final DeferredBlock<LiquidBlock> TAR = registerBlockNoItem("tar",()-> new TarBlock(NMFluidInit.TAR_FLUID_SOURCE.get(),BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).lightLevel((a)->{return 3;}).mapColor(MapColor.TERRACOTTA_BLACK)));
    public static final DeferredBlock<Block> WHISPERING_THORN_BLOCK = registerBlock("whispering_thorn",
            () -> new WhisperingThornBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_STEM).randomTicks().mapColor(MapColor.COLOR_PURPLE)));
    public static final DeferredBlock<Block> SLIVERS_BLOCK = registerBlock("slivers",
            () -> new SliversBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_PETALS).mapColor(MapColor.COLOR_PURPLE)));

    public static final DeferredBlock<Block> WHISPERING_PLANKS = registerBlock("whispering_planks",
            () -> new WhisperingBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> WHISPERING_SLAB = registerBlock("whispering_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_SLAB).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> WHISPERING_STAIRS = registerBlock("whispering_stairs",
            () -> new StairBlock(WHISPERING_PLANKS.get().defaultBlockState(),BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_STAIRS).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> WHISPERING_FENCE = registerBlock("whispering_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_FENCE).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> WHISPERING_TRAPDOOR = registerBlock("whispering_trapdoor",
            () -> new TrapDoorBlock(new BlockSetType("whispering"),BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_TRAPDOOR).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> WHISPERING_DOOR = registerBlock("whispering_door",
            () -> new DoorBlock(new BlockSetType("whispering"),BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_DOOR).mapColor(MapColor.COLOR_GREEN)));
    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name,block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    public static <T extends Block> DeferredBlock<T> registerBlockNoItem(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name,block);
        return toReturn;
    }
    private static <T extends Block> DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block)
    {
        return NMItemInit.ITEMS.register(name, () -> new BlockItem(block.get(),new Item.Properties()));
    }
}
