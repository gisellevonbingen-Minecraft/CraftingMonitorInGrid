package giselle.rs_cmig.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import giselle.rs_cmig.common.CommonEventHandlers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;

@Mixin(value = ServerPlayer.class, remap = false)
public abstract class ServerPlayerMixin
{
	@Inject(method = "initMenu", remap = false, at = @At("TAIL"))
	private void rs_cmig$onMenuInitialized(AbstractContainerMenu menu, CallbackInfo ci)
	{
		CommonEventHandlers.onPlayerContainerOpen((ServerPlayer) (Object) this, menu);
	}

}
