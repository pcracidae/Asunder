package com.pcracidae.asunder.common.item.weapon;

public record SharpnessPhase(SharpnessLevel appliedSharpness, int hitsPerLevel) 
{
	public SharpnessPhase 
	{
		if (hitsPerLevel <= 0) 
		{
			throw new IllegalArgumentException();
		}
	}
}
