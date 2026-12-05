package giselle.rs_cmig.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.refinedmods.refinedstorage.api.network.Network;
import com.refinedmods.refinedstorage.api.network.node.GraphNetworkComponent;
import com.refinedmods.refinedstorage.api.network.node.container.NetworkNodeContainer;
import com.refinedmods.refinedstorage.common.api.support.network.InWorldNetworkNodeContainer;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorBlockEntity;

import giselle.rs_cmig.common.network.AbstractMessage;
import giselle.rs_cmig.common.network.CGridShowButtonMessage;
import giselle.rs_cmig.common.network.CSetContainerIdMessage;
import giselle.rs_cmig.common.network.MessageBuilder;
import giselle.rs_cmig.common.network.SAutocraftingMonitorOpenRequestMessage;
import giselle.rs_cmig.common.network.SGridRestoreRequestMessage;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;

public class RS_CMIG
{
	public static final String MODID = "rs_cmig";
	public static final Logger LOGGER = LogManager.getLogger();

	private static final Map<Network, AutocraftingMonitorBlockEntity> BLOCK_ENTITY_CACHE = new HashMap<>();

	private RS_CMIG()
	{

	}

	public static void registerMessages(MessageRegistrar registrar)
	{
		registrar.playToClient(CGridShowButtonMessage.BUILDER);
		registrar.playToClient(CSetContainerIdMessage.BUILDER);
		registrar.playToServer(SAutocraftingMonitorOpenRequestMessage.BUILDER);
		registrar.playToServer(SGridRestoreRequestMessage.BUILDER);
	}

	public static AutocraftingMonitorBlockEntity findAutocraftingMonitor(MinecraftServer server, Network network)
	{
		AutocraftingMonitorBlockEntity blockEntity = BLOCK_ENTITY_CACHE.get(network);

		if (blockEntity != null)
		{
			if (blockEntity.getNetworkForItem() == network)
			{
				return blockEntity;
			}

		}

		AutocraftingMonitorBlockEntity found = findAutocraftingMonitor0(server, network);

		if (found != null)
		{
			BLOCK_ENTITY_CACHE.put(network, found);
		}
		else
		{
			BLOCK_ENTITY_CACHE.remove(network);
		}

		return found;
	}

	private static AutocraftingMonitorBlockEntity findAutocraftingMonitor0(MinecraftServer server, Network network)
	{
		if (network == null)
		{
			return null;
		}

		for (NetworkNodeContainer container : network.getComponent(GraphNetworkComponent.class).getContainers())
		{
			if (container instanceof InWorldNetworkNodeContainer inWorldContainer)
			{
				if (new LevelBlockPos(inWorldContainer.getPosition()).blockEntity(server) instanceof AutocraftingMonitorBlockEntity autocraftingMonitor)
				{
					return autocraftingMonitor;
				}

			}

		}

		return null;
	}

	public static ResourceLocation rl(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}

	public interface MessageRegistrar
	{
		<MESSAGE extends AbstractMessage> void playToServer(MessageBuilder<MESSAGE> message);

		<MESSAGE extends AbstractMessage> void playToClient(MessageBuilder<MESSAGE> message);
	}

}
