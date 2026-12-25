package net.spicyillsoup.netherextension.block;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.block.sign.BlueprintCeilingHangingSignBlock;
import com.teamabnormals.blueprint.common.block.sign.BlueprintStandingSignBlock;
import com.teamabnormals.blueprint.common.block.sign.BlueprintWallHangingSignBlock;
import com.teamabnormals.blueprint.common.block.sign.BlueprintWallSignBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchSlabBlock;
import com.teamabnormals.blueprint.common.block.thatch.ThatchStairBlock;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.custom.*;
import net.spicyillsoup.netherextension.block.heat.HeatableBarsBlock;
import net.spicyillsoup.netherextension.block.heat.HeatableBlock;
import net.spicyillsoup.netherextension.block.heat.HeatedBarsBlock;
import net.spicyillsoup.netherextension.block.heat.HeatedBlock;
import net.spicyillsoup.netherextension.client.WorldChestItemRenderer;
import net.spicyillsoup.netherextension.item.NEItems;
import net.spicyillsoup.netherextension.worldgen.EvolFungusGrower;

import java.util.List;

public class NEBlocks
{
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, NetherExtension.MOD_ID);
    private static final BlockSubRegistryHelper HELPER =
            new BlockSubRegistryHelper(NetherExtension.REGISTRY_HELPER, NEItems.ITEMS, BLOCKS);

    public static final RegistryObject<Block> BLACK_ASH_BLOCK = HELPER.createBlock("black_ash_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SAND)));

    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS = HELPER.createBlock("ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_ASHEN_NETHER_BRICKS = HELPER.createBlock("chiseled_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_ASHEN_NETHER_BRICKS = HELPER.createBlock("cracked_ashen_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_STAIRS = HELPER.createBlock("ashen_nether_bricks_stairs",
            () -> new StairBlock(()-> NEBlocks.ASHEN_NETHER_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_SLAB = HELPER.createBlock("ashen_nether_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_WALL = HELPER.createBlock("ashen_nether_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_FENCE = HELPER.createBlock("ashen_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> ASHEN_NETHER_BRICKS_FENCE_GATE = HELPER.createBlock("ashen_nether_bricks_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));


    public static final RegistryObject<Block> CHISELED_CRIMSON_NETHER_BRICKS = HELPER.createBlock("chiseled_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_CRIMSON_NETHER_BRICKS = HELPER.createBlock("cracked_crimson_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRIMSON_NETHER_BRICKS_FENCE = HELPER.createBlock("crimson_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRIMSON_NETHER_BRICKS_FENCE_GATE = HELPER.createBlock("crimson_nether_bricks_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));

    public static final RegistryObject<Block> WARPED_NETHER_BRICKS = HELPER.createBlock("warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_WARPED_NETHER_BRICKS = HELPER.createBlock("chiseled_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_WARPED_NETHER_BRICKS = HELPER.createBlock("cracked_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_STAIRS = HELPER.createBlock("warped_nether_bricks_stairs",
            () -> new StairBlock(()-> NEBlocks.WARPED_NETHER_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_SLAB = HELPER.createBlock("warped_nether_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_WALL = HELPER.createBlock("warped_nether_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_FENCE = HELPER.createBlock("warped_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> WARPED_NETHER_BRICKS_FENCE_GATE = HELPER.createBlock("warped_nether_bricks_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));

    public static final RegistryObject<Block> BOOMSTONE = HELPER.createBlock("boomstone",
            () -> new Boomstone(BlockBehaviour.Properties.copy(Blocks.STONE)));

    public static final RegistryObject<Block> POLISHED_NETHERRACK = HELPER.createBlock("polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_STAIRS = HELPER.createBlock("polished_netherrack_stairs",
            () -> new StairBlock(()-> NEBlocks.POLISHED_NETHERRACK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_SLAB = HELPER.createBlock("polished_netherrack_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_NETHERRACK_WALL = HELPER.createBlock("polished_netherrack_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> CHISELED_POLISHED_NETHERRACK = HELPER.createBlock("chiseled_polished_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> NETHER_BRICKS_FENCE_GATE = HELPER.createBlock("nether_bricks_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));

    public static final RegistryObject<Block> CHISELED_GLOWSTONE = HELPER.createBlock("chiseled_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));
    public static final RegistryObject<Block> POLISHED_GLOWSTONE = HELPER.createBlock("polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));
    public static final RegistryObject<Block> CHISELED_POLISHED_GLOWSTONE = HELPER.createBlock("chiseled_polished_glowstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)));

    public static final RegistryObject<Block> TWISTED_SHROOMLIGHT = HELPER.createBlock("twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 7)));
    public static final RegistryObject<Block> HOLLOW_TWISTED_SHROOMLIGHT = HELPER.createBlock("hollow_twisted_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 3)));
    public static final RegistryObject<Block> HOLLOW_SHROOMLIGHT = HELPER.createBlock("hollow_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT).lightLevel(state -> 5)));

    public static final RegistryObject<Block> SHROOMFRUIT_CRATE = HELPER.createBlock("shroomfruit_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_PLANKS).lightLevel(state -> 5)));
    public static final RegistryObject<Block> SHROOMSTEM = HELPER.createBlock("shroomstem",
            () -> new ShroomstemBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).lightLevel(state -> 15)));
    public static final RegistryObject<Block> TWISTED_SHROOMFRUIT_CRATE = HELPER.createBlock("twisted_shroomfruit_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_PLANKS).lightLevel(state -> 5)));
    public static final RegistryObject<Block> TWISTED_SHROOMSTEM = HELPER.createBlock("twisted_shroomstem",
            () -> new ShroomstemBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).lightLevel(state -> 7)));

    public static final RegistryObject<Block> SHROOMLAMP = HELPER.createBlock("shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP)));
    public static final RegistryObject<Block> TWISTED_SHROOMLAMP = HELPER.createBlock("twisted_shroomlamp",
            () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP).lightLevel(state ->10)));

    public static final RegistryObject<Block> IGNITE_ORE = HELPER.createBlock("ignite_ore",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_QUARTZ_ORE)));

    public static final RegistryObject<Block> RAW_IGNITE = HELPER.createBlock("raw_ignite",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS).destroyTime(10.0F), NEBlocks.HEATED_RAW_IGNITE));
    public static final RegistryObject<Block> IGNITE_BLOCK = HELPER.createBlock("ignite_block",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), NEBlocks.HEATED_IGNITE_BLOCK));
    public static final RegistryObject<Block> IGNITE_PILLAR = HELPER.createBlock("ignite_pillar",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), NEBlocks.HEATED_IGNITE_PILLAR));
    public static final RegistryObject<Block> IGNITE_TILES = HELPER.createBlock("ignite_tiles",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), NEBlocks.HEATED_IGNITE_TILES));
    public static final RegistryObject<Block> CHISELED_IGNITE_TILES = HELPER.createBlock("chiseled_ignite_tiles",
            () -> new HeatableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F), NEBlocks.HEATED_CHISELED_IGNITE_TILES));
    public static final RegistryObject<Block> IGNITE_BARS = HELPER.createBlock("ignite_bars",
            () -> new HeatableBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.NETHERITE_BLOCK)
                    .destroyTime(10.0F), NEBlocks.HEATED_IGNITE_BARS));

    public static final RegistryObject<Block> HEATED_RAW_IGNITE = HELPER.createBlock("heated_raw_ignite",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS).destroyTime(10.0F).lightLevel(state->3), NEBlocks.RAW_IGNITE));
    public static final RegistryObject<Block> HEATED_IGNITE_BLOCK = HELPER.createBlock("heated_ignite_block",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), NEBlocks.IGNITE_BLOCK));
    public static final RegistryObject<Block> HEATED_IGNITE_PILLAR = HELPER.createBlock("heated_ignite_pillar",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), NEBlocks.IGNITE_PILLAR));
    public static final RegistryObject<Block> HEATED_IGNITE_TILES = HELPER.createBlock("heated_ignite_tiles",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), NEBlocks.IGNITE_TILES));
    public static final RegistryObject<Block> HEATED_CHISELED_IGNITE_TILES = HELPER.createBlock("heated_chiseled_ignite_tiles",
            () -> new HeatedBlock(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).destroyTime(10.0F).lightLevel(state->3), NEBlocks.CHISELED_IGNITE_TILES));
    public static final RegistryObject<Block> HEATED_IGNITE_BARS = HELPER.createBlock("heated_ignite_bars",
            () -> new HeatedBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.NETHERITE_BLOCK)
                    .destroyTime(10.0F).lightLevel(state->3), NEBlocks.IGNITE_BARS));

    public static final RegistryObject<Block> GLOWING_OBSIDIAN = HELPER.createBlock("glowing_obsidian",
            () -> new GlowingObsidian(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).lightLevel(state -> 5)));

    private static BlockBehaviour.Properties charred(Block netherBase) {
        return BlockBehaviour.Properties.copy(netherBase).mapColor(MapColor.WOOD).sound(SoundType.WOOD);
    }
    private static BlockBehaviour.Properties evol(Block netherBase) {
        return BlockBehaviour.Properties.copy(netherBase).mapColor(MapColor.WOOD).sound(SoundType.NETHER_WOOD);
    }
    private static Item.Properties fireproof() {
        return new Item.Properties().fireResistant();
    }

    public static final RegistryObject<Block> CHARRED_PLANKS = HELPER.createBlock("charred_planks",
            () -> new Block(charred(Blocks.CRIMSON_PLANKS)), fireproof());
    public static final RegistryObject<Block> CHARRED_STAIRS = HELPER.createBlock("charred_stairs",
            () -> new StairBlock(() -> NEBlocks.CHARRED_PLANKS.get().defaultBlockState(),
                    charred(Blocks.CRIMSON_STAIRS)), fireproof());
    public static final RegistryObject<Block> CHARRED_SLAB = HELPER.createBlock("charred_slab",
            () -> new SlabBlock(charred(Blocks.CRIMSON_SLAB)), fireproof());
    public static final RegistryObject<Block> CHARRED_FENCE = HELPER.createBlock("charred_fence",
            () -> new FenceBlock(charred(Blocks.CRIMSON_FENCE)), fireproof());
    public static final RegistryObject<Block> CHARRED_FENCE_GATE = HELPER.createBlock("charred_fence_gate",
            () -> new FenceGateBlock(charred(Blocks.CRIMSON_FENCE_GATE),
                    SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE), fireproof());
    public static final RegistryObject<Block> CHARRED_PRESSURE_PLATE = HELPER.createBlock("charred_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    charred(Blocks.CRIMSON_PRESSURE_PLATE), BlockSetType.OAK), fireproof());
    public static final RegistryObject<Block> CHARRED_BUTTON = HELPER.createBlock("charred_button",
            () -> new ButtonBlock(charred(Blocks.CRIMSON_BUTTON), BlockSetType.OAK, 10, true), fireproof());
    public static final RegistryObject<Block> CHARRED_DOOR = HELPER.createBlockWithItem("charred_door",
            () -> new DoorBlock(charred(Blocks.CRIMSON_DOOR), BlockSetType.OAK),
            () -> new DoubleHighBlockItem(NEBlocks.CHARRED_DOOR.get(), fireproof()));
    public static final RegistryObject<Block> CHARRED_TRAPDOOR = HELPER.createBlock("charred_trapdoor",
            () -> new TrapDoorBlock(charred(Blocks.CRIMSON_TRAPDOOR), BlockSetType.OAK), fireproof());

    public static final RegistryObject<Block> EVOL_WART_BLOCK = HELPER.createBlock("evol_wart_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> EVOL_NYLIUM = HELPER.createBlock("evol_nylium",
            () -> new EvolNyliumBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));

    public static final RegistryObject<Block> INDIGO_SHROOMLIGHT = HELPER.createBlock("indigo_shroomlight",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SHROOMLIGHT)));
    public static final RegistryObject<Block> INDIGO_SHROOMSTEM = HELPER.createBlock("indigo_shroomstem",
            () -> new ShroomstemBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).lightLevel(state -> 7)));

    public static final RegistryObject<Block> EVOL_STEM = HELPER.createBlock("evol_stem",
            () -> new RotatedPillarBlock(evol(Blocks.CRIMSON_STEM)), fireproof());
    public static final RegistryObject<Block> EVOL_HYPHAE = HELPER.createBlock("evol_hyphae",
            () -> new RotatedPillarBlock(evol(Blocks.CRIMSON_HYPHAE)), fireproof());
    public static final RegistryObject<Block> STRIPPED_EVOL_STEM = HELPER.createBlock("stripped_evol_stem",
            () -> new RotatedPillarBlock(evol(Blocks.STRIPPED_CRIMSON_STEM)), fireproof());
    public static final RegistryObject<Block> STRIPPED_EVOL_HYPHAE = HELPER.createBlock("stripped_evol_hyphae",
            () -> new RotatedPillarBlock(evol(Blocks.STRIPPED_CRIMSON_HYPHAE)), fireproof());

    public static final RegistryObject<Block> EVOL_PLANKS = HELPER.createBlock("evol_planks",
            () -> new Block(evol(Blocks.CRIMSON_PLANKS)), fireproof());
    public static final RegistryObject<Block> EVOL_STAIRS = HELPER.createBlock("evol_stairs",
            () -> new StairBlock(() -> NEBlocks.EVOL_PLANKS.get().defaultBlockState(),
                    evol(Blocks.CRIMSON_STAIRS)), fireproof());
    public static final RegistryObject<Block> EVOL_SLAB = HELPER.createBlock("evol_slab",
            () -> new SlabBlock(evol(Blocks.CRIMSON_SLAB)), fireproof());
    public static final RegistryObject<Block> EVOL_FENCE = HELPER.createBlock("evol_fence",
            () -> new FenceBlock(evol(Blocks.CRIMSON_FENCE)), fireproof());
    public static final RegistryObject<Block> EVOL_FENCE_GATE = HELPER.createBlock("evol_fence_gate",
            () -> new FenceGateBlock(evol(Blocks.CRIMSON_FENCE_GATE),
                    SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE), fireproof());
    public static final RegistryObject<Block> EVOL_PRESSURE_PLATE = HELPER.createBlock("evol_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    evol(Blocks.CRIMSON_PRESSURE_PLATE), BlockSetType.CRIMSON), fireproof());
    public static final RegistryObject<Block> EVOL_BUTTON = HELPER.createBlock("evol_button",
            () -> new ButtonBlock(evol(Blocks.CRIMSON_BUTTON), BlockSetType.CRIMSON, 10, true), fireproof());
    public static final RegistryObject<Block> EVOL_DOOR = HELPER.createBlockWithItem("evol_door",
            () -> new DoorBlock(evol(Blocks.CRIMSON_DOOR), BlockSetType.CRIMSON),
            () -> new DoubleHighBlockItem(NEBlocks.EVOL_DOOR.get(), fireproof()));
    public static final RegistryObject<Block> EVOL_TRAPDOOR = HELPER.createBlock("evol_trapdoor",
            () -> new TrapDoorBlock(evol(Blocks.CRIMSON_TRAPDOOR), BlockSetType.CRIMSON), fireproof());

    public static final WoodType CHARRED = WoodType.register(
            new WoodType(new ResourceLocation(NetherExtension.MOD_ID, "charred").toString(), BlockSetType.OAK));
    public static final WoodType EVOL = WoodType.register(
            new WoodType(new ResourceLocation(NetherExtension.MOD_ID, "evol").toString(), BlockSetType.CRIMSON));

    public static final Pair<RegistryObject<BlueprintStandingSignBlock>, RegistryObject<BlueprintWallSignBlock>> CHARRED_SIGN =
            HELPER.createSignBlock("charred", CHARRED, BlockBehaviour.Properties.copy(Blocks.OAK_SIGN));
    public static final Pair<RegistryObject<BlueprintCeilingHangingSignBlock>, RegistryObject<BlueprintWallHangingSignBlock>> CHARRED_HANGING_SIGN =
            HELPER.createHangingSignBlock("charred", CHARRED, charred(Blocks.CRIMSON_HANGING_SIGN));

    public static final Pair<RegistryObject<BlueprintStandingSignBlock>, RegistryObject<BlueprintWallSignBlock>> EVOL_SIGN =
            HELPER.createSignBlock("evol", EVOL, BlockBehaviour.Properties.copy(Blocks.OAK_SIGN));
    public static final Pair<RegistryObject<BlueprintCeilingHangingSignBlock>, RegistryObject<BlueprintWallHangingSignBlock>> EVOL_HANGING_SIGN =
            HELPER.createHangingSignBlock("evol", EVOL, charred(Blocks.CRIMSON_HANGING_SIGN));

    public static final RegistryObject<Block> WITHER_BONE_BLOCK = HELPER.createBlock("wither_bone_block",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.BONE_BLOCK)));

    public static final RegistryObject<Block> CRIMSON_NYLIUM_PATH = HELPER.createBlock("crimson_nylium_path",
            () -> new NyliumPath(BlockBehaviour.Properties.copy(Blocks.DIRT_PATH)
                    .mapColor(MapColor.CRIMSON_NYLIUM).sound(SoundType.NYLIUM)
                    .strength(0.4F).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WARPED_NYLIUM_PATH = HELPER.createBlock("warped_nylium_path",
            () -> new NyliumPath(BlockBehaviour.Properties.copy(Blocks.DIRT_PATH)
                    .mapColor(MapColor.WARPED_NYLIUM).sound(SoundType.NYLIUM)
                    .strength(0.4F).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WORLD_CHEST = HELPER.createBlockWithBEWLR("world_chest",
            () -> new WorldChestBlock(BlockBehaviour.Properties.copy(Blocks.ENDER_CHEST)),
            () -> WorldChestItemRenderer::lazy);

    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH = HELPER.createBlock("crimson_root_thatch",
            () -> new ThatchBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH_SLAB = HELPER.createBlock("crimson_root_thatch_slab",
            () -> new ThatchSlabBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> CRIMSON_ROOT_THATCH_STAIRS = HELPER.createBlock("crimson_root_thatch_stairs",
            () -> new ThatchStairBlock(NEBlocks.CRIMSON_ROOT_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));

    public static final RegistryObject<Block> WARPED_ROOT_THATCH = HELPER.createBlock("warped_root_thatch",
            () -> new ThatchBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> WARPED_ROOT_THATCH_SLAB = HELPER.createBlock("warped_root_thatch_slab",
            () -> new ThatchSlabBlock(BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));
    public static final RegistryObject<Block> WARPED_ROOT_THATCH_STAIRS = HELPER.createBlock("warped_root_thatch_stairs",
            () -> new ThatchStairBlock(NEBlocks.WARPED_ROOT_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK)));

    public static final RegistryObject<Block> BASALT_FUMAROLE = HELPER.createBlock("basalt_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.BASALT)));
    public static final RegistryObject<Block> BLACKSTONE_FUMAROLE = HELPER.createBlock("blackstone_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.BLACKSTONE)));
    public static final RegistryObject<Block> NETHERRACK_FUMAROLE = HELPER.createBlock("netherrack_fumarole",
            () -> new FumaroleBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> WARPED_WART_SACK = HELPER.createBlock("warped_wart_sack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WARPED_WART_BLOCK)));
    public static final RegistryObject<Block> WARPED_WART = HELPER.createBlockNoItem("warped_wart",
            () -> new HangingWartBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_WART)
                    .noCollission().noOcclusion().randomTicks()));

    public static final RegistryObject<Block> COBALT_NYLIUM = HELPER.createBlock("cobalt_nylium",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACKSTONE)));
    public static final RegistryObject<Block> COBALT_OBSIDIAN = HELPER.createBlock("cobalt_obsidian",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRYING_OBSIDIAN)));
    public static final RegistryObject<Block> COBALT_WART = HELPER.createBlock("cobalt_wart",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_WART_BLOCK)));

    public static final RegistryObject<Block> FLESH = HELPER.createBlock("flesh",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK).sound(SoundType.SLIME_BLOCK)));

    public static final RegistryObject<Block> ELDER_NYLIUM = HELPER.createBlock("elder_nylium",
            () -> new NENyliumBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM), List.of(NENyliumBlock.Growth.of("elder_forest_vegetation_bonemeal", 1))));

    public static final RegistryObject<Block> GLISTERING_NYLIUM = HELPER.createBlock("glistering_nylium",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));
    public static final RegistryObject<Block> GLISTERING_WART = HELPER.createBlock("glistering_wart",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_WART_BLOCK)));

    public static final RegistryObject<Block> LIVELY_NETHERRACK = HELPER.createBlock("lively_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> LIVELY_GOLD_ORE = HELPER.createBlock("lively_gold_ore",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_GOLD_ORE)));
    public static final RegistryObject<Block> LIVELY_QUARTZ_ORE = HELPER.createBlock("lively_quartz_ore",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_QUARTZ_ORE)));
    public static final RegistryObject<Block> POLISHED_LIVELY_NETHERRACK = HELPER.createBlock("polished_lively_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> CHISELED_POLISHED_LIVELY_NETHERRACK = HELPER.createBlock("chiseled_polished_lively_netherrack",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> POLISHED_LIVELY_NETHERRACK_STAIRS = HELPER.createBlock("polished_lively_netherrack_stairs",
            () -> new StairBlock(()-> NEBlocks.POLISHED_LIVELY_NETHERRACK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_LIVELY_NETHERRACK_SLAB = HELPER.createBlock("polished_lively_netherrack_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> POLISHED_LIVELY_NETHERRACK_WALL = HELPER.createBlock("polished_lively_netherrack_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));

    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS = HELPER.createBlock("lively_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CHISELED_LIVELY_NETHER_BRICKS = HELPER.createBlock("chiseled_lively_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> CRACKED_LIVELY_NETHER_BRICKS = HELPER.createBlock("cracked_lively_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS_STAIRS = HELPER.createBlock("lively_nether_bricks_stairs",
            () -> new StairBlock(()-> NEBlocks.LIVELY_NETHER_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS_SLAB = HELPER.createBlock("lively_nether_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS_WALL = HELPER.createBlock("lively_nether_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS_FENCE = HELPER.createBlock("lively_nether_bricks_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> LIVELY_NETHER_BRICKS_FENCE_GATE = HELPER.createBlock("lively_nether_bricks_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));

    public static final RegistryObject<Block> VERDANT_NYLIUM = HELPER.createBlock("verdant_nylium",
            () -> new NENyliumBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM), List.of(NENyliumBlock.Growth.of("bonegrowth_vegetation_bonemeal", 1))));

    public static final RegistryObject<Block> WITHERED_NYLIUM = HELPER.createBlock("withered_nylium",
            () -> new NyliumBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_NYLIUM)));

    public static final RegistryObject<Block> NETHER_RUBY_ORE = HELPER.createBlock("nether_ruby_ore",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_QUARTZ_ORE)));
    public static final RegistryObject<Block> NETHER_RUBY_BLOCK = HELPER.createBlock("nether_ruby_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIAMOND_BLOCK)));

    public static final RegistryObject<Block> PYRITE_ORE = HELPER.createBlock("pyrite_ore",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_QUARTZ_ORE)));
    public static final RegistryObject<Block> PYRITE_BLOCK = HELPER.createBlock("pyrite_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_STAIRS = HELPER.createBlock("pyrite_stairs",
            () -> new StairBlock(()-> NEBlocks.PYRITE_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_SLAB = HELPER.createBlock("pyrite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_BRICKS = HELPER.createBlock("pyrite_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> PYRITE_BRICK_PILLAR = HELPER.createBlock("pyrite_brick_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_BRICKS)));
    public static final RegistryObject<Block> PYRITE_TILES = HELPER.createBlock("pyrite_tiles",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_LANTERN = HELPER.createBlock("pyrite_lantern",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK).lightLevel(state -> 15)));
    public static final RegistryObject<Block> PYRITE_ROOFING = HELPER.createBlock("pyrite_roofing",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_ROOFING_STAIRS = HELPER.createBlock("pyrite_roofing_stairs",
            () -> new StairBlock(()-> NEBlocks.PYRITE_ROOFING.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_ROOFING_SLAB = HELPER.createBlock("pyrite_roofing_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> PYRITE_SLABS = HELPER.createBlock("pyrite_slabs",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> CHISELED_PYRITE = HELPER.createBlock("chiseled_pyrite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));
    public static final RegistryObject<Block> CARVED_PYRITE = HELPER.createBlock("carved_pyrite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)));

    public static final RegistryObject<Block> SOUL_MAGMA = HELPER.createBlock("soul_magma",
            () -> new MagmaBlock(BlockBehaviour.Properties.copy(Blocks.MAGMA_BLOCK).sound(SoundType.SOUL_SOIL).lightLevel(state -> 0)));

    public static final RegistryObject<Block> SOUL_ROOTS = HELPER.createBlock("soul_roots",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_ROOTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> SOUL_SPROUTS = HELPER.createBlock("soul_sprouts",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_SPROUTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> SOUL_FERN = HELPER.createBlock("soul_fern",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_SPROUTS).noOcclusion().noCollission().lightLevel(state -> 5)));
    public static final RegistryObject<Block> NETHERRACK_SPROUTS = HELPER.createBlock("netherrack_sprouts",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_SPROUTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> FUNGAL_ROOTS = HELPER.createBlock("fungal_roots",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_SPROUTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> FUNGAL_SPROUTS = HELPER.createBlock("fungal_sprouts",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_SPROUTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> NETHERSHROOOM = HELPER.createBlock("nethershroom",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_FUNGUS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> BROWN_NETHERSHROOOM = HELPER.createBlock("brown_nethershroom",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_FUNGUS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> VERDANT_ROOTS = HELPER.createBlock("verdant_roots",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.WARPED_ROOTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> VERDANT_SPROUTS = HELPER.createBlock("verdant_sprouts",
            () -> new NetherGrowthsBlock(BlockBehaviour.Properties.copy(Blocks.WARPED_ROOTS).noOcclusion().noCollission()));

    public static final RegistryObject<Block> HANGING_MYCELIUM = HELPER.createBlock("hanging_mycelium",
            () -> new HangingMycelliumBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> LONG_HANGING_MYCELIUM = HELPER.createBlock("long_hanging_mycelium",
            () -> new HangingMycelliumBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).noOcclusion().noCollission()));
    public static final RegistryObject<Block> BULBOUS_HANGING_MYCELIUM = HELPER.createBlock("bulbous_hanging_mycelium",
            () -> new HangingMycelliumBlock(BlockBehaviour.Properties.copy(Blocks.HANGING_ROOTS).noOcclusion().noCollission().lightLevel(state -> 10)));

    public static final RegistryObject<Block> NETHER_REED_BLOCK = HELPER.createBlock("nether_reed_block",
            () -> new NetherReedBlock(BlockBehaviour.Properties.copy(Blocks.BAMBOO).randomTicks().noOcclusion(), 6));

    public static final RegistryObject<Block> EVOL_FUNGUS = HELPER.createBlock("evol_fungus",
            () -> new EvolFungusBlock(new EvolFungusGrower(), BlockBehaviour.Properties.copy(Blocks.CRIMSON_FUNGUS)));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
