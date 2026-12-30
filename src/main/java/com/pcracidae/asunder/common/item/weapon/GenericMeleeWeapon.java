package com.pcracidae.asunder.common.item.weapon;

import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.common.registry.items.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class GenericMeleeWeapon extends Item implements Sharpenable 
{

	public GenericMeleeWeapon(Properties properties) 
	{
		super(properties);
	}
	
	@Override
	public InteractionResult useOn(UseOnContext context) 
	{
		Level 		level 	= context.getLevel();
		BlockPos 	pos 	= context.getClickedPos();
		ItemStack	stack	= context.getItemInHand();
		BlockState 	state 	= level.getBlockState(pos);
		
		Player player = context.getPlayer();
		
		if (player != null)
		{
			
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
	


}
