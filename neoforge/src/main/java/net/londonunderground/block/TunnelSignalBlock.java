package net.londonunderground.block;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.network.chat.Component;
import org.mtr.block.BlockSignalBase;
import org.mtr.block.BlockSignalLightBase;
import org.mtr.block.IBlock;
import org.mtr.libraries.it.unimi.dsi.fastutil.ints.IntAVLTreeSet;

public class TunnelSignalBlock extends BlockSignalLightBase {

	private final Supplier<BlockEntityType<TunnelSignalBlockEntity>> blockEntityType;
	private final boolean upstreamSignal;

	public TunnelSignalBlock(BlockBehaviour.Properties properties, Supplier<BlockEntityType<TunnelSignalBlockEntity>> blockEntityType, boolean upstreamSignal) {
		super(properties, 2, 14);
		this.blockEntityType = blockEntityType;
		this.upstreamSignal = upstreamSignal;
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		final var facing = context.getHorizontalDirection();
		return defaultBlockState()
				.setValue(WallRoundelBlock.FACING, upstreamSignal ? facing.getClockWise() : facing)
				.setValue(BlockSignalBase.IS_45, BlockSignalBase.EnumBooleanInverted.FALSE)
				.setValue(BlockSignalBase.IS_22_5, BlockSignalBase.EnumBooleanInverted.FALSE);
	}

	// The original mod crossed the IDs. Only the duel ID carried a signal, while
	// earlier NeoForge saves may contain real signal settings under either ID.
	private boolean hasSignal(BlockGetter level, BlockPos pos) {
		return upstreamSignal || level.getBlockEntity(pos) instanceof TunnelSignalBlockEntity entity && entity.isSignal();
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!hasSignal(level, pos) || !player.mayBuild() || !level.mayInteract(player, pos)) return InteractionResult.PASS;
		return super.useWithoutItem(state, level, pos, player, hit);
	}

	@Override
	public boolean isSignalSource(BlockState state) {
		// State-only queries cannot see legacy NBT. Wire connections use the level-aware check below.
		return upstreamSignal || state.getValue(POWER) > 0;
	}

	@Override
	public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return direction != null && hasSignal(level, pos);
	}

	@Override
	public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return state.getValue(POWER) > 0 && hasSignal(level, pos) ? super.getSignal(state, level, pos, direction) : 0;
	}

	@Override
	public void power(Level level, BlockState state, BlockPos pos, int value) {
		if (hasSignal(level, pos)) super.power(level, state, pos, value);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return IBlock.getVoxelShapeByDirection(0, 0, 0, 16, 16, 16, state.getValue(WallRoundelBlock.FACING));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new TunnelSignalBlockEntity(blockEntityType.get(), pos, state);
	}

	@Override
	public void appendHoverText(ItemStack stack, net.minecraft.world.item.Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		if (upstreamSignal) tooltip.add(Component.literal("DEPRECATED!!!").withColor(0xFF5555));
	}

	public static class TunnelSignalBlockEntity extends BlockSignalBase.BlockEntityBase {

		private boolean savedSignal;

		public TunnelSignalBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
			super(type, false, pos, state);
		}

		public boolean isSignal() {
			return savedSignal || getBlockState().getBlock() instanceof TunnelSignalBlock block && block.upstreamSignal;
		}

		@Override
		public void setData(boolean acceptRedstone, boolean outputRedstone, IntAVLTreeSet colors, boolean backSide) {
			if (isSignal()) super.setData(acceptRedstone, outputRedstone, colors, backSide);
		}

		@Override
		protected void readNbt(CompoundTag tag) {
			// MTR writes all four keys even for an unconfigured signal. An original
			// plain block has no entity, and a new plain block never writes those keys.
			savedSignal = tag.contains("signal_colors_1") || tag.contains("signal_colors_2")
					|| tag.contains("accept_redstone") || tag.contains("output_redstone");
			super.readNbt(tag);
		}

		@Override
		protected void writeNbt(CompoundTag tag) {
			if (isSignal()) super.writeNbt(tag);
		}
	}
}
