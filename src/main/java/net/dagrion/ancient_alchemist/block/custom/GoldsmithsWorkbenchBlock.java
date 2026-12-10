package net.dagrion.ancient_alchemist.block.custom;

import com.mojang.serialization.MapCodec;
import net.dagrion.ancient_alchemist.util.ShapeUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

import static net.minecraft.world.level.block.AnvilBlock.FACING;

public class GoldsmithsWorkbenchBlock extends BaseEntityBlock {
    public static final MapCodec<GoldsmithsWorkbenchBlock> CODEC = simpleCodec(GoldsmithsWorkbenchBlock::new);
    private static final Map<Direction, VoxelShape> SHAPES = ShapeUtil.horizontalShapes(Shapes.or(
            Block.box(1.5, 0, 1.5, 3.5, 12, 3.5),
            Block.box(12.5, 0, 1.5, 14.5, 12, 3.5),
            Block.box(1.5, 0, 12.5, 3.5, 12, 14.5),
            Block.box(12.5, 0, 12.5, 14.5, 12, 14.5),
            Block.box(1, 8, 1, 15, 9, 15),
            Block.box(0, 12, 0, 16, 16, 16),
            Block.box(1, 16, 10.5, 5, 24, 14.5),
            Block.box(2, 16, 1.75, 3, 20, 4.25)));
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }

    public GoldsmithsWorkbenchBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING,context.getHorizontalDirection().getClockWise());
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return null;
    }
}
