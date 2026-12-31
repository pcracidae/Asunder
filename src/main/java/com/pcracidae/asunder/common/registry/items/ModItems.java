package com.pcracidae.asunder.common.registry.items;

import java.util.List;

import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.common.item.WhetstoneItem;
import com.pcracidae.asunder.common.item.weapon.HalberdItem;
import com.pcracidae.asunder.common.item.weapon.SharpnessData;
import com.pcracidae.asunder.common.item.weapon.SharpnessLevel;
import com.pcracidae.asunder.common.item.weapon.SharpnessPhase;

import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems 
{
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Asunder.MODID);
	
	public static final int HALBERD_BONUS = 30;
	
	public static final DeferredItem<Item> IRON_HALBERD = ITEMS.register(
			"iron_halberd", 
			() -> new HalberdItem(
					
					new Item.Properties()
					.durability(Tiers.IRON.getUses() + HALBERD_BONUS)
					.rarity(Rarity.COMMON)
					.component(ModDataComponents.SHARPNESS.get(), 20),
					
					new SharpnessData(List.of(
							new SharpnessPhase(SharpnessLevel.BLUNT, 10),
							new SharpnessPhase(SharpnessLevel.DULL, 10)))
					));
					
	
	/*
	public static final DeferredItem<Item> NETHERITE_HALBERD = ITEMS.register("netherite_halberd", 
			() -> new HalberdItem(
					new Item.Properties()
					.durability(Tiers.NETHERITE.getUses() + HALBERD_BONUS)
					.rarity(Rarity.COMMON)
					.fireResistant()
					
					));
	*/
	public static final DeferredItem<Item> WHETSTONE = ITEMS.register("whetstone", 
			() -> new WhetstoneItem(new Item.Properties()
					.durability(6)
					
					));
	
	public static void register(IEventBus eventBus)
	{
		ITEMS.register(eventBus);
	}
}
