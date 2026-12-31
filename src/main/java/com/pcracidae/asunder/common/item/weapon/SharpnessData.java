package com.pcracidae.asunder.common.item.weapon;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class SharpnessData
{
	
	private final List<SharpnessPhase> SHARPNESS_LIST;
	private final int TOTAL;
	
	public SharpnessData(List<SharpnessPhase> sharpnessList)
	{
		if (sharpnessList.isEmpty())
		{
			throw new IllegalArgumentException("At least one sharpness level must be defined.");
		}
	
		SHARPNESS_LIST = List.copyOf(sharpnessList);
		
		/*
		 *  Pre-compute `TOTAL` to save resources
		 *  I feel like it'll get called a lot...
		 */
		
		int result = 0;
		
		for (SharpnessPhase phase : SHARPNESS_LIST)
		{
			result += phase.hits();
		}
		
		TOTAL = result;
	}

	public int getTotal()
	{
		return TOTAL;	
	}
	
	public SharpnessLevel levelAt(int s)
	{
		SharpnessLevel level = null;
		int currSharpness = 0;
		
		for (SharpnessPhase entry : SHARPNESS_LIST)
		{
			
			SharpnessLevel entryLevel = entry.appliedSharpness();
			int entryHits = entry.hits();
			
			currSharpness += entryHits;
			
			if (s <= currSharpness)
			{
				level = entryLevel;
				
				break;
			}
			
			
		}
		
		return level;
		
	}
	
}
