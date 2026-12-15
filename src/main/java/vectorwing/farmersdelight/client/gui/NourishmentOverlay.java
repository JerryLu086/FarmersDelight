package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.GameRules;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.Random;

import static vectorwing.farmersdelight.lib.Mods.*;

public class NourishmentOverlay {

	private static final ResourceLocation MOD_ICONS_TEXTURE = FARMERS_DELIGHT.path("textures/gui/fd_icons.png");

	public static void render(GuiComponent gui, PoseStack pose, Minecraft mc, Player player) {

		if (!Configuration.ENABLE_NOURISHMENT_HUNGER_OVERLAY.get())
			return;

		if (player.getEffect(ModEffects.NOURISHMENT.value()) == null)
			return;

		FoodData food = player.getFoodData();
		boolean naturalHealing = player.level.getGameRules().getBoolean(GameRules.RULE_NATURAL_REGENERATION)
									 && player.isHurt() && food.getSaturationLevel() > 0.0;

		float saturation = food.getSaturationLevel();
		int foodLevel = food.getFoodLevel();
		int ticks = mc.gui.getGuiTicks();
		Random random = new Random();
		random.setSeed(ticks * 312871L);

		int top = mc.getWindow().getGuiScaledHeight() - 39; // o
		int right = mc.getWindow().getGuiScaledWidth() / 2 + 91; // n

		RenderSystem.setShaderTexture(0, MOD_ICONS_TEXTURE);
		RenderSystem.enableBlend();

		for (int i = 0; i < 10; i++) {
			int x = right - i * 8 - 9;
			int y = top;

			if (saturation <= 0.0F && ticks % (foodLevel * 3 + 1) == 0) {
				y = top + (random.nextInt(3) - 1);
			}

			// Background texture
			gui.blit(pose, x, y, 0, 0, 9, 9);

			float effectiveHungerOfBar = foodLevel / 2.0F - i;
			int naturalHealingOffset = naturalHealing ? 18 : 0;

			// Gilded hunger icons
			if (effectiveHungerOfBar >= 1)
				gui.blit(pose, x, y, 18 + naturalHealingOffset, 0, 9, 9);
			else if (effectiveHungerOfBar >= .5)
				gui.blit(pose, x, y, 9 + naturalHealingOffset, 0, 9, 9);
		}

		RenderSystem.disableBlend();
		RenderSystem.setShaderTexture(0, GuiComponent.GUI_ICONS_LOCATION);
	}
}
