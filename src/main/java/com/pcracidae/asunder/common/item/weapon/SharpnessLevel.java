package com.pcracidae.asunder.common.item.weapon;

public enum SharpnessLevel 
{
	DULL(0.5F),
	BLUNT(0.75F),
	NORMAL(1.0F),
	SHARP(1.25F),
	VERY_SHARP(1.5F);
	
	public final float damageMult;
	
	SharpnessLevel(float damageMult)
	{
		this.damageMult = damageMult;
	}
}
