package giselle.rs_cmig.client.mixin;

import java.util.OptionalInt;

import org.spongepowered.asm.mixin.Mixin;

import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorScreen;

import giselle.rs_cmig.client.IAutocraftingMonitorScreenExtension;

@Mixin(value = AutocraftingMonitorScreen.class, remap = false)
public abstract class AutocraftingMonitorScreenMixin implements IAutocraftingMonitorScreenExtension
{
	private OptionalInt rs_cmig$gridContainerId = OptionalInt.empty();

	@Override
	public void rs_cmig$setGridContainerId(OptionalInt gridContainerId)
	{
		this.rs_cmig$gridContainerId = gridContainerId;
	}

	@Override
	public OptionalInt rs_cmig$getGridContainerId()
	{
		return this.rs_cmig$gridContainerId;
	}

}
