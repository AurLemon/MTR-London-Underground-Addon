package net.londonunderground.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.mtr.block.BlockWaterloggable;

public final class LUPoleBlock extends BlockWaterloggable {
	private static final VoxelShape SHAPE = Shapes.or(box(6, 0, 6, 10, 16, 10), box(5, 0, 7, 11, 16, 9), box(7, 0, 5, 9, 16, 11));

	public LUPoleBlock(Properties properties) {
		super(properties);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
