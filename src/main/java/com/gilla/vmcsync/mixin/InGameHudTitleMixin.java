package com.gilla.vmcsync.mixin;

import com.gilla.vmcsync.GillaVmcSyncClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudTitleMixin {
    @Inject(method = "setTitle", at = @At("HEAD"))
    private void gillaVmcSync$onSetTitle(Text title, CallbackInfo ci) {
        GillaVmcSyncClient.handleTitle(title);
    }
}
