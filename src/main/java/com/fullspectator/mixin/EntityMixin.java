package com.fullspectator.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    private void fullspectator$showInvisible(PlayerEntity viewer, CallbackInfoReturnable<Boolean> cir) {
        if (viewer != null && viewer == MinecraftClient.getInstance().player) {
            cir.setReturnValue(false);
        }
    }
}
