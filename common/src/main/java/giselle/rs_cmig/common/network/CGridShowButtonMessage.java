package giselle.rs_cmig.common.network;

import giselle.rs_cmig.common.ClientEventHandlers;
import giselle.rs_cmig.common.LevelBlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;

public class CGridShowButtonMessage extends AbstractMessage
{
	public static final MessageBuilder<CGridShowButtonMessage> BUILDER = new MessageBuilder<>("grid_show_button", CGridShowButtonMessage::new);

	private final LevelBlockPos autocraftingMonitor;
	private final int containerId;

	public CGridShowButtonMessage(LevelBlockPos autocraftingMonitor, int containerId)
	{
		this.autocraftingMonitor = autocraftingMonitor;
		this.containerId = containerId;
	}

	public CGridShowButtonMessage(RegistryFriendlyByteBuf buf)
	{
		super(buf);

		this.autocraftingMonitor = LevelBlockPos.decode(buf);
		this.containerId = buf.readInt();
	}

	@Override
	public void encode(RegistryFriendlyByteBuf buf)
	{
		super.encode(buf);

		LevelBlockPos.encode(buf, this.autocraftingMonitor);
		buf.writeInt(this.containerId);
	}

	@Override
	public void handle(Player player)
	{
		super.handle(player);

		ClientEventHandlers.onGridShowMessage(this.autocraftingMonitor, this.containerId);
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

	public int getContainerId()
	{
		return this.containerId;
	}

}
