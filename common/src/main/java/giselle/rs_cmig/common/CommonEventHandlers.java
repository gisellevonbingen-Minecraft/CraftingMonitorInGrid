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
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class CommonEventHandlers
{
	private static Map<Player, AbstractGridContainerMenu> MENUS = new HashMap<>();
	private static Map<Player, GridSource> GRID_SOURCES = new HashMap<>();

	public static void onPlayerContainerOpen(Player player, AbstractContainerMenu container)
	{
		if (player instanceof ServerPlayer serverPlayer)
		{
			onPlayerContainerOpen(serverPlayer, container);
		}

	}

	public static void onPlayerContainerOpen(ServerPlayer player, AbstractContainerMenu container)
	{
		if (container instanceof AbstractGridContainerMenu menu)
		{
			onPlayerContainerOpen(player, menu);
		}

	}

	public static void onPlayerContainerOpen(ServerPlayer player, AbstractGridContainerMenu menu)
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
			var autocraftingMonitor = RS_CMIG.findAutocraftingMonitor(player.level().getServer(), network);

			if (autocraftingMonitor != null)
			{
				MENUS.put(player, menu);
				GRID_SOURCES.put(player, gridSource);
				Platform.INSTANCE.sendPacketToClient(player, new CGridShowButtonMessage(new LevelBlockPos(autocraftingMonitor), menu.containerId));
			}

		}

	}

	public static void onAutocraftingMonitorOpenRequest(ServerPlayer player, AutocraftingMonitorBlockEntity autocraftingMonitor)
	{
		var menu = MENUS.get(player);

		if (menu == player.containerMenu)
		{
			Platform.INSTANCE.getMenuOpener().openMenu(player, autocraftingMonitor);
			Platform.INSTANCE.sendPacketToClient(player, new CSetContainerIdMessage(menu.containerId));
		}

	}

	public static void onGridRestoreRequest(ServerPlayer player, int containerId)
	{
		AbstractGridContainerMenu menu = MENUS.get(player);

		if (menu != null && menu.containerId == containerId)
		{
			GridSource gridSource = GRID_SOURCES.get(player);
			AbstractContainerMenu prevMenu = player.containerMenu;

			if (gridSource == null)
			{
				return;
			}
			else if (gridSource.type() == GridSource.Type.BlockEntity)
			{
				BlockEntity blockEntity = gridSource.position().blockEntity(player.level().getServer());

				if (blockEntity instanceof AbstractGridBlockEntity && blockEntity instanceof MenuProvider menuProvider)
				{
					Platform.INSTANCE.getMenuOpener().openMenu(player, menuProvider);
				}

			}
			else if (gridSource.type() == GridSource.Type.SlotReference)
			{
				ItemStack stack = gridSource.slotReference().get(player);

				if (stack == null || stack.isEmpty())
				{
					return;
				}
				else if (stack.getItem() instanceof AbstractNetworkEnergyItem networkEnergyItem)
				{
					networkEnergyItem.use(player, stack, gridSource.slotReference());
				}

			}

			if (player.containerMenu != prevMenu && player.containerMenu instanceof AbstractGridContainerMenu)
			{
				Platform.INSTANCE.sendPacketToClient(player, new CSetContainerIdMessage(containerId));
			}

		}

	}

	private CommonEventHandlers()
	{

	}

}
