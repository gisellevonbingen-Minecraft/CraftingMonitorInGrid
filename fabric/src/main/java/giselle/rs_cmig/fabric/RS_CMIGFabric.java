package giselle.rs_cmig.fabric;

import giselle.rs_cmig.common.RS_CMIG;
import giselle.rs_cmig.common.network.AbstractMessage;
import giselle.rs_cmig.common.network.MessageBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;

public class RS_CMIGFabric implements ModInitializer
{
	@Override
	public void onInitialize()
	{
		RS_CMIG.registerMessages(new RS_CMIG.MessageRegistrar()
		{
			@Override
			public <MESSAGE extends AbstractMessage> void playToServer(MessageBuilder<MESSAGE> message)
			{
				PayloadTypeRegistry.serverboundPlay().register(message.type(), message.codec());
				ServerPlayNetworking.registerGlobalReceiver(message.type(), (payload, context) -> payload.handle(context.player()));
			}

			@Override
			public <MESSAGE extends AbstractMessage> void playToClient(MessageBuilder<MESSAGE> message)
			{
				PayloadTypeRegistry.clientboundPlay().register(message.type(), message.codec());

				if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
				{
					RS_CMIGFabricClient.registerGlobalReceiver(message);
				}

			}
		});
	}

}
