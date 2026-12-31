package net.londonunderground.block;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;

public final class MordenStairBlock extends StairBlock {
	private final boolean legacy;

	public MordenStairBlock(Properties properties, boolean legacy) {
		super(Blocks.DIRT.defaultBlockState(), properties);
		this.legacy = legacy;
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, context, tooltip, flag);
		if (legacy) {
			tooltip.add(Component.literal("DEPRECATED!!!").withStyle(ChatFormatting.RED));
		}
	}
}
