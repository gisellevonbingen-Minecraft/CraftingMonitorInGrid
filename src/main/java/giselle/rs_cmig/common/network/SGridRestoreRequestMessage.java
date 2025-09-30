package giselle.rs_cmig.common.network;

import giselle.rs_cmig.common.CommonEventHandlers;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class SGridRestoreRequestMessage extends AbstractMessage
{
	public static final MessageBuilder<SGridRestoreRequestMessage> BUILDER = new MessageBuilder<>("restore_grid_request", SGridRestoreRequestMessage::new);

	private final int containerId;

	public SGridRestoreRequestMessage(int containerId)
	{
		this.containerId = containerId;
	}

	public SGridRestoreRequestMessage(RegistryFriendlyByteBuf buf)
	{
		super(buf);

		this.containerId = buf.readInt();
	}

	@Override
	public void encode(RegistryFriendlyByteBuf buf)
	{
		super.encode(buf);

		buf.writeInt(this.containerId);
	}

	@Override
	public void handle(IPayloadContext ctx)
	{
		super.handle(ctx);

		if (ctx.player() instanceof ServerPlayer player)
		{
			CommonEventHandlers.onGridRestoreRequest(player, this.containerId);
		}

	}

	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return BUILDER.type();
	}

}
