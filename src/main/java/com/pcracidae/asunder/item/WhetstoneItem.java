package com.pcracidae.asunder.item;
	
import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.item.weapon.Sharpenable;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EquipmentSlot;
	
public class WhetstoneItem extends Item
{

	public WhetstoneItem(Properties properties) {
		super(properties);
		// TODO Auto-generated constructor stub
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) 
	{
		ItemStack offHandStack  = player.getOffhandItem();
		ItemStack mainHandStack = player.getMainHandItem();
		
		if (usedHand == InteractionHand.OFF_HAND)
		{
			
			if (mainHandStack.getItem() instanceof Sharpenable weapon
					&& (weapon.canSharpen(mainHandStack) || player.isCreative())
					&& !player.getCooldowns().isOnCooldown(mainHandStack.getItem())) // Same check as in GenericMeleeWeapon
			{
				level.playSound(player, player.blockPosition(), SoundEvents.GRINDSTONE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
				
				// TODO: special Whetstone sharpening sound
				
				if (!level.isClientSide())
				{
					
					weapon.sharpen(mainHandStack, player, Player.getSlotForHand(InteractionHand.MAIN_HAND));
					player.getCooldowns().addCooldown(mainHandStack.getItem(), Sharpenable.SHARPEN_CD);
					
					
				}
				
			}
			
		}
		return super.use(level, player, usedHand);
	}

	
}
