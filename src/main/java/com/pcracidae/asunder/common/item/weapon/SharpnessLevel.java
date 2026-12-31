package com.pcracidae.asunder.common.item.weapon;

public enum SharpnessLevel
{
	NO_EDGE	(0.10F),	// Like, completely shaved down.
	DULL	(0.50F),
	BLUNT	(0.75F),
	NORMAL	(1.00F),
	SHARP_1	(1.25F),
	SHARP_2	(1.50F),
	SHARP_3	(1.75F);
	
	private final float weaponDamageMultiplier;
	
	SharpnessLevel(float damageMult)
	{
		this.weaponDamageMultiplier = damageMult;
	}

	public float getMultiplier() 
	{
		return weaponDamageMultiplier;
	}
	
	
}
