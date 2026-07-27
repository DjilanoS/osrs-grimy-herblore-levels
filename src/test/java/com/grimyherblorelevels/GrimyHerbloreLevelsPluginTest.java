package com.grimyherblorelevels;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class GrimyHerbloreLevelsPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(GrimyHerbloreLevelsPlugin.class);
		RuneLite.main(args);
	}
}
