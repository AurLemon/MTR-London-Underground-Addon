package net.londonunderground.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.mtr.block.BlockWaterloggable;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING;

public class LUFacingBlock extends Block {
	private final LUShape shape;
	private final boolean reversed;

	public LUFacingBlock(Properties properties, LUShape shape, boolean reversed) {
		super(properties);
		this.shape = shape;
		this.reversed = reversed;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(HORIZONTAL_FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return place(defaultBlockState(), context, reversed);
	}

	private static BlockState place(BlockState state, BlockPlaceContext context, boolean reversed) {
		Direction direction = context.getHorizontalDirection();
		return state.setValue(HORIZONTAL_FACING, reversed ? direction.getOpposite() : direction);
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(HORIZONTAL_FACING, rotation.rotate(state.getValue(HORIZONTAL_FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(HORIZONTAL_FACING)));
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return shape.facing(state.getValue(HORIZONTAL_FACING));
	}

	public static final class Waterlogged extends BlockWaterloggable {
		private final LUShape shape;
		private final boolean reversed;

		public Waterlogged(Properties properties, LUShape shape, boolean reversed) {
			super(properties);
			this.shape = shape;
			this.reversed = reversed;
		}

		@Override
		protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
			super.createBlockStateDefinition(builder);
			builder.add(HORIZONTAL_FACING);
		}

		@Override
		public BlockState getStateForPlacement(BlockPlaceContext context) {
			return place(super.getStateForPlacement(context), context, reversed);
		}

		@Override
		protected BlockState rotate(BlockState state, Rotation rotation) {
			return state.setValue(HORIZONTAL_FACING, rotation.rotate(state.getValue(HORIZONTAL_FACING)));
		}

		@Override
		protected BlockState mirror(BlockState state, Mirror mirror) {
			return state.rotate(mirror.getRotation(state.getValue(HORIZONTAL_FACING)));
		}

		@Override
		public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
			if (shape == LUShape.ROUNDEL_POLE || shape == LUShape.ROUNDEL_POLE_SHORT) {
				// Keep the visible outline but don't extend the old full-block collision into adjacent spaces.
				return Shapes.join(getShape(state, level, pos, context), Shapes.block(), BooleanOp.AND);
			}
			return super.getCollisionShape(state, level, pos, context);
		}

		@Override
		public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
			return shape.facing(state.getValue(HORIZONTAL_FACING));
		}
	}
}
