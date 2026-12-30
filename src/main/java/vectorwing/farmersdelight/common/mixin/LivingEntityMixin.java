package vectorwing.farmersdelight.common.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import vectorwing.farmersdelight.common.extensions.LivingEntityExtension;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.item.SkilletItem;
import vectorwing.farmersdelight.common.item.enchantment.BackstabbingEnchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements LivingEntityExtension {
	@Unique protected boolean fd$isCooking;

    @ModifyVariable(method = "hurt", at = @At("HEAD"), argsOnly = true)
    private float fd$onHurt(float original, DamageSource source) {
        if (original > 0) {
            SkilletItem.SkilletEvents.playSkilletAttackSound((LivingEntity)(Object) this, source);
            // You'd be multiplying with 0 if you were to do this with any value <= 0.
            return BackstabbingEnchantment.BackstabbingEvent.onKnifeBackstab((LivingEntity)(Object) this, source, original);
        }
        return original;
    }

    @ModifyVariable(method = "knockback", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private double fd$handleKnifeKnockback(double strength) {
        return KnifeItem.KnifeEvents.onKnifeKnockback(strength, (LivingEntity)(Object)this);
    }

	@Override
	public boolean fd$isCooking() {
		return this.fd$isCooking;
	}

	@Override
	public void fd$setCooking(boolean isCooking) {
		this.fd$isCooking = isCooking;
	}
}