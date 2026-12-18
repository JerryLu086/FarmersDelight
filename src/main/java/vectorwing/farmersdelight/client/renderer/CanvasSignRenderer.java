package vectorwing.farmersdelight.client.renderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer.SignModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FastColor;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import vectorwing.farmersdelight.common.block.entity.CanvasSignBlockEntity;
import vectorwing.farmersdelight.common.block.state.CanvasSign;
import vectorwing.farmersdelight.common.registry.ModAtlases;

import java.util.List;

public class CanvasSignRenderer implements BlockEntityRenderer<CanvasSignBlockEntity> {
	public static final float TEXT_LINE_HEIGHT = 10;
	public static final float TEXT_VERTICAL_OFFSET = 19;
	private static final int OUTLINE_RENDER_DISTANCE = Mth.square(16);

	private final SignModel signModel;
	private final Font font;

	public CanvasSignRenderer(BlockEntityRendererProvider.Context context) {
		this.signModel = new SignRenderer.SignModel(context.bakeLayer(ModelLayers.createSignModelName(WoodType.SPRUCE)));
		this.font = context.getFont();
	}

	@Override
	public void render(CanvasSignBlockEntity sign, float partialTick, PoseStack poseStack,
					   MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
		BlockState state = sign.getBlockState();
		poseStack.pushPose();
		SignRenderer.SignModel model = signModel;

		if (state.getBlock() instanceof StandingSignBlock) {
			poseStack.translate(0.5D, 0.5D, 0.5D);
			float f1 = -((float) (state.getValue(StandingSignBlock.ROTATION) * 360) / 16.0F);
			poseStack.mulPose(Vector3f.YP.rotationDegrees(f1));
			model.stick.visible = true;
		} else {
			poseStack.translate(0.5D, 0.5D, 0.5D);
			float f4 = -state.getValue(WallSignBlock.FACING).toYRot();
			poseStack.mulPose(Vector3f.YP.rotationDegrees(f4));
			poseStack.translate(0.0D, -0.3125D, -0.4375D);
			model.stick.visible = false;
		}

		poseStack.pushPose();
		float rootScale = 0.6666667F;
		poseStack.scale(rootScale, -rootScale, -rootScale);
		DyeColor color = null;
		if (state.getBlock() instanceof CanvasSign canvasSign) {
			color = canvasSign.getBackgroundColor();
		}
		Material material = ModAtlases.getCanvasSignMaterial(color);
		VertexConsumer vertexConsumer = material.buffer(bufferSource, model::renderType);
		model.root.render(poseStack, vertexConsumer, packedLight, packedOverlay);
		poseStack.popPose();
		float textScale = 0.010416667F;
		poseStack.translate(0.0D, 0.33333334F, 0.046666667F);
		poseStack.scale(textScale, -textScale, textScale);
		FormattedCharSequence[] formattedCharSequences = sign.getRenderMessages(Minecraft.getInstance().isTextFilteringEnabled(), (component) -> {
			List<FormattedCharSequence> list = this.font.split(component, 90);
			return list.isEmpty() ? FormattedCharSequence.EMPTY : list.get(0);
		});

		int darkColor;
		int baseColor;
		boolean hasOutline;
		int light;
		if (sign.hasGlowingText()) {
			darkColor = getDarkColor(sign, true);
			baseColor = sign.getColor().getTextColor();
			hasOutline = isOutlineVisible(sign.getBlockPos(), baseColor);
			light = 15728880;
		} else {
			darkColor = getDarkColor(sign, false);
			baseColor = darkColor;
			hasOutline = false;
			light = packedLight;
		}

		for (int i1 = 0; i1 < 4; ++i1) {
			FormattedCharSequence formattedCharSequence = formattedCharSequences[i1];
			float x = (float) (-this.font.width(formattedCharSequence) / 2);
			float y = i1 * TEXT_LINE_HEIGHT - TEXT_VERTICAL_OFFSET;
			if (hasOutline) {
				this.font.drawInBatch8xOutline(formattedCharSequence, x, y, baseColor, darkColor, poseStack.last().pose(), bufferSource, light);
			} else {
				this.font.drawInBatch(formattedCharSequence, x, y, baseColor, false, poseStack.last().pose(), bufferSource, false, 0, light);
			}
		}

		poseStack.popPose();
	}

	public static boolean isOutlineVisible(BlockPos pos, int textColor) {
		if (textColor == DyeColor.BLACK.getTextColor()) {
			return true;
		} else {
			Minecraft minecraft = Minecraft.getInstance();
			LocalPlayer localPlayer = minecraft.player;
			if (localPlayer != null && minecraft.options.getCameraType().isFirstPerson() && localPlayer.isScoping()) {
				return true;
			} else {
				Entity entity = minecraft.getCameraEntity();
				return entity != null && entity.distanceToSqr(Vec3.atCenterOf(pos)) < (double) OUTLINE_RENDER_DISTANCE;
			}
		}
	}

	protected static int getDarkColor(SignBlockEntity sign, boolean isOutlineVisible) {
		int textColor = sign.getColor().getTextColor();
		if (textColor == DyeColor.BLACK.getTextColor() && sign.hasGlowingText()) {
			return -988212;
		} else {
			double brightness = isOutlineVisible ? 0.4D : 0.6D;
			int red = (int) ((double) FastColor.ARGB32.red(textColor) * brightness);
			int green = (int) ((double) FastColor.ARGB32.green(textColor) * brightness);
			int blue = (int) ((double) FastColor.ARGB32.blue(textColor) * brightness);
			return FastColor.ARGB32.color(0, red, green, blue);
		}
	}
}
