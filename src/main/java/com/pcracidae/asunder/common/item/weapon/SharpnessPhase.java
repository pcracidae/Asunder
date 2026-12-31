package com.pcracidae.asunder.common.item.weapon;

public record SharpnessPhase(SharpnessLevel appliedSharpness, int hits)
{
	public SharpnessPhase
	{
		if (hits <= 0)
		{
			throw new IllegalArgumentException();
		}
	}
}
