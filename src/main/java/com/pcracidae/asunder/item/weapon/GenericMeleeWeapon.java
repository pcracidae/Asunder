package com.pcracidae.asunder.item.weapon;

import com.pcracidae.asunder.Asunder;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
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
					&& canSharpen(stack) // Can we?
					&& player.isSecondaryUseActive()
					&& !player.getCooldowns().isOnCooldown(stack.getItem()))
			{
				if (!level.isClientSide())
				{
			
					Asunder.LOGGER.info("Sharpening " + player.getScoreboardName() + "'s " + stack.getHoverName().getString());
					
					level.playSound(
			                null,
			                pos,
			                SoundEvents.GRINDSTONE_USE,
			                SoundSource.BLOCKS,
			                1.0F, // Volume
			                1.0F  // Pitch
			            );
					
					player.getCooldowns().addCooldown(stack.getItem(), 10);
					
					sharpen(stack, player, Player.getSlotForHand(context.getHand()));
				}
				
				return InteractionResult.sidedSuccess(level.isClientSide());
			}
			
	
			
		}
		
		return InteractionResult.PASS;
		
	}

}
