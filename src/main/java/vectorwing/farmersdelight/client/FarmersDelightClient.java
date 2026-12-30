package vectorwing.farmersdelight.client;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.event.client.ClientSpriteRegistryCallback;
import net.fabricmc.fabric.api.event.client.ClientSpriteRegistryCallback.Registry;
import vectorwing.farmersdelight.client.gui.CookingPotScreen;
import vectorwing.farmersdelight.client.gui.CookingPotTooltip;
import vectorwing.farmersdelight.client.gui.CookingPotTooltip.CookingPotTooltipComponent;
import vectorwing.farmersdelight.client.particle.SparkleParticle;
import vectorwing.farmersdelight.client.particle.StarParticle;
import vectorwing.farmersdelight.client.particle.SteamParticle;
import vectorwing.farmersdelight.client.renderer.*;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.block.entity.StoveBlockEntity;
import vectorwing.farmersdelight.common.block.entity.container.CookingPotMenu;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.registry.*;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;

public class FarmersDelightClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

		registerRenderers();
		registerParticles();

		ClientSpriteRegistryCallback.event(InventoryMenu.BLOCK_ATLAS).register(FarmersDelightClient::registerInventorySprites);
		ClientSpriteRegistryCallback.event(Sheets.SIGN_SHEET).register(FarmersDelightClient::registerCanvasSignSprites);

		TooltipComponentCallback.EVENT.register(FarmersDelightClient::registerCustomTooltipRenderers);
		ItemTooltipCallback.EVENT.register(FarmersDelightClient::addExtraToolTips);

		MenuScreens.register(ModMenuTypes.COOKING_POT.get(), CookingPotScreen::new);
		BuiltinItemRendererRegistry.INSTANCE.register(ModItems.SKILLET.get(), new SkilletItemRenderer());

		ItemProperties.register(ModItems.SKILLET.get(), new ResourceLocation("cooking"),
			(stack, world, entity, s) -> ItemStack.of(stack.getOrCreateTag().getCompound(SkilletItem.SKILLET_INGREDIENT)).isEmpty() ? 0 : 1);

        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
			ModBlocks.TOMATO_CROP_ON_ROPE.get(),
			ModBlocks.SKILLET.get(),
			ModBlocks.BROWN_MUSHROOM_COLONY.get(),
			ModBlocks.RED_MUSHROOM_COLONY.get(),
			ModBlocks.BUDDING_TOMATO_CROP.get(),
			ModBlocks.CABBAGE_CROP.get(),
			ModBlocks.CUTTING_BOARD.get(),
			ModBlocks.ONION_CROP.get(),
			ModBlocks.WILD_CABBAGES.get(),
			ModBlocks.WILD_BEETROOTS.get(),
			ModBlocks.WILD_CARROTS.get(),
			ModBlocks.WILD_ONIONS.get(),
			ModBlocks.WILD_POTATOES.get(),
			ModBlocks.WILD_RICE.get(),
			ModBlocks.WILD_TOMATOES.get(),
			ModBlocks.RICE_CROP.get(),
			ModBlocks.TOMATO_CROP.get(),
			ModBlocks.RICE_CROP_PANICLES.get(),
			ModBlocks.ROAST_CHICKEN_BLOCK.get(),
			ModBlocks.SANDY_SHRUB.get(),
			ModBlocks.ROPE.get(),
			ModBlocks.CANVAS_RUG.get(),
			ModBlocks.COOKING_POT.get(),
			ModBlocks.SAFETY_NET.get(),
			ModBlocks.GLEAMING_SALAD_BLOCK.get(),
			ModBlocks.ROPE_FENCE.get(),
			ModBlocks.ROPE_FENCE_GATE.get());
    }

	public static void registerRenderers() {
		EntityRendererRegistry.register(ModEntityTypes.ROTTEN_TOMATO.get(), ThrownItemRenderer::new);
		BlockEntityRendererRegistry.register(ModBlockEntityTypes.STOVE.get(), DefaultStoveRenderer<StoveBlockEntity>::new);
		BlockEntityRendererRegistry.register(ModBlockEntityTypes.CUTTING_BOARD.get(), CuttingBoardRenderer::new);
		BlockEntityRendererRegistry.register(ModBlockEntityTypes.CANVAS_SIGN.get(), CanvasSignRenderer::new);
		BlockEntityRendererRegistry.register(ModBlockEntityTypes.SKILLET.get(), SkilletRenderer::new);
	}

	public static void registerParticles() {
		ParticleFactoryRegistry.getInstance().register(ModParticleTypes.STAR.get(), StarParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(ModParticleTypes.STEAM.get(), SteamParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(ModParticleTypes.SPARKLE.get(), SparkleParticle.Factory::new);
	}

	public static void registerInventorySprites(TextureAtlas atlasTexture, Registry registry) {
		registry.register(CookingPotMenu.EMPTY_CONTAINER_SLOT_BOWL);
	}

	public static void registerCanvasSignSprites(TextureAtlas atlasTexture, Registry registry) {
		registry.register(ModAtlases.BLANK_CANVAS_SIGN_MATERIAL.texture());
		for (var sprite : ModAtlases.DYED_CANVAS_SIGN_MATERIALS.values()) {
			registry.register(sprite.texture());
		}
	}

	public static ClientTooltipComponent registerCustomTooltipRenderers(TooltipComponent data) {
		if (data instanceof CookingPotTooltipComponent)
			return new CookingPotTooltip((CookingPotTooltip.CookingPotTooltipComponent) data);
		return null;
	}

	public static void addExtraToolTips(ItemStack stack, TooltipFlag context, List<Component> lines) {
		Item food = stack.getItem();

		if (food.equals(Items.PUMPKIN_PIE))
			lines.add(Configuration.ENABLE_PUMPKIN_PIE_SNEAK_TO_PLACE.get() ? TextUtils.PLACEABLE_SNEAKING : TextUtils.PLACEABLE);

		if (!Configuration.ENABLE_VANILLA_SOUP_EXTRA_EFFECTS.get() || !Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get())
			return;

		FoodProperties soupEffects = FoodValues.VANILLA_SOUP_EFFECTS.get(food);

		if (soupEffects != null) {
			for (var effect : soupEffects.getEffects()) {
				var instance = effect.getFirst();
				MutableComponent effectText = new TranslatableComponent(instance.getDescriptionId());
				if (instance.getDuration() > 20)
					effectText = new TranslatableComponent("potion.withDuration", effectText, MobEffectUtil.formatDuration(instance, 1));
				lines.add(effectText.withStyle(instance.getEffect().getCategory().getTooltipFormatting()));
			}
		}
	}
}
