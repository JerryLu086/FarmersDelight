package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.GameRules;
import com.mojang.blaze3d.systems.RenderSystem;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModEffects;

import org.jetbrains.annotations.NotNull;
import java.util.Random;

import static vectorwing.farmersdelight.lib.Mods.*;


/**
 * Credits to squeek502 (AppleSkin) for the implementation reference!
 * <a href="https://www.curseforge.com/minecraft/mc-mods/appleskin">...</a>
 */
public class HUDOverlays {
	public static int foodIconsOffset = 39;
	private static final ResourceLocation MOD_ICONS_TEXTURE = FARMERS_DELIGHT.path("textures/gui/fd_icons.png");

	public static abstract class BaseOverlay implements LayeredDraw.Layer
	{
		public abstract void render(Minecraft mc, Player player, GuiGraphics guiGraphics, int left, int right, int top, int guiTicks);

		@Override
		public final void render(@NotNull GuiGraphics guiGraphics, @NotNull DeltaTracker deltaTracker) {
			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.player == null || !shouldRenderOverlay(minecraft, minecraft.player, guiGraphics, minecraft.gui.getGuiTicks()))
				return;

			int top = guiGraphics.guiHeight();
			int left = guiGraphics.guiWidth() / 2 - 91; // left of health bar
			int right = guiGraphics.guiWidth() / 2 + 91; // right of food bar

			render(minecraft, minecraft.player, guiGraphics, left, right, top, minecraft.gui.getGuiTicks());
		}

		public boolean shouldRenderOverlay(Minecraft minecraft, Player player, GuiGraphics guiGraphics, int guiTicks) {
			return !minecraft.options.hideGui && minecraft.gameMode != null && minecraft.gameMode.canHurtPlayer();
		}
	}

	public static class NourishmentOverlay extends BaseOverlay {
		public static final ResourceLocation ID = FARMERS_DELIGHT.path("nourishment");

		// Refabricated
		public static final NourishmentOverlay INSTANCE = new NourishmentOverlay();

		@Override
		public void render(Minecraft minecraft, Player player, GuiGraphics guiGraphics, int left, int right, int top, int guiTicks) {
			FoodData stats = player.getFoodData();

			boolean isPlayerHealingWithSaturation =
				player.level.getGameRules().getBoolean(GameRules.RULE_NATURAL_REGENERATION)
					&& player.isHurt() && stats.getSaturationLevel() > 0.0;

			if (player.getEffect(ModEffects.NOURISHMENT.value()) != null) {
				drawNourishmentOverlay(stats, minecraft, guiGraphics, right, top - foodIconsOffset, isPlayerHealingWithSaturation);
			}
		}

		@Override
		public boolean shouldRenderOverlay(Minecraft mc, Player player, GuiGraphics guiGraphics, int guiTicks) {
			if (!super.shouldRenderOverlay(mc, player, guiGraphics, guiTicks))
				return false;

			return Configuration.ENABLE_NOURISHMENT_HUNGER_OVERLAY.get();
		}
	}

	public static void drawNourishmentOverlay(FoodData foodData, Minecraft minecraft, GuiGraphics graphics, int right, int top, boolean naturalHealing) {
		float saturation = foodData.getSaturationLevel();
		int foodLevel = foodData.getFoodLevel();
		int ticks = minecraft.gui.getGuiTicks();
		Random rand = new Random();
		rand.setSeed(ticks * 312871L);

		RenderSystem.enableBlend();

		for (int j = 0; j < 10; ++j) {
			int x = right - j * 8 - 9;
			int y = top;

			if (saturation <= 0.0F && ticks % (foodLevel * 3 + 1) == 0) {
				y = top + (rand.nextInt(3) - 1);
			}

			// Background texture
			graphics.blit(MOD_ICONS_TEXTURE, x, y, 0, 0, 9, 9);

			float effectiveHungerOfBar = (foodData.getFoodLevel()) / 2.0F - j;
			int naturalHealingOffset = naturalHealing ? 18 : 0;

			// Gilded hunger icons
			if (effectiveHungerOfBar >= 1)
				graphics.blit(MOD_ICONS_TEXTURE, x, y, 18 + naturalHealingOffset, 0, 9, 9);
			else if (effectiveHungerOfBar >= .5)
				graphics.blit(MOD_ICONS_TEXTURE, x, y, 9 + naturalHealingOffset, 0, 9, 9);
		}

		RenderSystem.disableBlend();
	}
}
