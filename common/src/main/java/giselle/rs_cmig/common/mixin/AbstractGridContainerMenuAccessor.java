package giselle.rs_cmig.common.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import com.refinedmods.refinedstorage.common.api.grid.Grid;
import com.refinedmods.refinedstorage.common.grid.AbstractGridContainerMenu;

@Mixin(AbstractGridContainerMenu.class)
public interface AbstractGridContainerMenuAccessor
{
	@Accessor("grid")
	Grid getGrid();
}
