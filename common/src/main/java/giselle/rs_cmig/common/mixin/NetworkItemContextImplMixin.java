package giselle.rs_cmig.common.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;

import giselle.rs_cmig.client.ISlotReferenceHolder;

@Mixin(targets = "com.refinedmods.refinedstorage.common.support.network.item.NetworkItemContextImpl", remap = false)
public abstract class NetworkItemContextImplMixin implements ISlotReferenceHolder
{
	@Shadow(remap = false)
	@Final
	private PlayerSlotReference playerSlotReference;

	@Override
	public PlayerSlotReference rs_cmig$getSlotReference()
	{
		return this.playerSlotReference;
	}

}
