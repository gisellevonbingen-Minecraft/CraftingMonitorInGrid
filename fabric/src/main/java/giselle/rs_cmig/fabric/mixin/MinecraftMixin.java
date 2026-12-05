package giselle.rs_cmig.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import giselle.rs_cmig.common.ClientEventHandlers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

@Mixin(value = Minecraft.class, remap = false)
public abstract class MinecraftMixin
{
	@Shadow(remap = false)
	Screen screen;

	@Inject(method = "setScreen", remap = false, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;removed()V", remap = false))
	private void rs_cmig$onScreenClosing(Screen nextScreen, CallbackInfo ci)
	{
		if (this.screen != nextScreen)
		{
			ClientEventHandlers.onScreenClosing(this.screen);
		}

	}

}
