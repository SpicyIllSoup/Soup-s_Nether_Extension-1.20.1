package net.spicyillsoup.netherextension.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.NETags;
import net.spicyillsoup.netherextension.block.NEBlocks;

import javax.annotation.Nullable;

import java.util.concurrent.CompletableFuture;

public class NEBlockTagsProvider extends BlockTagsProvider {

    public NEBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                               @Nullable ExistingFileHelper helper) {
        super(output, lookup, NetherExtension.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                NEBlocks.BOOMSTONE.get(),
                NEBlocks.RAW_IGNITE.get(),
                NEBlocks.EVOL_NYLIUM.get(),
                NEBlocks.CRIMSON_NYLIUM_PATH.get(),
                NEBlocks.WARPED_NYLIUM_PATH.get(),
                NEBlocks.GLOWING_OBSIDIAN.get(),
                NEBlocks.ASHEN_NETHER_BRICKS.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_WALL.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CHISELED_ASHEN_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_ASHEN_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(),
                NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get(),
                NEBlocks.WARPED_NETHER_BRICKS.get(),
                NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.WARPED_NETHER_BRICKS_WALL.get(),
                NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CHISELED_WARPED_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_WARPED_NETHER_BRICKS.get(),
                NEBlocks.POLISHED_NETHERRACK.get(),
                NEBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                NEBlocks.POLISHED_NETHERRACK_SLAB.get(),
                NEBlocks.POLISHED_NETHERRACK_WALL.get(),
                NEBlocks.CHISELED_POLISHED_NETHERRACK.get(),
                NEBlocks.POLISHED_GLOWSTONE.get(),
                NEBlocks.CHISELED_POLISHED_GLOWSTONE.get(),
                NEBlocks.IGNITE_ORE.get(),
                NEBlocks.IGNITE_BLOCK.get(),
                NEBlocks.IGNITE_TILES.get(),
                NEBlocks.IGNITE_BARS.get(),
                NEBlocks.CHISELED_IGNITE_TILES.get(),
                NEBlocks.IGNITE_PILLAR.get(),
                NEBlocks.HEATED_IGNITE_BLOCK.get(),
                NEBlocks.HEATED_IGNITE_TILES.get(),
                NEBlocks.HEATED_IGNITE_BARS.get(),
                NEBlocks.HEATED_CHISELED_IGNITE_TILES.get(),
                NEBlocks.HEATED_IGNITE_PILLAR.get(),
                NEBlocks.SHROOMLAMP.get(),
                NEBlocks.TWISTED_SHROOMLAMP.get(),
                NEBlocks.WITHER_BONE_BLOCK.get(),
                NEBlocks.BLACKSTONE_FUMAROLE.get(),
                NEBlocks.BASALT_FUMAROLE.get(),
                NEBlocks.NETHERRACK_FUMAROLE.get(),
                NEBlocks.WORLD_CHEST.get(),
                NEBlocks.COBALT_NYLIUM.get(),
                NEBlocks.COBALT_OBSIDIAN.get(),
                NEBlocks.GLISTERING_NYLIUM.get(),
                NEBlocks.ELDER_NYLIUM.get(),
                NEBlocks.VERDANT_NYLIUM.get(),
                NEBlocks.WITHERED_NYLIUM.get(),
                NEBlocks.NETHER_RUBY_ORE.get(),
                NEBlocks.NETHER_RUBY_BLOCK.get(),
                NEBlocks.PYRITE_ORE.get(),
                NEBlocks.PYRITE_BLOCK.get(),
                NEBlocks.PYRITE_BRICKS.get(),
                NEBlocks.PYRITE_BRICK_PILLAR.get(),
                NEBlocks.PYRITE_STAIRS.get(),
                NEBlocks.PYRITE_SLAB.get(),
                NEBlocks.PYRITE_ROOFING.get(),
                NEBlocks.PYRITE_ROOFING_STAIRS.get(),
                NEBlocks.PYRITE_ROOFING_SLAB.get(),
                NEBlocks.CARVED_PYRITE.get(),
                NEBlocks.PYRITE_LANTERN.get(),
                NEBlocks.PYRITE_TILES.get(),
                NEBlocks.CHISELED_PYRITE.get(),
                NEBlocks.LIVELY_NETHERRACK.get(),
                NEBlocks.LIVELY_QUARTZ_ORE.get(),
                NEBlocks.LIVELY_GOLD_ORE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_WALL.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(),
                NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get()
                );

        tag(BlockTags.SAPLINGS).add(NEBlocks.EVOL_FUNGUS.get());

        tag(BlockTags.NYLIUM).add(
                NEBlocks.EVOL_NYLIUM.get(),
                NEBlocks.ELDER_NYLIUM.get(),
                NEBlocks.VERDANT_NYLIUM.get());

        tag(BlockTags.FENCES).add(
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get());

        tag(BlockTags.WOODEN_FENCES).add(
                NEBlocks.CHARRED_FENCE.get(),
                NEBlocks.EVOL_FENCE.get());

        tag(BlockTags.FENCE_GATES).add(
                NEBlocks.NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE.get());

        tag(BlockTags.WALLS).add(
                NEBlocks.ASHEN_NETHER_BRICKS_WALL.get(),
                NEBlocks.WARPED_NETHER_BRICKS_WALL.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_WALL.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(),
                NEBlocks.POLISHED_NETHERRACK_WALL.get());

        tag(BlockTags.SLABS).add(
                NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                NEBlocks.CHARRED_SLAB.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                NEBlocks.WARPED_ROOT_THATCH_SLAB.get(),
                NEBlocks.BASALT_FUMAROLE.get(),
                NEBlocks.BLACKSTONE_FUMAROLE.get(),
                NEBlocks.NETHERRACK_FUMAROLE.get(),
                NEBlocks.POLISHED_NETHERRACK_SLAB.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get());

        tag(BlockTags.STAIRS).add(
                NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(),
                NEBlocks.WARPED_ROOT_THATCH_STAIRS.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.CHARRED_STAIRS.get());

        tag(BlockTags.PRESSURE_PLATES).add(
                NEBlocks.CHARRED_PRESSURE_PLATE.get());

        tag(BlockTags.BUTTONS).add(
                NEBlocks.CHARRED_BUTTON.get());

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                NEBlocks.TWISTED_SHROOMLIGHT.get(),
                NEBlocks.TWISTED_SHROOMFRUIT_CRATE.get(),
                NEBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get(),
                NEBlocks.INDIGO_SHROOMLIGHT.get(),
                NEBlocks.HOLLOW_SHROOMLIGHT.get(),
                NEBlocks.SHROOMFRUIT_CRATE.get(),
                NEBlocks.CHARRED_PLANKS.get(),
                NEBlocks.CHARRED_STAIRS.get(),
                NEBlocks.CHARRED_SLAB.get(),
                NEBlocks.CHARRED_FENCE.get(),
                NEBlocks.CHARRED_FENCE_GATE.get(),
                NEBlocks.CHARRED_PRESSURE_PLATE.get(),
                NEBlocks.FLESH.get());

        tag(BlockTags.MINEABLE_WITH_HOE).add(
                NEBlocks.EVOL_WART_BLOCK.get(),
                NEBlocks.GLISTERING_WART.get(),
                NEBlocks.COBALT_WART.get(),
                NEBlocks.CRIMSON_ROOT_THATCH.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                NEBlocks.WARPED_ROOT_THATCH_STAIRS.get(),
                NEBlocks.WARPED_ROOT_THATCH_SLAB.get(),
                NEBlocks.WARPED_ROOT_THATCH.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(NEBlocks.BLACK_ASH_BLOCK.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                NEBlocks.RAW_IGNITE.get(),
                NEBlocks.IGNITE_BLOCK.get(),
                NEBlocks.IGNITE_TILES.get(),
                NEBlocks.CHISELED_IGNITE_TILES.get(),
                NEBlocks.IGNITE_PILLAR.get(),
                NEBlocks.IGNITE_BARS.get(),
                NEBlocks.HEATED_IGNITE_BLOCK.get(),
                NEBlocks.HEATED_IGNITE_TILES.get(),
                NEBlocks.HEATED_IGNITE_BARS.get(),
                NEBlocks.HEATED_CHISELED_IGNITE_TILES.get(),
                NEBlocks.HEATED_IGNITE_PILLAR.get(),
                NEBlocks.GLOWING_OBSIDIAN.get(),
                NEBlocks.COBALT_OBSIDIAN.get());

        tag(BlockTags.PLANKS).add(NEBlocks.CHARRED_PLANKS.get());
        tag(BlockTags.WOODEN_STAIRS).add(NEBlocks.CHARRED_STAIRS.get());
        tag(BlockTags.WOODEN_SLABS).add(NEBlocks.CHARRED_SLAB.get());
        tag(BlockTags.WOODEN_BUTTONS).add(NEBlocks.CHARRED_BUTTON.get());
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(NEBlocks.CHARRED_PRESSURE_PLATE.get());
        tag(BlockTags.WOODEN_DOORS).add(NEBlocks.CHARRED_DOOR.get());
        tag(BlockTags.WOODEN_TRAPDOORS).add(NEBlocks.CHARRED_TRAPDOOR.get());
        tag(Tags.Blocks.FENCE_GATES_WOODEN).add(NEBlocks.CHARRED_FENCE_GATE.get());

        tag(BlockTags.STANDING_SIGNS).add(NEBlocks.CHARRED_SIGN.getFirst().get());
        tag(BlockTags.WALL_SIGNS).add(NEBlocks.CHARRED_SIGN.getSecond().get());

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                NEBlocks.CHARRED_BUTTON.get(),
                NEBlocks.CHARRED_DOOR.get(),
                NEBlocks.CHARRED_TRAPDOOR.get(),
                NEBlocks.CHARRED_SIGN.getFirst().get(),
                NEBlocks.CHARRED_SIGN.getSecond().get(),
                NEBlocks.CHARRED_HANGING_SIGN.getFirst().get(),
                NEBlocks.CHARRED_HANGING_SIGN.getSecond().get());

        tag(NETags.NETHER_VEGETATION).add(
                Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.NETHERRACK,
                Blocks.CRIMSON_FUNGUS, Blocks.WARPED_FUNGUS, Blocks.WARPED_ROOTS,
                NEBlocks.FUNGAL_ROOTS.get(), NEBlocks.FUNGAL_SPROUTS.get(), NEBlocks.NETHERSHROOOM.get(),
                NEBlocks.VERDANT_ROOTS.get(), NEBlocks.VERDANT_SPROUTS.get(), NEBlocks.BROWN_NETHERSHROOOM.get(),
                Blocks.CRIMSON_ROOTS, Blocks.NETHER_SPROUTS,
                NEBlocks.EVOL_FUNGUS.get(), NEBlocks.EVOL_NYLIUM.get(),
                Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT,
                Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT);

        tag(NETags.HEAT_SOURCES).add(
                Blocks.MAGMA_BLOCK,
                Blocks.LAVA);
    }
}
