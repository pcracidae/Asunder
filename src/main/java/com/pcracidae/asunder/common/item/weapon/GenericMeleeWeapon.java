package com.pcracidae.asunder.common.item.weapon;

import java.util.List;

import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.common.registry.items.ModDataComponents;
import com.pcracidae.asunder.common.registry.items.ModItems;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class GenericMeleeWeapon extends Item implements Sharpenable 
{
	
	private final SharpnessData weaponSharpness;

	public GenericMeleeWeapon(Properties properties, SharpnessData data) 
	{
		super(properties);
		
		weaponSharpness = data;

	}

	@Override
	public InteractionResult useOn(UseOnContext context) 
	{	
		Player player = context.getPlayer();
		
		if (player != null)
		{
			Level 		level 	= context.getLevel();
			BlockPos 	pos 	= context.getClickedPos();
			ItemStack	stack	= context.getItemInHand();
			BlockState 	state 	= level.getBlockState(pos);
			
			if (state.is(Blocks.GRINDSTONE) 
					&& player.isSecondaryUseActive() // Sneaking?
					&& (canSharpen(stack) || player.isCreative())
					&& !player.getCooldowns().isOnCooldown(stack.getItem()))
			{
				level.playSound(player, pos,SoundEvents.GRINDSTONE_USE,SoundSource.BLOCKS, 1.0F, 1.0F);
				if (!level.isClientSide())
				{
					
					player.getCooldowns().addCooldown(stack.getItem(), Sharpenable.SHARPEN_CD);
					sharpen(stack, player, Player.getSlotForHand(context.getHand()));		
					
				}
				
				return InteractionResult.sidedSuccess(level.isClientSide());
			}
			
		}
		
		return InteractionResult.PASS;
		
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
		
		ItemStack offHandStack  = player.getOffhandItem();
		ItemStack mainHandStack = player.getMainHandItem();
		
		if (usedHand == InteractionHand.MAIN_HAND)
		{
			
			if (offHandStack.is(ModItems.WHETSTONE.get()))
			{
				return InteractionResultHolder.pass(mainHandStack);
			}
		}
		
		return super.use(level, player, usedHand);
		
	}

	/*
	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents,
			TooltipFlag tooltipFlag) {
		
		if (!Screen.hasShiftDown())
		{
			tooltipComponents.add(Component.literal("Hold [SHIFT] to see more."));
		}
		else
		{
			tooltipComponents.add(Component.literal("Wow! You saw more."));
		}
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
	}
	*/
	
	@Override
	public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {

		super.onUseTick(level, livingEntity, stack, remainingUseDuration);
	}

	

	
	@Override
	public SharpnessData getSharpnessData() 
	{
		return weaponSharpness;
	}
	
	// Messy!

	@Override
	public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) 
	{
		int currentSharpness = stack.getOrDefault(ModDataComponents.SHARPNESS.get(), 0);
		stack.update(ModDataComponents.SHARPNESS.get(), 0, value -> Math.max(1, value - 1));
		
		Asunder.LOGGER.info(currentSharpness + ", " + getSharpnessData().levelAt(currentSharpness).name());
	}

	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) 
	{
		// TODO Auto-generated method stub
		return true;
	}
	
	


}
