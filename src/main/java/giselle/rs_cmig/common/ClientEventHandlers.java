package giselle.rs_cmig.common;

import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorScreen;

import giselle.rs_cmig.client.IAutocraftingMonitorScreenExtension;
import giselle.rs_cmig.common.network.SGridRestoreRequestMessage;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public class ClientEventHandlers
{
	@SubscribeEvent
	public static void onScreenClosing(ScreenEvent.Closing e)
	{
		if (e.getScreen() instanceof AutocraftingMonitorScreen screen)
		{
			var gridContainerId = ((IAutocraftingMonitorScreenExtension) screen).rs_cmig$getGridContainerId();

			if (gridContainerId.isPresent())
			{
				PacketDistributor.sendToServer(new SGridRestoreRequestMessage(gridContainerId.getAsInt()));
			}

		}

	}

	private ClientEventHandlers()
	{

	}

}
