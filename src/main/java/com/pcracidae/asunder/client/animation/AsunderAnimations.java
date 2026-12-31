package com.pcracidae.asunder.client.animation;

import org.jetbrains.annotations.Nullable;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.enums.PlayState;

import net.minecraft.resources.ResourceLocation;

public class AsunderAnimations 
{
	
	private static final @Nullable ResourceLocation ANIMATION_LAYER_ID = ResourceLocation.fromNamespaceAndPath("asunder", "weapon_stance");

	public static void register()
	{
		PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ANIMATION_LAYER_ID, 1000,
		        player -> new PlayerAnimationController(player,
		                (controller, state, animSetter) -> PlayState.STOP
		        )
		);
		
	}
	
}

