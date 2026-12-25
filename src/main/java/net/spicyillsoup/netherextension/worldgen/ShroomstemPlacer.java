package net.spicyillsoup.netherextension.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.spicyillsoup.netherextension.block.NEBlocks;

public final class ShroomstemPlacer {
    public static final float CHANCE = 0.35F;

    private ShroomstemPlacer() {}

    public static boolean hang(WorldGenLevel level, RandomSource random, BlockPos a, BlockPos b, boolean inverted) {
        BlockPos from = new BlockPos(
                Math.min(a.getX(), b.getX()),
                Math.min(a.getY(), b.getY()),
                Math.min(a.getZ(), b.getZ())
        );
        BlockPos to = new BlockPos(
                Math.max(a.getX(), b.getX()),
                Math.max(a.getY(), b.getY()),
                Math.max(a.getZ(), b.getZ())
        );
        Direction targetDir = inverted ? Direction.UP : Direction.DOWN;

        boolean placed = false;
        for (BlockPos pos : BlockPos.betweenClosed(from, to)) {
            Block stem = stemFor(level.getBlockState(pos));
            if (stem == null || random.nextFloat() >= CHANCE) continue;

            BlockPos targetPos = pos.relative(targetDir);
            if (level.isEmptyBlock(targetPos)) {
                level.setBlock(targetPos, stem.defaultBlockState(), 2);
                placed = true;
            }
        }
        return placed;
    }

    public static boolean hang(WorldGenLevel level, RandomSource random, BlockPos from, BlockPos to) {
        boolean placed = false;
        for (BlockPos pos : BlockPos.betweenClosed(from, to)) {
            Block stem = stemFor(level.getBlockState(pos));
            if (stem == null || random.nextFloat() >= CHANCE) continue;

            BlockPos below = pos.below();
            if (level.isEmptyBlock(below)) {
                level.setBlock(below, stem.defaultBlockState(), 2);
                placed = true;
            }
        }
        return placed;
    }

    private static Block stemFor(BlockState state) {
        if (state.is(Blocks.SHROOMLIGHT)) return NEBlocks.SHROOMSTEM.get();
        if (state.is(NEBlocks.TWISTED_SHROOMLIGHT.get())) return NEBlocks.TWISTED_SHROOMSTEM.get();
        if (state.is(NEBlocks.INDIGO_SHROOMLIGHT.get())) return NEBlocks.INDIGO_SHROOMSTEM.get();
        return null;
    }
}
