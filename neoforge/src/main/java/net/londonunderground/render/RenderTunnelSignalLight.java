package net.londonunderground.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.londonunderground.block.TunnelSignalBlock;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import org.mtr.block.BlockSignalBase;
import org.mtr.client.IDrawing;
import org.mtr.render.MainRenderer;
import org.mtr.render.QueuedRenderLayer;
import org.mtr.render.RenderSignalBase;
import org.mtr.render.StoredMatrixTransformations;

public class RenderTunnelSignalLight<T extends BlockSignalBase.BlockEntityBase> extends RenderSignalBase<T> {

	private static final ResourceLocation WHITE = ResourceLocation.fromNamespaceAndPath("mtr", "textures/block/white.png");
	private final int proceedColor;
	private final boolean redOnTop;

	public RenderTunnelSignalLight(boolean redOnTop, int proceedColor) {
		super(16, 2);
		this.proceedColor = proceedColor;
		this.redOnTop = redOnTop;
	}

	@Override
	public void render(T entity, PoseStack poseStack, MultiBufferSource bufferSource, ClientLevel level, LocalPlayer player,
			float tickDelta, int packedLight, int packedOverlay) {
		if (entity instanceof TunnelSignalBlock.TunnelSignalBlockEntity tunnel && !tunnel.isSignal()) return;
		super.render(entity, poseStack, bufferSource, level, player, tickDelta, packedLight, packedOverlay);
	}

	@Override
	protected void render(StoredMatrixTransformations storedMatrixTransformations, T entity, ClientLevel level, float tickDelta, int packedLight, int occupiedAspect, boolean isBackSide) {
		final float y = (occupiedAspect > 0) == redOnTop ? 0.25F : 0.4375F;
		MainRenderer.scheduleRender(WHITE, false, QueuedRenderLayer.LIGHT, (poseStack, vertexConsumer, offset) -> {
			storedMatrixTransformations.transform(poseStack, offset);
			IDrawing.drawTexture(poseStack, vertexConsumer, -0.25F, y, 0.3125F, -0.0625F, y + 0.1875F, 0.3125F, Direction.UP, occupiedAspect > 0 ? 0xFFFF0000 : proceedColor, LightTexture.FULL_BRIGHT);
			poseStack.popPose();
		});
	}
}
