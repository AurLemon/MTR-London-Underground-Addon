package net.londonunderground.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.mtr.block.BlockPlatform;
import org.mtr.block.PlatformHelper;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING;

public final class LUPlatformBlock extends BlockPlatform {
	public LUPlatformBlock(Properties properties) {
		super(properties, true);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return PlatformHelper.getActualState(
				context.getLevel(),
				context.getClickedPos(),
				defaultBlockState().setValue(HORIZONTAL_FACING, context.getHorizontalDirection())
		);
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
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return LUShape.LU_PLATFORM.facing(state.getValue(HORIZONTAL_FACING));
	}
}
