package giselle.rs_cmig.client.screen;

import java.util.Collections;
import java.util.List;

import com.refinedmods.refinedstorage.common.Platform;
import com.refinedmods.refinedstorage.common.content.Blocks;
import com.refinedmods.refinedstorage.common.support.widget.AbstractSideButtonWidget;

import giselle.rs_cmig.client.CursorUtils;
import giselle.rs_cmig.common.ClientEventHandlers;
import giselle.rs_cmig.common.LevelBlockPos;
import giselle.rs_cmig.common.RS_CMIG;
import giselle.rs_cmig.common.network.SAutocraftingMonitorOpenRequestMessage;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;

public class AutocraftingMonitorButton extends AbstractSideButtonWidget
{
	private static final MutableComponent TITLE = Blocks.INSTANCE.getAutocraftingMonitor().get(Blocks.COLOR).getName();
	private static final Component HELP_ON = Component.translatable("gui.rs_cmig.autocrafting_monitor.on").withStyle(ChatFormatting.GRAY);
	private static final Component HELP_OFF = Component.translatable("gui.rs_cmig.autocrafting_monitor.off").withStyle(ChatFormatting.GRAY);
	private static final Identifier TEXTURE_OFF = RS_CMIG.rl("widget/side_button/grid/autocrafting_monitor/off");
	private static final Identifier TEXTURE_ON = RS_CMIG.rl("widget/side_button/grid/autocrafting_monitor/on");

	private final int containerId;

	public AutocraftingMonitorButton(int containerId)
	{
		super(_ ->
		{
			LevelBlockPos autocraftingMonitor = ClientEventHandlers.getAutocraftingMonitor(containerId);

			if (autocraftingMonitor != null)
			{
				CursorUtils.rememberCursor();
				Platform.INSTANCE.sendPacketToServer(new SAutocraftingMonitorOpenRequestMessage(autocraftingMonitor));
			}

		});
		this.containerId = containerId;
		this.active = ClientEventHandlers.getAutocraftingMonitor(this.containerId) != null;
	}

	@Override
	public void extractContents(GuiGraphicsExtractor arg0, int arg1, int arg2, float arg3)
	{
		this.active = ClientEventHandlers.getAutocraftingMonitor(this.containerId) != null;

		super.extractContents(arg0, arg1, arg2, arg3);
	}

	@Override
	protected Identifier getSprite()
	{
		return this.active ? TEXTURE_ON : TEXTURE_OFF;
	}

	@Override
	protected MutableComponent getTitle()
	{
		return TITLE;
	}

	@Override
	protected List<MutableComponent> getSubText()
	{
		return Collections.emptyList();
	}

	@Override
	protected Component getHelpText()
	{
		return this.active ? HELP_ON : HELP_OFF;
	}

}
