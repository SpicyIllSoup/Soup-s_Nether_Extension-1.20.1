package net.spicyillsoup.netherextension.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.spicyillsoup.netherextension.block.custom.NetherReedBlock;

public class NetherReedItem extends BlockItem {
    private final int maxHeight;

    public NetherReedItem(NetherReedBlock pBlock, Properties pProperties, int maxHeight) {
        super(pBlock, pProperties);
        this.maxHeight = Math.max(1, maxHeight);
    }

    @Override
    public BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
        BlockPos clickedPos = context.getClickedPos();
        Level level = context.getLevel();
        BlockState clickedState = level.getBlockState(clickedPos);

        if (!clickedState.is(this.getBlock())) {
            return context;
        }

        // Busca el segmento más alto de la columna
        BlockPos top = clickedPos;
        int guard = 0;
        while (guard < maxHeight && level.getBlockState(top.above()).is(this.getBlock())) {
            top = top.above();
            guard++;
        }

        int currentHeight = countColumnHeight(level, top);
        if (currentHeight >= maxHeight) {
            return null; // Bloquea apilar por encima del límite
        }

        BlockPos targetPos = top.above();
        if (!level.getBlockState(targetPos).canBeReplaced(context)) {
            return null;
        }

        return BlockPlaceContext.at(context, targetPos, Direction.UP);
    }

    private int countColumnHeight(Level level, BlockPos anySegment) {
        BlockPos bottom = anySegment;
        int guard = 0;
        while (guard < maxHeight && level.getBlockState(bottom.below()).is(this.getBlock())) {
            bottom = bottom.below();
            guard++;
        }
        int height = 1;
        while (height < maxHeight && level.getBlockState(bottom.above(height)).is(this.getBlock())) {
            height++;
        }
        return height;
    }
}
