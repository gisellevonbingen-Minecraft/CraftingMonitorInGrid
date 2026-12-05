package giselle.rs_cmig.common.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import com.refinedmods.refinedstorage.common.api.support.network.item.NetworkItemContext;

import giselle.rs_cmig.client.INetworkItemContextHolder;

@Pseudo
@Mixin(targets = {"com.refinedmods.refinedstorage.common.grid.WirelessGrid", "com.refinedmods.refinedstorage.quartzarsenal.common.wirelesscraftinggrid.WirelessCraftingGrid"}, remap = false)
public abstract class WirelessGridMixin implements INetworkItemContextHolder
{
	@Shadow(remap = false)
	NetworkItemContext context;

	@Override
	public NetworkItemContext rs_cmig$getContext()
	{
		return this.context;
	}

}
