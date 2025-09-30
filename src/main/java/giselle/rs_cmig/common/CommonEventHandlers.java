package giselle.rs_cmig.common;

import java.util.HashMap;
import java.util.Map;

import com.refinedmods.refinedstorage.api.network.Network;
import com.refinedmods.refinedstorage.common.Platform;
import com.refinedmods.refinedstorage.common.api.support.energy.AbstractNetworkEnergyItem;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorBlockEntity;
import com.refinedmods.refinedstorage.common.grid.AbstractGridBlockEntity;
import com.refinedmods.refinedstorage.common.grid.AbstractGridContainerMenu;

import giselle.rs_cmig.client.INetworkItemContextHolder;
import giselle.rs_cmig.client.ISlotReferenceHolder;
import giselle.rs_cmig.common.mixin.AbstractGridContainerMenuAccessor;
import giselle.rs_cmig.common.network.CGridShowButtonMessage;
import giselle.rs_cmig.common.network.CSetContainerIdMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

public class CommonEventHandlers
{
	private static Map<Player, AbstractGridContainerMenu> MENUS = new HashMap<>();
	private static Map<Player, GridSource> GRID_SOURCES = new HashMap<>();

	@SubscribeEvent
	public static void onPlayerContainerOpen(PlayerContainerEvent.Open e)
	{
		if (e.getEntity() instanceof ServerPlayer player)
		{
			if (e.getContainer() instanceof AbstractGridContainerMenu menu)
			{
				var grid = ((AbstractGridContainerMenuAccessor) menu).getGrid();
				Network network = null;
				GridSource gridSource = null;

				if (grid instanceof AbstractGridBlockEntity gridBlockEntity)
				{
					network = gridBlockEntity.getNetworkForItem();
					gridSource = GridSource.of(new LevelBlockPos(gridBlockEntity));
				}
				else if (grid instanceof INetworkItemContextHolder networkItemContextHolder)
				{
					var context = networkItemContextHolder.rs_cmig$getContext();
					network = context.resolveNetwork().orElse(null);

					if (context instanceof ISlotReferenceHolder slotReferenceHolder)
					{
						gridSource = GridSource.of(slotReferenceHolder.rs_cmig$getSlotReference());
					}

				}

				if (network != null)
				{
					var autocraftingMonitor = RS_CMIG.findAutocraftingMonitor(player.server, network);

					if (autocraftingMonitor != null)
					{
						MENUS.put(player, menu);
						GRID_SOURCES.put(player, gridSource);
						PacketDistributor.sendToPlayer(player, new CGridShowButtonMessage(new LevelBlockPos(autocraftingMonitor), menu.containerId));
					}

				}

			}

		}

	}

	public static void onAutocraftingMonitorOpenRequest(ServerPlayer player, AutocraftingMonitorBlockEntity autocraftingMonitor)
	{
		var menu = MENUS.get(player);

		if (menu == player.containerMenu)
		{
			Platform.INSTANCE.getMenuOpener().openMenu(player, autocraftingMonitor);
			PacketDistributor.sendToPlayer(player, new CSetContainerIdMessage(menu.containerId));
		}

	}

	public static void onGridRestoreRequest(ServerPlayer player, int containerId)
	{
		AbstractGridContainerMenu menu = MENUS.get(player);

		if (menu != null && menu.containerId == containerId)
		{
			GridSource gridSource = GRID_SOURCES.get(player);

			if (gridSource == null)
			{
				return;
			}
			else if (gridSource.type() == GridSource.Type.BlockEntity)
			{
				BlockEntity blockEntity = gridSource.position().blockEntity(player.server);

				if (blockEntity instanceof AbstractGridBlockEntity && blockEntity instanceof MenuProvider menuProvider)
				{
					Platform.INSTANCE.getMenuOpener().openMenu(player, menuProvider);
				}

			}
			else if (gridSource.type() == GridSource.Type.SlotReference)
			{
				ItemStack stack = gridSource.slotReference().resolve(player).orElse(null);

				if (stack == null || stack.isEmpty())
				{
					return;
				}
				else if (stack.getItem() instanceof AbstractNetworkEnergyItem networkEnergyItem)
				{
					networkEnergyItem.use(player, stack, gridSource.slotReference());
				}

			}

		}

	}

	private CommonEventHandlers()
	{

	}

}
