package vectorwing.farmersdelight.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import vectorwing.farmersdelight.common.block.StoveBlock;
import vectorwing.farmersdelight.common.block.entity.AbstractStoveBlockEntity;

public class DefaultStoveRenderer<T extends AbstractStoveBlockEntity> implements BlockEntityRenderer<T> {
	private static final float SIZE = 0.375F;

	public DefaultStoveRenderer(BlockEntityRendererProvider.Context context) {}

	@Override
	public void render(T stove, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
		Direction direction = stove.getBlockState().getValue(StoveBlock.FACING).getOpposite();

		var items = stove.getItems();
		int posLong = (int) stove.getBlockPos().asLong();

		for (int i = 0; i < items.getSlotCount(); ++i) {
			ItemStack stoveStack = items.getStackInSlot(i);
			if (stoveStack.isEmpty()) continue;

			poseStack.pushPose();

			// Center item above the stove
			poseStack.translate(0.5D, 1.02D, 0.5D);

			// Rotate item to face the stove's front side
			float f = -direction.toYRot();
			poseStack.mulPose(Vector3f.YP.rotationDegrees(f));

			// Rotate item flat on the stove. Use X and Y from now on
			poseStack.mulPose(Vector3f.XP.rotationDegrees(90.0F));

			// Neatly align items according to their index
			Vec2 itemOffset = stove.getStoveItemOffset(i);
			poseStack.translate(itemOffset.x, itemOffset.y, 0.0D);

			// Resize the items
			poseStack.scale(SIZE, SIZE, SIZE);

			Minecraft.getInstance()
					 .getItemRenderer()
					 .renderStatic(
						 stoveStack,
						 TransformType.FIXED,
						 LevelRenderer.getLightColor(
							 stove.getLevel(),
							 stove.getBlockPos().above()),
						 packedOverlay,
						 poseStack,
						 buffer,
						 posLong + i);

			poseStack.popPose();
		}
	}
}