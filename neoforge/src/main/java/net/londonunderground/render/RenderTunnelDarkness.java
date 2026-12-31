package net.londonunderground.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.londonunderground.block.TunnelDarknessBlock;
import net.londonunderground.block.TunnelDarknessBlock.DarknessEntity;
import net.londonunderground.init.MainNeoForge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import org.mtr.render.MainRenderer;
import org.mtr.render.QueuedRenderLayer;
import org.mtr.render.StoredMatrixTransformations;

public final class RenderTunnelDarkness implements BlockEntityRenderer<DarknessEntity> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MainNeoForge.MOD_ID, "textures/block/tunnel_darkness.png");
	private static final int VIEW_DISTANCE = 64;
	private final ModelPart model;

	public RenderTunnelDarkness() {
		MeshDefinition mesh = new MeshDefinition();
		mesh.getRoot().addOrReplaceChild("darkness", CubeListBuilder.create().texOffs(0, 0).addBox(0, 0, 0, 16, 16, 16), PartPose.ZERO);
		model = LayerDefinition.create(mesh, 16, 16).bakeRoot();
	}

	@Override
	public void render(DarknessEntity entity, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
		final LocalPlayer player = Minecraft.getInstance().player;
		if (player == null) {
			return;
		}

		final BlockPos pos = entity.getBlockPos();
		if (!player.isHolding(stack -> Block.byItem(stack.getItem()) instanceof TunnelDarknessBlock)) {
			if (pos.distSqr(player.blockPosition()) < VIEW_DISTANCE * VIEW_DISTANCE) {
				return;
			}
		}

		final StoredMatrixTransformations storedMatrixTransformations = new StoredMatrixTransformations(pos.getX(), pos.getY(), pos.getZ());
		MainRenderer.scheduleRender(TEXTURE, false, QueuedRenderLayer.EXTERIOR, (poseStack, vertexConsumer, offset) -> {
			storedMatrixTransformations.transform(poseStack, offset);
			model.render(poseStack, vertexConsumer, light, overlay);
			poseStack.popPose();
		});
	}

	@Override
	public boolean shouldRenderOffScreen(DarknessEntity entity) {
		return true;
	}

	@Override
	public int getViewDistance() {
		return 512;
	}

	@Override
	public boolean shouldRender(DarknessEntity entity, Vec3 cameraPos) {
		return true;
	}
}
