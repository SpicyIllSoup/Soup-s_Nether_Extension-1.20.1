package net.spicyillsoup.netherextension.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NyliumBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.lighting.LightEngine;

public class EvolNyliumBlock extends NyliumBlock {
    public static final BooleanProperty CEILING = BooleanProperty.create("ceiling");

    public EvolNyliumBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(CEILING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CEILING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean isCeiling = context.getClickedFace() == Direction.DOWN;
        return this.defaultBlockState().setValue(CEILING, isCeiling);
    }

    private static boolean isCoveredForMode(BlockState state, LevelReader level, BlockPos pos) {
        boolean ceiling = state.getValue(CEILING);
        Direction exposedDir = ceiling ? Direction.DOWN : Direction.UP;
        BlockPos neighborPos = pos.relative(exposedDir);
        BlockState neighborState = level.getBlockState(neighborPos);

        int lightBlock = LightEngine.getLightBlockInto(
                level,
                state,
                pos,
                neighborState,
                neighborPos,
                exposedDir,
                neighborState.getLightBlock(level, neighborPos)
        );
        return lightBlock >= level.getMaxLightLevel();
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (isCoveredForMode(state, level, pos)) {
            level.setBlockAndUpdate(pos, Blocks.NETHERRACK.defaultBlockState());
        }
    }
}
