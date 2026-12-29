package com.pcracidae.asunder.registries;

import com.pcracidae.asunder.Asunder;
import com.pcracidae.asunder.item.WhetstoneItem;
import com.pcracidae.asunder.item.weapon.HalberdItem;

import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems 
{
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Asunder.MODID);
	
	public static final DeferredItem<Item> IRON_HALBERD = ITEMS.register("iron_halberd", 
			() -> new HalberdItem(new Item.Properties().durability(500)));
	
	public static final DeferredItem<Item> WHETSTONE = ITEMS.register("whetstone", 
			() -> new WhetstoneItem(new Item.Properties()));
	
	public static void register(IEventBus eventBus)
	{
		ITEMS.register(eventBus);
	}
}
