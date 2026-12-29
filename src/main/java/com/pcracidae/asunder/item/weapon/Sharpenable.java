package com.pcracidae.asunder.item.weapon;

import com.pcracidae.asunder.Asunder;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface Sharpenable 
{
	
	int SHARPEN_COST = 12;
	int SHARPEN_CD	 = 10; // In ticks
	
	default boolean isDull(ItemStack stack)
	{
		// May be replaced later on.
		
		return true;
	}
	
	default boolean canSharpen(ItemStack stack)
	{
		/*
		 * Weapon already sharp?
		 * Durability too low?
		 * Reject, reject, reject!
		 */

		int stackDurability = stack.getMaxDamage() - stack.getDamageValue();
		
		if (stackDurability >= SHARPEN_COST + 1)
		{
			return true;		
		}
		
		return false;
	}
	
	default void sharpen(ItemStack stack, Player player, EquipmentSlot slot)
	{
		if (canSharpen(stack) && !player.isCreative())
		{
			stack.hurtAndBreak(
					SHARPEN_COST, 
					player, 
					slot);
		}
	}
}
