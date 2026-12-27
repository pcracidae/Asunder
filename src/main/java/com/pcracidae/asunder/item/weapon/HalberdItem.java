package com.pcracidae.asunder.item.weapon;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HalberdItem extends GenericMeleeWeapon 
{

	public HalberdItem(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) 
	{
		if (!level.isClientSide() && entity instanceof Player player)
		{
			
			
			
			
			
			
			
			
			
		}
    }

	
	
	

	
}
