package us.figt.blocks.impl;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class GlassVerticalSlabBlock extends DirectionalBlock {

    public static final BooleanProperty SINGLE = BooleanProperty.create("single");

    public static final VoxelShape NORTH_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 8.0);
    public static final VoxelShape SOUTH_SHAPE = Block.box(0.0, 0.0, 8.0, 16.0, 16.0, 16.0);
    public static final VoxelShape WEST_SHAPE = Block.box(0.0, 0.0, 0.0, 8.0, 16.0, 16.0);
    public static final VoxelShape EAST_SHAPE = Block.box(8.0, 0.0, 0.0, 16.0, 16.0, 16.0);

    public GlassVerticalSlabBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState()
                .setValue(SINGLE, true)
                .setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NonNull Builder<Block, BlockState> builder) {
        builder.add(SINGLE, FACING);
    }

    @Override
    protected @NonNull VoxelShape getBlockSupportShape(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos) {
        boolean single = state.getValue(SINGLE);
        Direction facing = state.getValue(FACING);

        VoxelShape shape;

        if (single) {
            switch (facing) {
                case WEST -> shape = WEST_SHAPE.singleEncompassing();
                case EAST -> shape = EAST_SHAPE.singleEncompassing();
                case SOUTH -> shape = SOUTH_SHAPE.singleEncompassing();
                case NORTH -> shape = NORTH_SHAPE.singleEncompassing();
                default -> shape = Shapes.block();
            }

            return shape;
        }

        return Shapes.block();
    }

    @Override
    protected @NonNull VoxelShape getShape(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }

    @Override
    protected @NonNull VoxelShape getCollisionShape(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return this.getBlockSupportShape(state, level, pos);
    }

    @Override
    protected @NonNull VoxelShape getVisualShape(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected float getShadeBrightness(@NonNull BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos) {
        return 1.0f;
    }

    @Override
    protected boolean propagatesSkylightDown(@NonNull BlockState state) {
        return true;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        Direction direction = context.getHorizontalDirection();
        BlockState state = context.getLevel().getBlockState(pos);
        BlockState state2 = super.getStateForPlacement(context);

        if (state2 == null) {
            return null;
        }

        if (state.is(this) && state.getValue(FACING) == context.getClickedFace().getOpposite()) {
            return state.is(this) ? state2.setValue(SINGLE, false) : super.getStateForPlacement(context);
        }

        if (direction == Direction.NORTH && context.getClickLocation().z - pos.getZ() > 0.5) {
            return state2.setValue(FACING, Direction.SOUTH).setValue(SINGLE, true);
        }

        if (direction == Direction.SOUTH && context.getClickLocation().z - pos.getZ() < 0.5) {
            return state2.setValue(FACING, Direction.NORTH).setValue(SINGLE, true);
        }

        if (direction == Direction.WEST && context.getClickLocation().x - pos.getX() > 0.5) {
            return state2.setValue(FACING, Direction.EAST).setValue(SINGLE, true);
        }

        if (direction == Direction.EAST && context.getClickLocation().x - pos.getX() < 0.5) {
            return state2.setValue(FACING, Direction.WEST).setValue(SINGLE, true);
        }

        return state2.setValue(FACING, direction);


    }

    @Override
    protected boolean canBeReplaced(@NonNull BlockState state, @NonNull BlockPlaceContext context) {
        Direction facing = state.getValue(FACING);
        boolean single = state.getValue(SINGLE);

        if (single
                && context.replacingClickedOnBlock()
                && context.getItemInHand().is(this.asItem())) {

            return context.getClickedFace().getOpposite() == facing;
        }

        return false;
    }


}