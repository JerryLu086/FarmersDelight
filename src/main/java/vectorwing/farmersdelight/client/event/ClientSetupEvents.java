package vectorwing.farmersdelight.client.event;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.event.client.ClientSpriteRegistryCallback;
import net.fabricmc.fabric.api.event.client.ClientSpriteRegistryCallback.Registry;
import vectorwing.farmersdelight.client.gui.CookingPotTooltip;
import vectorwing.farmersdelight.client.gui.CookingPotTooltip.CookingPotTooltipComponent;
import vectorwing.farmersdelight.client.particle.SparkleParticle;
import vectorwing.farmersdelight.client.particle.StarParticle;
import vectorwing.farmersdelight.client.particle.SteamParticle;
import vectorwing.farmersdelight.client.renderer.CanvasSignRenderer;
import vectorwing.farmersdelight.client.renderer.CuttingBoardRenderer;
import vectorwing.farmersdelight.client.renderer.DefaultStoveRenderer;
import vectorwing.farmersdelight.client.renderer.SkilletRenderer;
import vectorwing.farmersdelight.common.block.entity.StoveBlockEntity;
import vectorwing.farmersdelight.common.block.entity.container.CookingPotMenu;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.registry.*;

public class ClientSetupEvents {

	public static void init() {
		registerRenderers();
		registerParticles();
		ClientSpriteRegistryCallback.event(InventoryMenu.BLOCK_ATLAS).register(ClientSetupEvents::registerInventorySprites);
		ClientSpriteRegistryCallback.event(Sheets.SIGN_SHEET).register(ClientSetupEvents::registerCanvasSignSprites);
		TooltipComponentCallback.EVENT.register(ClientSetupEvents::registerCustomTooltipRenderers);
		ItemProperties.register(ModItems.SKILLET.get(), new ResourceLocation("cooking"),
			(stack, world, entity, s) -> ItemStack.of(stack.getOrCreateTag().getCompound(SkilletItem.SKILLET_INGREDIENT)).isEmpty() ? 0 : 1);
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

	// FIXME
    public static ClientTooltipComponent registerCustomTooltipRenderers(TooltipComponent data) {
        if (data instanceof CookingPotTooltipComponent)
            return new CookingPotTooltip((CookingPotTooltip.CookingPotTooltipComponent) data);
        return null;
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
}
