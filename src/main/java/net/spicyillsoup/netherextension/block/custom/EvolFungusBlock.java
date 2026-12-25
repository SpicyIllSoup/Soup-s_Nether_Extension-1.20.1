package net.spicyillsoup.netherextension.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.spicyillsoup.netherextension.NetherExtension;

public class EvolFungusBlock extends SaplingBlock {
    public static final DirectionProperty VERTICAL_DIR = BlockStateProperties.VERTICAL_DIRECTION;
    public static final BooleanProperty ROTATE_CEILING_TEXTURE = BooleanProperty.create("rotate_ceiling_texture");

    public static final ResourceKey<ConfiguredFeature<?, ?>> INVERTED_FEATURE = ResourceKey.create(
            Registries.CONFIGURED_FEATURE,
            new ResourceLocation(NetherExtension.MOD_ID, "evol_fungus_inverted")
    );

    protected static final VoxelShape FLOOR_SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 9.0D, 12.0D);
    protected static final VoxelShape CEILING_SHAPE = Block.box(4.0D, 7.0D, 4.0D, 12.0D, 16.0D, 12.0D);

    private final ResourceKey<ConfiguredFeature<?, ?>> invertedFeature;
    private final boolean rotateCeilingTexture;

    public EvolFungusBlock(AbstractTreeGrower grower, Properties properties) {
        this(grower, INVERTED_FEATURE, true, properties);
    }

    public EvolFungusBlock(AbstractTreeGrower grower, boolean rotateCeilingTexture, Properties properties) {
        this(grower, INVERTED_FEATURE, rotateCeilingTexture, properties);
    }

    public EvolFungusBlock(
            AbstractTreeGrower grower,
            ResourceKey<ConfiguredFeature<?, ?>> invertedFeature,
            boolean rotateCeilingTexture,
            Properties properties
    ) {
        super(grower, properties);
        this.invertedFeature = invertedFeature;
        this.rotateCeilingTexture = rotateCeilingTexture;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(VERTICAL_DIR, Direction.UP)
                .setValue(ROTATE_CEILING_TEXTURE, rotateCeilingTexture));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(VERTICAL_DIR, ROTATE_CEILING_TEXTURE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction clicked = context.getClickedFace();
        Direction dir = (clicked == Direction.DOWN) ? Direction.DOWN : Direction.UP;
        BlockState candidate = this.defaultBlockState()
                .setValue(VERTICAL_DIR, dir)
                .setValue(ROTATE_CEILING_TEXTURE, this.rotateCeilingTexture);
        return candidate.canSurvive(context.getLevel(), context.getClickedPos()) ? candidate : null;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return super.mayPlaceOn(state, level, pos) || state.is(BlockTags.NYLIUM);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction dir = state.getValue(VERTICAL_DIR);
        Direction supportDir = (dir == Direction.DOWN) ? Direction.UP : Direction.DOWN;
        BlockPos supportPos = pos.relative(supportDir);
        return this.mayPlaceOn(level.getBlockState(supportPos), level, supportPos);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(VERTICAL_DIR) == Direction.DOWN ? CEILING_SHAPE : FLOOR_SHAPE;
    }

    @Override
    public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        if (state.getValue(VERTICAL_DIR) == Direction.UP) {
            super.advanceTree(level, pos, state, random);
            return;
        }

        level.registryAccess()
                .registry(Registries.CONFIGURED_FEATURE)
                .flatMap(reg -> reg.getHolder(this.invertedFeature))
                .ifPresent(holder -> {
                    level.removeBlock(pos, false);
                    if (!holder.value().place(level, level.getChunkSource().getGenerator(), random, pos)) {
                        level.setBlock(pos, state, 3);
                    }
                });
    }
}