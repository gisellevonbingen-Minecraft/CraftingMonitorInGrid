package giselle.rs_cmig.common;

import com.refinedmods.refinedstorage.common.api.support.slotreference.SlotReference;

public record GridSource(Type type, LevelBlockPos position, SlotReference slotReference)
{
	public static GridSource of(LevelBlockPos position)
	{
		return new GridSource(Type.BlockEntity, position, null);
	}

	public static GridSource of(SlotReference slotReference)
	{
		return new GridSource(Type.SlotReference, null, slotReference);
	}

	public static enum Type
	{
		BlockEntity,
		SlotReference,
	}

}
