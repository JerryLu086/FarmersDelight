package vectorwing.farmersdelight.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry.DynamicItemRenderer;
import vectorwing.farmersdelight.common.item.SkilletItem;

public class SkilletItemRenderer implements DynamicItemRenderer {

    public SkilletItemRenderer() {}

	@Override
	public void render(ItemStack stack, TransformType mode, PoseStack pose, MultiBufferSource buffer, int packedLight, int packedOverlay) {

		var item = (BlockItem) stack.getItem();
		var state = item.getBlock().defaultBlockState();
		var mc = Minecraft.getInstance();
		CompoundTag tag = stack.getOrCreateTag();
		ItemStack cookingStack = ItemStack.of(tag.getCompound(SkilletItem.SKILLET_INGREDIENT));

		float animation = 0;

		// TODO: Not so sure about this, think twice I guess?
		if (mode == TransformType.THIRD_PERSON_LEFT_HAND || mode == TransformType.THIRD_PERSON_RIGHT_HAND) {
			pose.translate(0.5, 1 / 16f, 1.5);
			pose.mulPose(Vector3f.XN.rotationDegrees(30));
			pose.translate(-0.5, -1 / 16f, -1.5);
		}

		if (!cookingStack.isEmpty()) {
			pose.pushPose();
			pose.translate(0.5, 1 / 16f, 0.5);

			long gameTime = mc.level.getGameTime();
			// I feel like this might not be needed? It just checks getByte != 0, which just falls back to 0 by default if the key is not there.
			boolean flip = tag.contains(SkilletItem.SKILLET_FLIPPED) && tag.getBoolean(SkilletItem.SKILLET_FLIPPED);
			if (tag.contains(SkilletItem.SKILLET_FLIP_TIMESTAMP) && mode != TransformType.GUI) {
				long time = tag.getLong(SkilletItem.SKILLET_FLIP_TIMESTAMP);
				float partialTicks = mc.getFrameTime();
				animation = ((gameTime - time) + partialTicks) / SkilletItem.FLIP_TIME;
				animation = Mth.clamp(animation, 0, 1);
				float maxH = 0.4F;
				pose.translate(0, maxH * Mth.sin(animation * Mth.PI), 0);
				float rotationAnimation = flip ? animation + 1.0F : animation;
				pose.mulPose(Vector3f.XP.rotationDegrees(180 * rotationAnimation));
			} else {
				pose.mulPose(Vector3f.XP.rotationDegrees(flip && mode != TransformType.GUI ? 180 : 0));
			}

			pose.mulPose(Vector3f.XP.rotationDegrees(90));
			pose.scale(0.5F, 0.5F, 0.5F);

			mc.getItemRenderer()
			  .renderStatic(
				  cookingStack,
				  TransformType.FIXED,
				  packedLight,
				  packedOverlay,
				  pose,
				  buffer,
				  0);

			pose.popPose();
		}

		pose.pushPose();

		if (animation != 0 && mode.firstPerson()) {
			pose.translate(0, 0, 1);
			pose.mulPose(Vector3f.XN.rotationDegrees(Mth.sin(animation * Mth.TWO_PI) * 15));
			pose.translate(0F, 0, -1);
			pose.translate(0, 0, -Mth.sin(animation * Mth.PI) * 0.2);
		}
		renderBlockWithFoil(mc, stack, state, pose, buffer, packedLight, packedOverlay);
		pose.popPose();
	}

	private void renderBlockWithFoil(Minecraft mc, ItemStack skilletStack, BlockState state, PoseStack pose,
									 MultiBufferSource buffer, int packedLight, int packedOverlay) {
		BlockRenderDispatcher blockRenderer = mc.getBlockRenderer();
		BakedModel bakedModel = blockRenderer.getBlockModel(state);
		int i = mc.getBlockColors().getColor(state, null, null, 0);
		float r = (i >> 16 & 0xFF) / 255.0F;
		float g = (i >> 8 & 0xFF) / 255.0F;
		float b = (i & 0xFF) / 255.0F;
		blockRenderer.getModelRenderer().renderModel(pose.last(),
			ItemRenderer.getFoilBuffer(buffer, ItemBlockRenderTypes.getRenderType(state, false), true, skilletStack.hasFoil()),
			state, bakedModel, r, g, b, packedLight, packedOverlay);
	}
}
