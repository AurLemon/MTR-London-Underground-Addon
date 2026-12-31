package net.londonunderground.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.mtr.block.BlockWaterloggable;

public final class StationLightBlock extends BlockWaterloggable {
	private static final BooleanProperty ALONG_X = BooleanProperty.create("facing");
	private static final VoxelShape X = Shapes.or(box(0, 14.5, 6, 16, 16, 6.5), box(0, 14.5, 9.5, 16, 16, 10), box(0, 15, 6.5, 16, 16, 9.5));
	private static final VoxelShape Z = Shapes.or(box(6, 14.5, 0, 6.5, 16, 16), box(9.5, 14.5, 0, 10, 16, 16), box(6.5, 15, 0, 9.5, 16, 16));

	public StationLightBlock(Properties properties) {
		super(properties);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(ALONG_X, context.getHorizontalDirection().getAxis() == Direction.Axis.X);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(ALONG_X) ? X : Z;
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.COUNTERCLOCKWISE_90 ? state.cycle(ALONG_X) : state;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(ALONG_X);
	}
}
