/*
 * Copyright (c) 2026, GIM 99Chores
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON
 * ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.grimyherblorelevels;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(GrimyHerbloreLevelsConfig.GROUP)
public interface GrimyHerbloreLevelsConfig extends Config
{
	String GROUP = "grimyherblorelevels";

	@Alpha
	@ConfigItem(
		keyName = "lockedColor",
		name = "Highlight colour",
		description = "Colour and opacity of the box drawn behind herbs above your Herblore level.",
		position = 0
	)
	default Color lockedColor()
	{
		return new Color(255, 0, 0, 80);
	}

	@ConfigItem(
		keyName = "showLevelText",
		name = "Show required level",
		description = "Print the Herblore level needed to clean the herb onto the item.",
		position = 1
	)
	default boolean showLevelText()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "levelTextColor",
		name = "Level text colour",
		description = "Colour of the required level printed onto the herb.",
		position = 2
	)
	default Color levelTextColor()
	{
		return Color.WHITE;
	}

	@ConfigItem(
		keyName = "useBoostedLevel",
		name = "Account for stat boosts",
		description = "Compare against your boosted Herblore level, which is what the game actually checks when cleaning. Turn off to always compare against your base level.",
		position = 3
	)
	default boolean useBoostedLevel()
	{
		return true;
	}
}
