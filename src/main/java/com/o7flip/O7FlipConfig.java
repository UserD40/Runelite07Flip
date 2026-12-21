/*
 * Copyright (c) 2026, 07Flip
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
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.o7flip;

import java.awt.Color;
import java.awt.event.KeyEvent;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;
import net.runelite.client.config.Range;

@ConfigGroup("o7flip")
public interface O7FlipConfig extends Config
{

	@ConfigSection(
		name = "General",
		description = "Your API key and the main settings.",
		position = 0
	)
	String generalSection = "general";

	@ConfigSection(
		name = "Item tab",
		description = "Choose what the Item tab shows.",
		position = 2
	)
	String itemTabSection = "itemtab";

	@ConfigSection(
		name = "Setting a GE price",
		description = "Help with entering prices and quantities on the Grand Exchange.",
		position = 3
	)
	String geSection = "ge";

	@ConfigSection(
		name = "GE price panel",
		description = "The movable panel shown while you set up a GE offer.",
		position = 4
	)
	String geOverlaySection = "geoverlay";

	@ConfigSection(
		name = "GE offers",
		description = "What 07Flip shows on your active GE offers.",
		position = 5
	)
	String geSlotsSection = "geslots";

	@ConfigSection(
		name = "Inventory",
		description = "What 07Flip shows on items in your inventory.",
		position = 6
	)
	String inventorySection = "inventory";

	@ConfigSection(
		name = "GP drops",
		description = "The profit or loss shown on screen when a flip completes.",
		position = 7
	)
	String gpDropSection = "gpdrop";

	@ConfigSection(
		name = "Trade sync",
		description = "Whether your trades are sent to 07flip.com.",
		position = 8
	)
	String trackerSection = "tracker";

	@ConfigItem(
		keyName = "apiKey",
		name = "API key",
		description = "Links the plugin to your 07flip.com account.<br>"
			+ "Get your key at 07flip.com/account and paste it here.",
		secret = true,
		section = generalSection,
		position = 0
	)
	default String apiKey()
	{
		return "";
	}

	@ConfigItem(
		keyName = "refreshInterval",
		name = "",
		description = "",
		hidden = true,
		section = generalSection,
		position = 1
	)
	@Range(min = 60, max = 600)
	default int refreshIntervalSeconds()
	{
		return 90;
	}

	enum CapitalMode
	{
		OFF, MANUAL
	}

	@ConfigItem(
		keyName = "showInGameOverlays",
		name = "Show in-game overlays",
		description = "Shows everything 07Flip draws on the game screen.<br>"
			+ "Turn this off if it clashes with another plugin. The sidebar still<br>"
			+ "works.",
		section = generalSection,
		position = 2
	)
	default boolean showInGameOverlays()
	{
		return true;
	}

	@ConfigItem(
		keyName = "capitalMode",
		name = "",
		description = "",
		hidden = true,
		section = generalSection,
		position = 4
	)
	default CapitalMode capitalMode()
	{
		return CapitalMode.OFF;
	}

	@ConfigItem(
		keyName = "capitalManual",
		name = "",
		description = "",
		hidden = true,
		section = generalSection,
		position = 5
	)
	default long capitalManual()
	{
		return 0L;
	}

	@ConfigItem(
		keyName = "capitalFilterDisabled",
		name = "Turn off capital filter",
		description = "Shows every flip, even ones you can't afford.<br>"
			+ "The Capital switch in the sidebar stays off while this is ticked.",
		section = generalSection,
		position = 3
	)
	default boolean capitalFilterDisabled()
	{
		return false;
	}

	@ConfigItem(
		keyName = "showNextFlip",
		name = "Show Next flip",
		description = "Adds a Next flip button to the Flips tab.<br>"
			+ "It suggests what to buy with the cash you have.",
		section = generalSection,
		position = 5
	)
	default boolean showNextFlip()
	{
		return true;
	}

	@ConfigItem(
		keyName = "nextFlipSendCash",
		name = "Size Next flip to your cash",
		description = "Uses your coins, platinum tokens and buy offers to pick better flips.<br>"
			+ "Only a rough amount, such as 25M, is sent to 07flip.com.<br>"
			+ "When off, nothing is sent and the quantity is worked out on your PC.",
		section = generalSection,
		position = 6
	)
	default boolean nextFlipSendCash()
	{
		return true;
	}

	@ConfigItem(
		keyName = "narrowByPendingOffers",
		name = "",
		description = "",
		hidden = true,
		section = generalSection,
		position = 7
	)
	default boolean narrowByPendingOffers()
	{
		return false;
	}

	@ConfigItem(
		keyName = "showFlips",
		name = "",
		description = "",		position = 0,
		hidden = true
	)
	default boolean showFlips()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showOther",
		name = "",
		description = "",		position = 1,
		hidden = true
	)
	default boolean showOther()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showItem",
		name = "",
		description = "",		position = 3,
		hidden = true
	)
	default boolean showInsights()
	{
		return true;
	}

	@ConfigItem(
		keyName = "otherPreset",
		name = "",
		description = "",		position = 7,
		hidden = true
	)
	default String otherPreset()
	{
		return "dumps";
	}

	@ConfigItem(
		keyName = "showFavourites",
		name = "",
		description = "",		position = 9,
		hidden = true
	)
	default boolean showFavourites()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showMyFlips",
		name = "",
		description = "",
		hidden = true,		position = 15
	)
	default boolean showMyFlips()
	{
		return true;
	}

	@ConfigItem(
		keyName = "autoFillGePrice",
		name = "Auto-fill GE price",
		description = "Types the price for you when you set up a GE offer.<br>"
			+ "Also fills in the quantity for Next flip buys.<br>"
			+ "You still confirm every offer yourself.",
		section = geSection,
		position = 0
	)
	default boolean autoFillGePrice()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGeOfferOverlay",
		name = "Show price panel",
		description = "Shows 07Flip's buy and sell prices while you set up a GE offer.<br>"
			+ "Drag it to move it. Right-click it to use a price.",
		section = geOverlaySection,
		position = 0
	)
	default boolean showGeOfferOverlay()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGePriceHint",
		name = "Highlight 'Enter price'",
		description = "Highlights the Enter price button after you pick a flip in the sidebar.",
		section = geSection,
		position = 2
	)
	default boolean showGePriceHint()
	{
		return true;
	}

	@ConfigItem(
		keyName = "tintGeConfirm",
		name = "Colour the Confirm button",
		description = "Green when your price matches a 07Flip price, red when it doesn't.",
		section = geSection,
		position = 7
	)
	default boolean tintGeConfirm()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showInventoryTooltip",
		name = "Show what you paid",
		description = "Hover over an item to see what you paid and 07Flip's sell price.",
		section = inventorySection,
		position = 0
	)
	default boolean showInventoryTooltip()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGeOverlayBuyLimit",
		name = "Show buy limit",
		description = "Shows the item's 4-hour buy limit in the price panel.",
		section = geOverlaySection,
		position = 2
	)
	default boolean showGeOverlayBuyLimit()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGeOverlayChart",
		name = "Show 24h chart",
		description = "Shows a small price chart in the price panel.<br>"
			+ "Turn this off to make the panel smaller.",
		section = geOverlaySection,
		position = 4
	)
	default boolean showGeOverlayChart()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGeQuickLook",
		name = "Colour offers by price",
		description = "Colours each GE offer by how good your price is right now.",
		section = geSlotsSection,
		position = 0
	)
	default boolean showGeQuickLook()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showGeSlotTimer",
		name = "Show offer timer",
		description = "Shows how long each offer has been up.",
		section = geSlotsSection,
		position = 5
	)
	default boolean showGeSlotTimer()
	{
		return true;
	}

	@ConfigItem(
		keyName = "geTimerWhiteMins",
		name = "Getting old after (min)",
		description = "The timer changes to the Close price colour after this many minutes.",
		section = geSlotsSection,
		position = 6
	)
	default int geTimerWhiteMins()
	{
		return 30;
	}

	@ConfigItem(
		keyName = "geTimerRedMins",
		name = "Very old after (min)",
		description = "The timer changes to the Bad price colour after this many minutes.",
		section = geSlotsSection,
		position = 7
	)
	default int geTimerRedMins()
	{
		return 120;
	}

	@ConfigItem(
		keyName = "geTimerCompact",
		name = "Hide timer seconds",
		description = "Shows the timer as 01:25 instead of 01:25:30.",
		section = geSlotsSection,
		position = 8
	)
	default boolean geTimerCompact()
	{
		return false;
	}

	@ConfigItem(
		keyName = "showGeQuickLookTooltip",
		name = "Show Quick Look on hover",
		description = "Hover over an offer to see live prices and a suggested price.",
		section = geSlotsSection,
		position = 1
	)
	default boolean showGeQuickLookTooltip()
	{
		return true;
	}

	@ConfigItem(
		keyName = "geBorderGood",
		name = "Good price colour",
		description = "Used when your price is competitive or the offer is new.",
		section = geSlotsSection,
		position = 2
	)
	default Color geBorderGood()
	{
		return new Color(0x00C27A);
	}

	@ConfigItem(
		keyName = "geBorderMid",
		name = "Close price colour",
		description = "Used when your price is slightly off or the offer is getting old.",
		section = geSlotsSection,
		position = 3
	)
	default Color geBorderMid()
	{
		return new Color(0xA0A0A0);
	}

	@ConfigItem(
		keyName = "geBorderBad",
		name = "Bad price colour",
		description = "Used when your price is well off the market or the offer is very old.",
		section = geSlotsSection,
		position = 4
	)
	default Color geBorderBad()
	{
		return new Color(0xE85050);
	}

	@ConfigItem(
		keyName = "showGeChatPrice",
		name = "Show price buttons",
		description = "Adds clickable prices above the chatbox when you set a GE price.<br>"
			+ "Also shows the last traded price and a Clear button.",
		section = geSection,
		position = 4
	)
	default boolean showGeChatPrice()
	{
		return true;
	}

	@ConfigItem(
		keyName = "geDefaultPrice",
		name = "Default price",
		description = "Which price to fill in.<br>"
			+ "Quick usually fills faster. Patient usually gets a better price.<br>"
			+ "Sells are never filled in below your break-even price.",
		section = geSection,
		position = 1
	)
	default GePriceDefault geDefaultPrice()
	{
		return GePriceDefault.SEVEN_FLIP;
	}

	@ConfigItem(
		keyName = "geChatFontType",
		name = "Button font",
		description = "The font used for the price buttons.",
		section = geSection,
		position = 5
	)
	default GpDropFontType geChatFontType()
	{
		return GpDropFontType.RUNESCAPE_BOLD;
	}

	@ConfigItem(
		keyName = "geChatFontSize",
		name = "Button font size",
		description = "How big the price buttons are.",
		section = geSection,
		position = 6
	)
	@Range(min = 8, max = 28)
	default int geChatFontSize()
	{
		return 16;
	}

	@Alpha
	@ConfigItem(
		keyName = "geTooltipBg",
		name = "Panel background",
		description = "Background colour of the price panel and the Quick Look panel.",
		section = geOverlaySection,
		position = 5
	)
	default Color geTooltipBg()
	{
		return new Color(15, 15, 15, 240);
	}

	@ConfigItem(
		keyName = "geQuickKey",
		name = "Quick price key",
		description = "Press this while setting a price to fill in the Quick price.",
		section = geSection,
		position = 8
	)
	default Keybind geQuickKey()
	{
		return new Keybind(KeyEvent.VK_I, 0);
	}

	@ConfigItem(
		keyName = "geRecKey",
		name = "07Flip price key",
		description = "Press this while setting a price to fill in the 07Flip price.",
		section = geSection,
		position = 9
	)
	default Keybind geRecKey()
	{
		return new Keybind(KeyEvent.VK_O, 0);
	}

	@ConfigItem(
		keyName = "gePatientKey",
		name = "Patient price key",
		description = "Press this while setting a price to fill in the Patient price.",
		section = geSection,
		position = 10
	)
	default Keybind gePatientKey()
	{
		return new Keybind(KeyEvent.VK_P, 0);
	}

	@ConfigItem(
		keyName = "geExactGp",
		name = "Exact GP",
		description = "Shows full amounts like 7,369,625 instead of 7.37M.<br>"
			+ "Applies to the sidebar and the Grand Exchange.",
		section = generalSection,
		position = 4
	)
	default boolean geExactGp()
	{
		return false;
	}

	@ConfigItem(
		keyName = "geChatOffsetX",
		name = "Move buttons left/right",
		description = "Moves the price buttons, in pixels.<br>"
			+ "Use a minus number to move left. 0 is the normal position.",
		section = geSection,
		position = 12
	)
	@Range(min = -500, max = 500)
	default int geChatOffsetX()
	{
		return 0;
	}

	@ConfigItem(
		keyName = "geChatOffsetY",
		name = "Move buttons up/down",
		description = "Moves the price buttons, in pixels.<br>"
			+ "Use a minus number to move up. 0 is the normal position.",
		section = geSection,
		position = 13
	)
	@Range(min = -500, max = 500)
	default int geChatOffsetY()
	{
		return 0;
	}

	enum GePriceDefault
	{
		SEVEN_FLIP("07Flip price"),
		QUICK("Quick"),
		PATIENT("Patient"),
		MARKET("Live market");

		private final String label;

		GePriceDefault(String label)
		{
			this.label = label;
		}

		@Override
		public String toString()
		{
			return label;
		}
	}

	@ConfigItem(
		keyName = "autoOpenItemTab",
		name = "Open Item tab from the GE",
		description = "Shows an item's details in the sidebar when you select it on the GE.<br>"
			+ "Only works while the 07Flip sidebar is open.",
		section = geSection,
		position = 3
	)
	default boolean autoOpenItemTab()
	{
		return true;
	}

	enum GpDropFontType
	{
		DEFAULT_BOLD("Default (bold)"),
		RUNESCAPE("RuneScape"),
		RUNESCAPE_BOLD("RuneScape bold"),
		SANS("Sans"),
		SANS_BOLD("Sans bold");

		private final String label;

		GpDropFontType(String label)
		{
			this.label = label;
		}

		@Override
		public String toString()
		{
			return label;
		}
	}

	@ConfigItem(
		keyName = "showGpDropOverlay",
		name = "Show GP drops",
		description = "Shows your profit or loss on screen when a flip completes.",
		section = gpDropSection,
		position = 0
	)
	default boolean showGpDropOverlay()
	{
		return true;
	}

	@ConfigItem(
		keyName = "gpDropOffsetX",
		name = "Move left/right",
		description = "Moves the GP drop, in pixels.<br>"
			+ "Use a minus number to move left. 0 is the normal position.",
		section = gpDropSection,
		position = 1
	)
	@Range(min = -2000, max = 2000)
	default int gpDropOffsetX()
	{
		return 0;
	}

	@ConfigItem(
		keyName = "gpDropOffsetY",
		name = "Move up/down",
		description = "Moves the GP drop, in pixels.<br>"
			+ "Use a minus number to move up. 0 is the normal position.",
		section = gpDropSection,
		position = 2
	)
	@Range(min = -2000, max = 2000)
	default int gpDropOffsetY()
	{
		return 0;
	}

	@ConfigItem(
		keyName = "gpDropPreview",
		name = "Preview",
		description = "Keeps showing a sample GP drop while you change these settings.<br>"
			+ "Turn it off when you're done.",
		section = gpDropSection,
		position = 3
	)
	default boolean gpDropPreview()
	{
		return false;
	}

	@ConfigItem(
		keyName = "gpDropDurationMs",
		name = "Duration (ms)",
		description = "How long each GP drop stays on screen. 1000 is one second.",
		section = gpDropSection,
		position = 4
	)
	@Range(min = 500, max = 10000)
	default int gpDropDurationMs()
	{
		return 1500;
	}

	@ConfigItem(
		keyName = "gpDropFontType",
		name = "Font",
		description = "The font used for GP drops.",
		section = gpDropSection,
		position = 5
	)
	default GpDropFontType gpDropFontType()
	{
		return GpDropFontType.DEFAULT_BOLD;
	}

	@ConfigItem(
		keyName = "gpDropFontSize",
		name = "Font size",
		description = "How big the GP drop text is.",
		section = gpDropSection,
		position = 6
	)
	@Range(min = 8, max = 48)
	default int gpDropFontSize()
	{
		return 14;
	}

	@ConfigItem(
		keyName = "gpDropProfitColor",
		name = "Profit colour",
		description = "Text colour when a flip makes money.",
		section = gpDropSection,
		position = 7
	)
	default Color gpDropProfitColor()
	{
		return new Color(0x00C27A);
	}

	@ConfigItem(
		keyName = "gpDropLossColor",
		name = "Loss colour",
		description = "Text colour when a flip loses money.",
		section = gpDropSection,
		position = 8
	)
	default Color gpDropLossColor()
	{
		return new Color(0xE85050);
	}

	@ConfigItem(
		keyName = "shareTradeData",
		name = "Sync trade data with 07flip.com",
		description = "Sends your GE offers and trades to your Tracker page on 07flip.com.<br>"
			+ "This includes the item, buy or sell, quantity, price and times.<br>"
			+ "Your account name is never sent. Nothing is synced without an API key.",
		section = trackerSection,
		position = 0
	)
	default boolean shareTradeData()
	{
		return true;
	}

	@ConfigItem(
		keyName = "activeFillCounter",
		name = "Show amount filled",
		description = "Shows how much of an offer has filled, such as 1/100.<br>"
			+ "Appears on GE offers and the Trades tab.",
		section = geSlotsSection,
		position = 9
	)
	default boolean activeFillCounter()
	{
		return true;
	}

	@ConfigItem(
		keyName = "activeLastFillAge",
		name = "Show time since last fill",
		description = "Shows how long ago your offer last bought or sold something.<br>"
			+ "The Trades tab also shows when anyone last traded the item.",
		section = geSlotsSection,
		position = 10
	)
	default boolean activeLastFillAge()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "lastFillColour",
		name = "Bar text colour",
		description = "Colour of the text on offer progress bars.",
		section = geSlotsSection,
		position = 11
	)
	default Color lastFillColour()
	{
		return new Color(255, 255, 255, 230);
	}

	@ConfigItem(
		keyName = "itemTabLivePrices",
		name = "Live prices",
		description = "Shows the current buy and sell prices, tax, profit and ROI.",
		section = itemTabSection,
		position = 0
	)
	default boolean itemTabLivePrices()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabChart",
		name = "Price chart",
		description = "Shows the buy and sell price chart.",
		section = itemTabSection,
		position = 1
	)
	default boolean itemTabChart()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabPriceRange",
		name = "Price range",
		description = "Shows the lowest and highest prices over 24 hours, 7 days and 90 days.",
		section = itemTabSection,
		position = 2
	)
	default boolean itemTabPriceRange()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabRecommended",
		name = "07Flip recommended",
		description = "Shows 07Flip's recommended buy and sell prices.",
		section = itemTabSection,
		position = 3
	)
	default boolean itemTabRecommended()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabPlan",
		name = "Your plan",
		description = "Shows your target prices and progress if the item is in your plan.",
		section = itemTabSection,
		position = 6
	)
	default boolean itemTabPlan()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabScore",
		name = "07Flip score",
		description = "Shows how highly 07Flip rates the item.",
		section = itemTabSection,
		position = 4
	)
	default boolean itemTabScore()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabIndicators",
		name = "Technical indicators",
		description = "Shows RSI, MACD, moving averages and price changes. Premium.",
		section = itemTabSection,
		position = 5
	)
	default boolean itemTabIndicators()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabLiquidity",
		name = "Liquidity",
		description = "Shows the balance of buyers and sellers, and how fast offers fill.<br>"
			+ "Premium.",
		section = itemTabSection,
		position = 7
	)
	default boolean itemTabLiquidity()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabProjection",
		name = "Projection",
		description = "Shows the price range expected over 30 days and 3 months. Premium.",
		section = itemTabSection,
		position = 9
	)
	default boolean itemTabProjection()
	{
		return true;
	}

	@ConfigItem(
		keyName = "itemTabVolume",
		name = "Volume",
		description = "Shows how many are traded per hour and per day.",
		section = itemTabSection,
		position = 10
	)
	default boolean itemTabVolume()
	{
		return true;
	}

	enum DefaultChartPeriod
	{
		TWO_HOUR("2 hours", "2h"),
		FOUR_HOUR("4 hours", "4h"),
		DAY("24 hours", "24h"),
		WEEK("7 days", "7d"),
		MONTH("30 days", "30d");

		private final String label;
		private final String chartLabel;

		DefaultChartPeriod(String label, String chartLabel)
		{
			this.label      = label;
			this.chartLabel = chartLabel;
		}

		public String chartLabel()
		{
			return chartLabel;
		}

		@Override
		public String toString()
		{
			return label;
		}
	}

	@ConfigItem(
		keyName = "defaultChartPeriod",
		name = "Default chart period",
		description = "Which chart opens first on the Item tab.<br>"
			+ "Uses 24 hours if there's no data for the one you pick.",
		section = itemTabSection,
		position = 12
	)
	default DefaultChartPeriod defaultChartPeriod()
	{
		return DefaultChartPeriod.DAY;
	}
}
