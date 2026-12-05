package giselle.rs_cmig.common.network;

import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorBlockEntity;

import giselle.rs_cmig.common.CommonEventHandlers;
import giselle.rs_cmig.common.LevelBlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class SAutocraftingMonitorOpenRequestMessage extends AbstractMessage
{
	public static final MessageBuilder<SAutocraftingMonitorOpenRequestMessage> BUILDER = new MessageBuilder<>("crafting_monitor_open_request", SAutocraftingMonitorOpenRequestMessage::new);

	private final LevelBlockPos autocraftingMonitor;

	public SAutocraftingMonitorOpenRequestMessage(LevelBlockPos autocraftingMonitor)
	{
		this.autocraftingMonitor = autocraftingMonitor;
	}

	public SAutocraftingMonitorOpenRequestMessage(RegistryFriendlyByteBuf buf)
	{
		super(buf);

		this.autocraftingMonitor = LevelBlockPos.decode(buf);
	}

	@Override
	public void encode(RegistryFriendlyByteBuf buf)
	{
		super.encode(buf);

		LevelBlockPos.encode(buf, this.autocraftingMonitor);
	}

	@Override
	public void handle(Player player)
	{
		super.handle(player);

		if (player instanceof ServerPlayer serverPlayer)
		{
			if (this.getAutocraftingMonitor().blockEntity(serverPlayer.level().getServer()) instanceof AutocraftingMonitorBlockEntity autocraftingMonitor)
			{
				CommonEventHandlers.onAutocraftingMonitorOpenRequest(serverPlayer, autocraftingMonitor);
			}

		}

	}

	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return BUILDER.type();
	}

	public LevelBlockPos getAutocraftingMonitor()
	{
		return this.autocraftingMonitor;
	}

}
