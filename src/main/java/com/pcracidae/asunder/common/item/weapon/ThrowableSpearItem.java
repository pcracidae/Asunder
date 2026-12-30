package com.pcracidae.asunder.common.item.weapon;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class ThrowableSpearItem extends Item implements ProjectileItem
{

	public ThrowableSpearItem(Properties properties) 
	{
		super(properties);
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.SPEAR;
		
	}

	@Override
	public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
		// TODO Auto-generated method stub
		return null;
	}

}
