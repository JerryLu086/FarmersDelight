package vectorwing.farmersdelight.client.event;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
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
import vectorwing.farmersdelight.common.registry.*;

public class ClientSetupEvents {

	public static void init() {
		ItemProperties.register(ModItems.SKILLET.get(), new ResourceLocation("cooking"),
			(stack, world, entity, s) -> ItemStack.of(stack.getOrCreateTag().getCompound(ModDataComponents.SKILLET_INGREDIENT)).isEmpty() ? 0 : 1);
	}

    public static ClientTooltipComponent registerCustomTooltipRenderers(TooltipComponent data) {
        if (data instanceof CookingPotTooltipComponent)
            return new CookingPotTooltip((CookingPotTooltip.CookingPotTooltipComponent) data);
        return null;
    }

    public static void onRegisterRenderers() {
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
