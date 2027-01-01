package net.londonunderground.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.londonunderground.init.MainNeoForge;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import org.mtr.block.BlockPIDSBase;
import org.mtr.config.Config;
import org.mtr.font.FontRenderHelper;
import org.mtr.font.FontRenderOptions;
import org.mtr.render.RenderPIDS;

public class RenderNorthernLinePIDS extends RenderPIDS<BlockPIDSBase.BlockEntityBase> {
	private static final ResourceLocation FONT = ResourceLocation.fromNamespaceAndPath(MainNeoForge.MOD_ID, "london-underground-regular");

	public RenderNorthernLinePIDS() {
		super(1.5F, 7.5F, 6F, 6.5F, 29, true, 1F);
	}

	@Override
	public AABB getRenderBoundingBox(BlockPIDSBase.BlockEntityBase entity) {
		// MTR renders the entire display from the half that stores the data.
		final var facing = entity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);
		return new AABB(entity.getBlockPos()).expandTowards(facing.getStepX(), 0, facing.getStepZ());
	}

	@Override
	public void renderText(PoseStack poseStack, String text, int x, int y, Color color) {
		if (!Config.getClient().getUseMTRFont()) {
			super.renderText(poseStack, text, x, y, color);
			return;
		}
		FontRenderHelper.render(poseStack, text, FontRenderOptions.builder().font(FONT).offsetX(x).offsetY(y).color(color).build());
	}

	@Override
	public String getArrivalString(long arrival, boolean isRealtime, boolean isCjk) {
		return arrival < 60 && !isCjk ? Component.translatable("gui.londonunderground.arrival_sec").getString() : super.getArrivalString(arrival, isRealtime, isCjk);
	}
}
