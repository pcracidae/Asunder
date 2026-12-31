package com.pcracidae.asunder.common.item.weapon;

import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.common.registry.items.ModDataComponents;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface Sharpenable 
{
	
	/* Cost for sharpening can be lower(?)
	 * I know that it just grinds away mi-
	 * -croscopic particles and all.
	 * 
	 * DEFAULT: 3, maybe set to 1...
	 */
	
	int SHARPEN_COST = 3;
	int SHARPEN_CD	 = 10; // In ticks
	
	default boolean isDull(ItemStack stack)
	{
		// Sharpness checks go here
		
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
	
	default void sharpen(ItemStack stack, Player player, EquipmentSlot slot)
	{
		
		if (stack.getMaxDamage() == 1)
		{
			stack.hurtAndBreak(1, player, slot);
			
			// Send "Ground to Dust!" advancement
		}
		
		int prevStackMaxDamage = stack.getMaxDamage();
		int prevStackDamage = stack.getDamageValue();
		
		if (!player.hasInfiniteMaterials())
		{
			stack.set( // Penalize weapon
				DataComponents.MAX_DAMAGE, 
				Math.max(1, stack.getMaxDamage() - SHARPEN_COST
				));		
			
			stack.setDamageValue(stack.getMaxDamage() - (prevStackMaxDamage - prevStackDamage));
		}
		
		stack.set(ModDataComponents.SHARPNESS.get(), getSharpnessData().getTotal());

	}
	
	abstract SharpnessData getSharpnessData();
}
