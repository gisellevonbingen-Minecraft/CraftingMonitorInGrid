package giselle.rs_cmig.common.network;

import java.util.function.Function;

import giselle.rs_cmig.common.RS_CMIG;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class MessageBuilder<MESSAGE extends AbstractMessage>
{
	private final CustomPacketPayload.Type<MESSAGE> type;
	private final Function<RegistryFriendlyByteBuf, MESSAGE> decoder;
	private final StreamCodec<RegistryFriendlyByteBuf, MESSAGE> codec;

	public MessageBuilder(String name, Function<RegistryFriendlyByteBuf, MESSAGE> decoder)
	{
		this.type = new CustomPacketPayload.Type<>(RS_CMIG.rl(name));
		this.decoder = decoder;
		this.codec = StreamCodec.ofMember(MESSAGE::encode, this.decoder::apply);
	}

	public CustomPacketPayload.Type<MESSAGE> type()
	{
		return this.type;
	}

	public StreamCodec<RegistryFriendlyByteBuf, MESSAGE> codec()
	{
		return this.codec;
	}

}
