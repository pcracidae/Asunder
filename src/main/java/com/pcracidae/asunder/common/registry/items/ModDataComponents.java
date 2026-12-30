package com.pcracidae.asunder.common.registry.items;

import com.pcracidae.asunder.Asunder;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents 
{
	public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Asunder.MODID);
	
	/*
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SHARPNESS =
            COMPONENTS.registerComponentType("sharpening_penalty", builder -> builder
                    .persistent(ExtraCodecs.NON_NEGATIVE_INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT));
	*/
	
	public static void register(IEventBus eventBus)
	{
		COMPONENTS.register(eventBus);
	}
}
