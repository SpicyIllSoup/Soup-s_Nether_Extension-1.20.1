package net.spicyillsoup.netherextension.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BambooLeaves;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import javax.annotation.Nullable;

public class NetherReedBlock extends Block implements BonemealableBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_1;
    public static final EnumProperty<BambooLeaves> LEAVES = BlockStateProperties.BAMBOO_LEAVES;
    public static final IntegerProperty STAGE = BlockStateProperties.STAGE;

    private final int maxHeight;

    public NetherReedBlock(Properties pProperties, int maxHeight) {
        super(pProperties);
        this.maxHeight = Math.max(1, maxHeight);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(AGE, 0)
                .setValue(LEAVES, BambooLeaves.NONE)
                .setValue(STAGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE, LEAVES, STAGE);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos){
       BlockState below = level.getBlockState(pos.below());
       if (below.is(this)){
           return true;
       }
       return below.is(BlockTags.NYLIUM)
               || below.is(Blocks.NETHERRACK)
               || below.is(Blocks.SOUL_SAND)
               || below.is(Blocks.SOUL_SOIL);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction dir, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos){
        if (!state.canSurvive(level, pos)){
            level.scheduleTick(pos, this, 1);
        }
        if (dir == Direction.UP && neighborState.is(this)){
            int height = countHeightBelow(level, pos) + 1;
            if (height >= maxHeight && state.getValue(LEAVES) != BambooLeaves.NONE){
                return state.setValue(LEAVES, BambooLeaves.NONE);
            }
        }
        return super.updateShape(state, dir, neighborState, level, pos, neighborPos);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random){
        if (!state.canSurvive(level, pos)){
            level.destroyBlock(pos, true);
        }
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random){
        if (!level.isAreaLoaded(pos, 1)) return;
        if (random.nextInt(3) != 0) return;

        BlockPos topPos = findTopSegment(level, pos);
        int currentHeight = countTotalHeight(level, topPos);
        if (currentHeight >= maxHeight) return;

        BlockPos above = topPos.above();
        if (level.isEmptyBlock(above)){
            growSegment(level, topPos, above, currentHeight + 1);
        }
    }

    private void growSegment(ServerLevel level, BlockPos basePos, BlockPos targetPos, int newHeight){
        BlockState baseState = level.getBlockState(basePos);
        int nextAge = newHeight >= 3 ? 1 : 0;
        BambooLeaves leaves = newHeight == 1 ? BambooLeaves.SMALL : BambooLeaves.LARGE;

        level.setBlock(targetPos, this.defaultBlockState()
                .setValue(AGE, nextAge)
                .setValue(LEAVES, leaves)
                .setValue(STAGE, newHeight < maxHeight ? 0 : 1), Block.UPDATE_ALL);

        if (baseState.getValue(AGE) != nextAge){
            level.setBlock(basePos, baseState.setValue(AGE, nextAge), Block.UPDATE_ALL);
        }
    }

    private BlockPos findTopSegment(ServerLevel level, BlockPos pos) {
        BlockPos cursor = pos;
        int guard = 0;
        while (guard < maxHeight && level.getBlockState(cursor.above()).is(this)){
            cursor = cursor.above();
            guard++;
        }
        return cursor;
    }

    private int countHeightBelow(LevelAccessor level, BlockPos pos) {
        int count = 0;
        while (count < maxHeight && level.getBlockState(pos.below(count + 1)).is(this)){
            count++;
        }
        return count;
    }

    private int countTotalHeight(LevelReader level, BlockPos anySegmentPos) {
        BlockPos bottom = anySegmentPos;
        int guard = 0;
        while (guard < maxHeight && level.getBlockState(bottom.below()).is(this)) {
            bottom = bottom.below();
            guard++;
        }
        int height = 1;
        while (height < maxHeight && level.getBlockState(bottom.above(height)).is(this)) {
            height++;
        }
        return height;
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState below = level.getBlockState(pos.below());

        if (!below.is(this)) {
            return this.defaultBlockState();
        }

        int height = countHeightBelow(level, pos) + 1;
        int age = height >= 3 ? 1 : 0;
        BambooLeaves leaves = height == 1 ? BambooLeaves.SMALL : BambooLeaves.LARGE;

        return this.defaultBlockState()
                .setValue(AGE, age)
                .setValue(LEAVES, leaves)
                .setValue(STAGE, height < maxHeight ? 0 : 1);
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide) {
            breakColumnUpwards(level, pos, player.getAbilities().instabuild);
        }
        super.playerWillDestroy(level, pos, state, player);
    }

    private void breakColumnUpwards(Level level, BlockPos basePos, boolean creative) {
        BlockPos cursor = basePos.above();
        int safety = 0;
        while (safety < 64 && level.getBlockState(cursor).is(this)) {
            // En creativo no suelta drops; en supervivencia suelta el loot table del bloque
            level.destroyBlock(cursor, !creative);
            cursor = cursor.above();
            safety++;
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        BlockPos topPos = findTopSegment((ServerLevel) level, pos);
        return countTotalHeight(level, topPos) < maxHeight && level.getBlockState(topPos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos topPos = findTopSegment(level, pos);
        int currentHeight = countTotalHeight(level, topPos);
        if (currentHeight < maxHeight && level.isEmptyBlock(topPos.above())) {
            growSegment(level, topPos, topPos.above(), currentHeight + 1);
        }
    }
}
