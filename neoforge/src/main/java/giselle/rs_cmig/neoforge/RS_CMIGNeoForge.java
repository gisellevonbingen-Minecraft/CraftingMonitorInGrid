package giselle.rs_cmig.neoforge;

import giselle.rs_cmig.common.ClientEventHandlers;
import giselle.rs_cmig.common.CommonEventHandlers;
import giselle.rs_cmig.common.RS_CMIG;
import giselle.rs_cmig.common.network.AbstractMessage;
import giselle.rs_cmig.common.network.MessageBuilder;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(RS_CMIG.MODID)
public class RS_CMIGNeoForge
{
	public RS_CMIGNeoForge(IEventBus modBus, ModContainer modContainer, Dist dist)
	{
		modBus.addListener(this::onRegisterPayloadHandlers);

		var forge_bus = NeoForge.EVENT_BUS;
		forge_bus.addListener((PlayerContainerEvent.Open e) -> CommonEventHandlers.onPlayerContainerOpen(e.getEntity(), e.getContainer()));

		if (dist.isClient())
		{
			forge_bus.addListener((ScreenEvent.Closing e) -> ClientEventHandlers.onScreenClosing(e.getScreen()));
		}

	}

	private void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent e)
	{
		PayloadRegistrar registrar = e.registrar(RS_CMIG.MODID);
		RS_CMIG.registerMessages(new RS_CMIG.MessageRegistrar()
		{
			@Override
			public <MESSAGE extends AbstractMessage> void playToServer(MessageBuilder<MESSAGE> message)
			{
				registrar.playToServer(message.type(), message.codec(), (payload, context) -> payload.handle(context.player()));
			}

			@Override
			public <MESSAGE extends AbstractMessage> void playToClient(MessageBuilder<MESSAGE> message)
			{
				registrar.playToClient(message.type(), message.codec(), (payload, context) -> payload.handle(context.player()));
			}

		});
	}

}
