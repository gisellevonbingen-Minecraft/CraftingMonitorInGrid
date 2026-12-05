package giselle.rs_cmig.fabric;

import giselle.rs_cmig.common.network.AbstractMessage;
import giselle.rs_cmig.common.network.MessageBuilder;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class RS_CMIGFabricClient
{
	public static <MESSAGE extends AbstractMessage> void registerGlobalReceiver(MessageBuilder<MESSAGE> message)
	{
		ClientPlayNetworking.registerGlobalReceiver(message.type(), (payload, context) -> payload.handle(context.player()));
	}

}
