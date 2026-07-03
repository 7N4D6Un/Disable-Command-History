package com.fletime.disablecommandhistory.mixin;

import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(ChatComponent.class)
public class DisableChatComponentMixin {

    @Inject(method = "addRecentChat", at = @At("HEAD"), cancellable = true)
    private void disableAddRecentChat(String message, CallbackInfo ci) {
        if (message != null && message.startsWith("/")) {
            ci.cancel();
        }
    }
}
