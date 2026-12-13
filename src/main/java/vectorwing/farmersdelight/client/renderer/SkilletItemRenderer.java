package vectorwing.farmersdelight.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry.DynamicItemRenderer;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.registry.ModDataComponents;

public class SkilletItemRenderer implements DynamicItemRenderer {

    public SkilletItemRenderer() {}

	@Override
	public void render(ItemStack stack, TransformType mode, PoseStack pose, MultiBufferSource buffer, int packedLight, int packedOverlay) {

		var item = (BlockItem) stack.getItem();
		var state = item.getBlock().defaultBlockState();
		var mc = Minecraft.getInstance();
		CompoundTag tag = stack.getOrCreateTag();
		ItemStack cookingStack = ItemStack.of(tag.getCompound(SkilletItem.TAG_KEY_SKILLET_COOKING));

		float animation = 0;

		if (!cookingStack.isEmpty()) {
			pose.pushPose();
			pose.translate(0.5, 1 / 16f, 0.5);

			long gameTime = mc.level.getGameTime();
			if (tag.contains(ModDataComponents.SKILLET_FLIP_TIMESTAMP.get()) && mode != TransformType.GUI) {
				long time = tag.get(ModDataComponents.SKILLET_FLIP_TIMESTAMP.get());
				float partialTicks = mc.getFrameTime();
				animation = ((gameTime - time) + partialTicks) / SkilletItem.FLIP_TIME;
				animation = Mth.clamp(animation, 0, 1);
				float maxH = 0.4F;
				pose.translate(0, maxH * Mth.sin(animation * Mth.PI), 0);
				float rotationAnimation = tag.getBoolean(ModDataComponents.SKILLET_FLIPPED.get(), false) ? animation + 1.0F : animation;
				pose.mulPose(Vector3f.XP.rotationDegrees(180 * rotationAnimation));
			} else {
				pose.mulPose(Vector3f.XP.rotationDegrees(tag.getBoolean(ModDataComponents.SKILLET_FLIPPED.get(), false) ? 180 : 0));
			}

			pose.mulPose(Vector3f.XP.rotationDegrees(90));
			pose.scale(0.5F, 0.5F, 0.5F);

			if (mode != TransformType.GUI)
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
		mc.getBlockRenderer().renderSingleBlock(state, pose, buffer, packedLight, packedOverlay);

		pose.popPose();
	}
}
