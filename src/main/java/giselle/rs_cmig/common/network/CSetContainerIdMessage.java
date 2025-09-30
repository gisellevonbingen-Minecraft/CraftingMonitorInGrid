package giselle.rs_cmig.common.network;

import java.util.OptionalInt;

import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorScreen;

import giselle.rs_cmig.client.IAutocraftingMonitorScreenExtension;
import net.minecraft.client.Minecraft;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class CSetContainerIdMessage extends AbstractMessage
{
	public static final MessageBuilder<CSetContainerIdMessage> BUILDER = new MessageBuilder<>("set_container_id", CSetContainerIdMessage::new);

	private final int containerId;

	public CSetContainerIdMessage(int containerId)
	{
		this.containerId = containerId;
	}

	public CSetContainerIdMessage(RegistryFriendlyByteBuf buf)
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
		ctx.enqueueWork(() ->
		{
			Minecraft minecraft = Minecraft.getInstance();

			if (minecraft.screen instanceof AutocraftingMonitorScreen screen)
			{
				((IAutocraftingMonitorScreenExtension) screen).rs_cmig$setGridContainerId(OptionalInt.of(this.containerId));
			}

		});
	}

	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return BUILDER.type();
	}

}
