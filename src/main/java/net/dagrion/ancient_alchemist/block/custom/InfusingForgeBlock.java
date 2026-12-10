package net.dagrion.ancient_alchemist.block.custom;

import com.mojang.serialization.MapCodec;
import net.dagrion.ancient_alchemist.block.entity.InfusingForgeBlockEntity;
import net.dagrion.ancient_alchemist.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.world.level.block.AnvilBlock.FACING;

public class InfusingForgeBlock extends BaseEntityBlock {
    //public static final  MapCodec<InfusingForgeBlock> CODEC = simpleCodec(InfusingForgeBlock::new);
    //public static final VoxelShape BASE1 = Block.box(3.0,0.0,1.0,12.0,3.0,14.0);
    //public static final VoxelShape BASE2 = Block.box(4.0,4.0,2.0,11.0,4.0,13.0);
    //public static final VoxelShape LEG1 = Block.box(5.0,5.0,4.0,10.0,5.0,11.0);
    //public static final VoxelShape LEG2 = Block.box(5.0,8.0,4.0,10.0,9.0,11.0);
    //public static final VoxelShape TOPF1 = Block.box(5.0,10.0,3.0,10.0,11.0,6.0);
    //public static final VoxelShape TOPF2 = Block.box(5.0,12.0,0.0,10.0,14.0,6.0);
    //public static final VoxelShape TOPB1 = Block.box(4.0,10.0,7.0,11.0,12.0,12.0);
    //public static final VoxelShape TOPB2 = Block.box(4.0,13.0,7.0,11.0,15.0,15.0);
    public static final MapCodec<InfusingForgeBlock> CODEC = simpleCodec(InfusingForgeBlock::new);

    public InfusingForgeBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new InfusingForgeBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING,context.getHorizontalDirection().getClockWise());
    }

    //@Override
    //protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
    //     return super.getShape(state, level, pos, context);
    //}

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (pState.getBlock() != pNewState.getBlock()) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if (blockEntity instanceof InfusingForgeBlockEntity infusingForgeBlockEntity) {
                infusingForgeBlockEntity.drops();
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack pStack, BlockState pState, Level pLevel, BlockPos pPos,
                                              Player pPlayer, InteractionHand pHand, BlockHitResult pHitResult) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof InfusingForgeBlockEntity infusingForgeBlockEntity) {
                ((ServerPlayer) pPlayer).openMenu(new SimpleMenuProvider(infusingForgeBlockEntity, Component.literal("Infusion Forge")), pPos);
            } else {
                throw new IllegalStateException("Our Container provider is missing!");
            }
        }
        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if(level.isClientSide()) {
            return null;
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.INFUSING_FORGE_BE.get(),
                (level1, blockPos, blockState, blockEntity) -> blockEntity.tick(level1, blockPos, blockState));
    }
}
