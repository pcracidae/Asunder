package com.pcracidae.asunder.item.weapon;

import net.minecraft.world.item.ItemStack;

public interface Sharpenable 
{
	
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
		
		return true;
	}
	
	default void sharpen(ItemStack stack)
	{
		// Should only be able to sharpen at a
		// grindstone, or if using a whetstone
		// in the player's offhand.
	}
}
