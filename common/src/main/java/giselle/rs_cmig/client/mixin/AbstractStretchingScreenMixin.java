package giselle.rs_cmig.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.refinedmods.refinedstorage.common.grid.screen.AbstractGridScreen;
import com.refinedmods.refinedstorage.common.support.AbstractBaseContainerMenu;
import com.refinedmods.refinedstorage.common.support.AbstractBaseScreen;
import com.refinedmods.refinedstorage.common.support.stretching.AbstractStretchingScreen;
import com.refinedmods.refinedstorage.common.support.stretching.ScreenSizeListener;

import giselle.rs_cmig.client.screen.AutocraftingMonitorButton;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

@Mixin(value = AbstractStretchingScreen.class, remap = false)
public abstract class AbstractStretchingScreenMixin<T extends AbstractBaseContainerMenu & ScreenSizeListener> extends AbstractBaseScreen<T>
{
	protected AbstractStretchingScreenMixin(T menu, Inventory playerInventory, Component title, int imageWidth, int imageHeight)
	{
		super(menu, playerInventory, title, imageWidth, imageHeight);
	}

	@Inject(method = "init()V", at = @At("TAIL"), remap = false)
	private void init(CallbackInfo ci)
	{
		if ((Object) this instanceof AbstractGridScreen)
		{
			this.addSideButton(new AutocraftingMonitorButton(this.menu.containerId));
		}

	}

}
