package giselle.rs_cmig.common;

import java.util.OptionalInt;

import com.refinedmods.refinedstorage.common.Platform;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorScreen;

import giselle.rs_cmig.client.CursorUtils;
import giselle.rs_cmig.client.IAutocraftingMonitorScreenExtension;
import giselle.rs_cmig.common.network.SGridRestoreRequestMessage;
import net.minecraft.client.gui.screens.Screen;

public class ClientEventHandlers
{
	private static LevelBlockPos autocraftingMonitor = null;
	private static OptionalInt gridContainerId = OptionalInt.empty();

	public static void onGridShowMessage(LevelBlockPos autocraftingMonitor, int gridContainerId)
	{
		ClientEventHandlers.autocraftingMonitor = autocraftingMonitor;
		ClientEventHandlers.gridContainerId = OptionalInt.of(gridContainerId);
	}

	public static LevelBlockPos getAutocraftingMonitor(int containerId)
	{
		if (gridContainerId.isPresent() && containerId == gridContainerId.getAsInt())
		{
			return ClientEventHandlers.autocraftingMonitor;
		}

		return null;
	}

	public static void onScreenClosing(Screen closingScreen)
	{
		if (closingScreen instanceof AutocraftingMonitorScreen screen)
		{
			var gridContainerId = ((IAutocraftingMonitorScreenExtension) screen).rs_cmig$getGridContainerId();

			if (gridContainerId.isPresent())
			{
				CursorUtils.rememberCursor();
				Platform.INSTANCE.sendPacketToServer(new SGridRestoreRequestMessage(gridContainerId.getAsInt()));
			}

		}

	}

	private ClientEventHandlers()
	{

	}

}
