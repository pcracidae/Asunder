package com.pcracidae.asunder.common.item;
	
import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.common.item.weapon.Sharpenable;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
	
public class WhetstoneItem extends Item
{

	public WhetstoneItem(Properties properties) 
	{
		super(properties);
	}
	
	private boolean canSharpenUsingWhetstone(ItemStack stack, Player player)
	{
		return (stack.getItem() instanceof Sharpenable weapon
				&& (weapon.canSharpen(stack) || player.isCreative())
				&& !player.getCooldowns().isOnCooldown(stack.getItem())); // Similar check to #GeneralMeleeWeapon's
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) 
	{
		ItemStack whetstone  = player.getItemInHand(usedHand);
		ItemStack mainHandStack = player.getMainHandItem();
		
		if (usedHand == InteractionHand.OFF_HAND)
		{
			
			if (canSharpenUsingWhetstone(mainHandStack, player))
			{
				player.startUsingItem(usedHand);
				return InteractionResultHolder.consume(whetstone);
				
			}
		
		}
		
		return InteractionResultHolder.pass(whetstone);
		
	}

	@Override
	public UseAnim getUseAnimation(ItemStack stack) 
	{
		return UseAnim.NONE;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity entity) 
	{
		return 40;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) 
	{
		
		if (livingEntity instanceof Player player)
		{
			
			ItemStack mainHandStack = player.getMainHandItem();
			
			if (canSharpenUsingWhetstone(mainHandStack, player))
			{		
				
				level.playSound(player, player.blockPosition(), SoundEvents.GRINDSTONE_USE, SoundSource.PLAYERS, 1.0F, 1.0F); // TODO: custom whetstone sharpening sound
				
				if (!level.isClientSide())
				{
					
					((Sharpenable) mainHandStack.getItem()).sharpen(mainHandStack, player, EquipmentSlot.MAINHAND);
					player.getCooldowns().addCooldown(mainHandStack.getItem(), Sharpenable.SHARPEN_CD);
					
					stack.hurtAndBreak(1, livingEntity, EquipmentSlot.OFFHAND);
					
				}
				
			}
			
		}
		
		return stack;
		
		
	}
	
	

	
}
