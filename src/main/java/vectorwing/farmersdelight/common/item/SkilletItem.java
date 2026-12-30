package vectorwing.farmersdelight.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.SkilletBlock;
import vectorwing.farmersdelight.common.block.entity.SkilletBlockEntity;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.registry.ModSounds;
import vectorwing.farmersdelight.common.utility.ClientRenderUtils;
import vectorwing.farmersdelight.common.utility.GameplayUtils;
import vectorwing.farmersdelight.common.utility.RecipeUtils;
import vectorwing.farmersdelight.common.utility.TextUtils;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class SkilletItem extends BlockItem {
    public static final float FLIP_TIME = 12;

	public static final Tiers SKILLET_TIER = Tiers.IRON;
	private final Multimap<Attribute, AttributeModifier> toolAttributes;
	protected static final UUID FD_ATTACK_KNOCKBACK_UUID = UUID.fromString("e56350e0-8756-464d-92f9-54289ab41e0a");

	public static final String COOKING_TIME_LENGTH = "CookingTimeLength";
	public static final String SKILLET_INGREDIENT = "SkilletIngredient";
	public static final String SKILLET_FLIP_TIMESTAMP = "SkilletFlipTimestamp";
	public static final String SKILLET_FLIPPED = "SkilletFlipped";

	public SkilletItem(Block block, Item.Properties properties) {
		super(block, properties.durability(SKILLET_TIER.getUses()));
		float attackDamage = 5.0F + SKILLET_TIER.getAttackDamageBonus();
		ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
		builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", attackDamage, AttributeModifier.Operation.ADDITION));
		builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", -3.1F, AttributeModifier.Operation.ADDITION));
		builder.put(Attributes.ATTACK_KNOCKBACK, new AttributeModifier(FD_ATTACK_KNOCKBACK_UUID, "Tool modifier", 1.0F, AttributeModifier.Operation.ADDITION));
		this.toolAttributes = builder.build();
	}

	@Override
	public boolean allowNbtUpdateAnimation(Player player, InteractionHand hand, ItemStack oldStack, ItemStack newStack) {
		var oldTag = oldStack.getOrCreateTag();
		var newTag = newStack.getOrCreateTag();
		if (!compareNbt(oldTag, newTag, SKILLET_FLIP_TIMESTAMP) ||
			!compareNbt(oldTag, newTag, COOKING_TIME_LENGTH) ||
			!compareNbt(oldTag, newTag, SKILLET_INGREDIENT)) {
			return false;
		}
		return super.allowNbtUpdateAnimation(player, hand, oldStack, newStack);
	}

	// Refabricated: Slightly more readable way of handling what FD does.
	@SuppressWarnings("DataFlowIssue")
	private static boolean compareNbt(CompoundTag oldTag, CompoundTag newTag, String name) {
		if (!oldTag.contains(name) || !newTag.contains(name))
			return false;

		return oldTag.get(name).equals(newTag.get(name));
	}

	public static class SkilletEvents {
		/*
		 This is modfiied before the player loses their attack power, and is unmodified as soon as the Skillet sound is played.
		 This doesn't exist on Forge because they moved the resetting of attack power to after the events are fired.
		 */
		public static float attackPower = 0.0F;

		public static void playSkilletAttackSound(LivingEntity entity, DamageSource source) {
			Entity attacker = source.getDirectEntity();

			if (!(attacker instanceof LivingEntity livingEntity)) return;
			if (!livingEntity.getItemInHand(InteractionHand.MAIN_HAND).is(ModItems.SKILLET.get())) return;

			float pitch = 0.9F + (livingEntity.getRandom().nextFloat() * 0.2F);
			//cant use player.playSound as that one expects to be called on both side to work.
			Level level = livingEntity.level;
			SoundSource soundSource = livingEntity.getSoundSource();
			if (livingEntity instanceof Player && attackPower <= 0.8F) {
				level.playSound(null, livingEntity, ModSounds.ITEM_SKILLET_ATTACK_WEAK.get(), soundSource, 0.8F, 0.9F);
			} else {
				level.playSound(null, livingEntity, ModSounds.ITEM_SKILLET_ATTACK_STRONG.get(), soundSource, 1.0F, pitch);
			}
			attackPower = 0.0F;
		}
	}

	@Override
	public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
		return !player.isCreative();
	}

	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		stack.hurtAndBreak(1, attacker, p -> p.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		return true;
	}

	@Override
	public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag isAdvanced) {
		tooltip.add(TextUtils.PLACEABLE_SNEAKING);
	}

	@Override
	public int getUseDuration(ItemStack stack) {
		CompoundTag tag = stack.getOrCreateTag();
		if (!tag.contains(COOKING_TIME_LENGTH)) {
			Player player = ClientRenderUtils.getClientPlayerHack();
			InteractionHand hand = player.getUsedItemHand();
			InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
			ItemStack ingredientStack = player.getItemInHand(otherHand);
			Optional<CampfireCookingRecipe> recipe = RecipeUtils.getCampfireCookingRecipe(ingredientStack, player.level);
			if (recipe.isPresent()) {
				ItemStack cookingStack = new ItemStack(ingredientStack.getItem());
				tag.put(SKILLET_INGREDIENT, cookingStack.save(new CompoundTag()));
				tag.putInt(COOKING_TIME_LENGTH, recipe.get().getCookingTime());
			}
		}

		int fireAspectLevel = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FIRE_ASPECT, stack);
		return SkilletBlock.getSkilletCookingTime(tag.getInt(COOKING_TIME_LENGTH), fireAspectLevel);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack skilletStack = player.getItemInHand(hand);
		if (GameplayUtils.isPlayerNearHeatSource(player, level)) {
			InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
			ItemStack ingredientStack = player.getItemInHand(otherHand);
			if (skilletStack.getOrCreateTag().contains(SKILLET_INGREDIENT)) {
				player.startUsingItem(hand);
				return InteractionResultHolder.pass(skilletStack);
			}
			if (startCooking(level, player, hand, skilletStack, ingredientStack, true)) {
				return InteractionResultHolder.consume(skilletStack);
			}
		}
		return InteractionResultHolder.pass(skilletStack);
	}

	protected boolean startCooking(Level level, Player player, InteractionHand hand, ItemStack skilletStack, ItemStack ingredientStack, boolean failMessage) {
		Optional<CampfireCookingRecipe> recipe = RecipeUtils.getCampfireCookingRecipe(ingredientStack, level);
		if (recipe.isPresent()) {
			if (player.isUnderWater()) {
				if (failMessage) player.displayClientMessage(TextUtils.item("skillet.underwater"), true);
				return false;
			}
			ItemStack cookingStack = new ItemStack(ingredientStack.getItem());
			CompoundTag tag = skilletStack.getOrCreateTag();
			tag.put(SKILLET_INGREDIENT, cookingStack.save(new CompoundTag()));
			tag.putInt(COOKING_TIME_LENGTH, recipe.get().getCookingTime());
			player.startUsingItem(hand);
			return true;
		} else if (failMessage) {
			player.displayClientMessage(TextUtils.item("skillet.how_to_cook"), true);
		}
		return false;
	}

	@Override
	public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int count) {
		if (entity instanceof Player player) {
			CompoundTag tag = stack.getOrCreateTag();
			if (tag.contains(SKILLET_FLIP_TIMESTAMP)) {
				long flipTimeStamp = tag.getLong(SKILLET_FLIP_TIMESTAMP);
				long l = level.getGameTime() - flipTimeStamp;
				if (l > FLIP_TIME) {
					tag.remove(SKILLET_FLIP_TIMESTAMP);
					tag.putBoolean(SKILLET_FLIPPED, !tag.contains(SKILLET_FLIPPED) || !tag.getBoolean(SKILLET_FLIPPED));
				} else if (level.isClientSide && l == FLIP_TIME - 8) {
					level.playSound(player, entity, ModSounds.BLOCK_SKILLET_ADD_FOOD.get(), SoundSource.PLAYERS, 0.4F, level.random.nextFloat() * 0.2F + 0.9F);
				} else if (level.isClientSide && (level.random.nextInt(50) == 0 && l < FLIP_TIME - 8 || l > FLIP_TIME - 3)) {
					level.playSound(player, entity, ModSounds.BLOCK_SKILLET_SIZZLE.get(), SoundSource.PLAYERS, 0.4F, level.random.nextFloat() * 0.2F + 0.9F);
				}
			} else if (level.isClientSide && level.random.nextInt(50) == 0) {
				level.playSound(player, entity, ModSounds.BLOCK_SKILLET_SIZZLE.get(), SoundSource.PLAYERS, 0.4F, level.random.nextFloat() * 0.2F + 0.9F);
			}
		}
	}

	private void clearSkillet(CompoundTag tag) {
		tag.remove(SKILLET_INGREDIENT);
		tag.remove(COOKING_TIME_LENGTH);
		tag.remove(SKILLET_FLIP_TIMESTAMP);
		tag.remove(SKILLET_FLIPPED);
	}

	// FIXME: Does not work
	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (entity instanceof Player player) {
			CompoundTag tag = stack.getOrCreateTag();
			if (!player.getUseItem().equals(stack)) {
				clearSkillet(tag);
			} else if (!tag.contains(COOKING_TIME_LENGTH)) {
				InteractionHand hand = player.getUsedItemHand();
				InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
				ItemStack ingredientStack = player.getItemInHand(otherHand);
				Optional<CampfireCookingRecipe> recipe = RecipeUtils.getCampfireCookingRecipe(ingredientStack, level);
				if (recipe.isPresent()) {
					ItemStack cookingStack = new ItemStack(ingredientStack.getItem());
					tag.put(SKILLET_INGREDIENT, cookingStack.save(new CompoundTag()));
					tag.putInt(COOKING_TIME_LENGTH, recipe.get().getCookingTime());
				}
			}
		}
	}

	@Override
	public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
		clearSkillet(stack.getOrCreateTag());
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		CompoundTag tag = stack.getOrCreateTag();
		if (tag.contains(SKILLET_INGREDIENT)) {
			if (entity instanceof ServerPlayer player) {
				InteractionHand hand = player.getUsedItemHand();
				InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
				ItemStack ingredientStack = player.getItemInHand(otherHand);
				ItemStack cookingStack = ItemStack.of(tag.getCompound(SKILLET_INGREDIENT));
				if (!cookingStack.isEmpty() && cookingStack.getItem().equals(ingredientStack.getItem())) {
					RecipeUtils.finishCooking(ingredientStack, level, player);
				}
			}
		}
		clearSkillet(tag);
		return stack;
	}

	@Override
	public int getBarWidth(ItemStack stack) {
		if (stack.getOrCreateTag().contains(COOKING_TIME_LENGTH)) {
			return Math.round(13.0F - (float) ClientRenderUtils.getClientPlayerHack().getUseItemRemainingTicks() * 13.0F / (float) this.getUseDuration(stack));
		} else {
			return super.getBarWidth(stack);
		}
	}

	@Override
	public int getBarColor(ItemStack stack) {
		if (stack.getOrCreateTag().contains(COOKING_TIME_LENGTH)) {
			return 0xFF8B4F;
		} else return super.getBarColor(stack);
	}

	@Override
	public boolean isBarVisible(@NotNull ItemStack stack) {
		return super.isBarVisible(stack) || stack.getOrCreateTag().contains(COOKING_TIME_LENGTH);
	}

	@Override
	protected boolean updateCustomBlockEntityTag(BlockPos pos, Level level, @Nullable Player player, ItemStack stack, BlockState state) {
		super.updateCustomBlockEntityTag(pos, level, player, stack, state);
		if (level.getBlockEntity(pos) instanceof SkilletBlockEntity skillet) {
			skillet.setSkilletItem(stack);
			return true;
		}
		return false;
	}

	@Override
	public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
		return SKILLET_TIER.getRepairIngredient().test(repair) || super.isValidRepairItem(toRepair, repair);
	}

	public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
		if (!level.isClientSide && state.getDestroySpeed(level, pos) != 0.0F) {
			stack.hurtAndBreak(1, entity, p -> p.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		}
		return true;
	}

	@Override
	public InteractionResult place(BlockPlaceContext context) {
		Player player = context.getPlayer();
		if (player != null && player.isShiftKeyDown()) {
			return super.place(context);
		}
		return InteractionResult.PASS;
	}

    @Override
    public boolean canBeEnchantedWith(ItemStack stack, Enchantment enchantment) {
        return enchantment.category.equals(EnchantmentCategory.WEAPON)
			? !enchantment.equals(Enchantments.SWEEPING_EDGE)
			: super.canBeEnchantedWith(stack, enchantment);
    }

	@Override
	public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
		return equipmentSlot == EquipmentSlot.MAINHAND ? this.toolAttributes : super.getDefaultAttributeModifiers(equipmentSlot);
	}

	@Override
	public int getEnchantmentValue() {
		return SKILLET_TIER.getEnchantmentValue();
	}
}
