package giselle.rs_cmig.common;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;

public record GridSource(Type type, LevelBlockPos position, PlayerSlotReference slotReference)
{
	public static GridSource of(LevelBlockPos position)
	{
		return new GridSource(Type.BlockEntity, position, null);
	}

	public static GridSource of(PlayerSlotReference slotReference)
	{
		return new GridSource(Type.SlotReference, null, slotReference);
	}

	public static enum Type
	{
		BlockEntity,
		SlotReference,
	}

}
