package com.fullspectator.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class PlayerRendererMixin {
    @Inject(method = "setModelPose", at = @At("TAIL"))
    private void fullspectator$fullBody(AbstractClientPlayerEntity p, CallbackInfo ci) {
        if (!p.isSpectator()) return;
        PlayerEntityModel<AbstractClientPlayerEntity> m =
                ((PlayerEntityRenderer) (Object) this).getModel();
        m.setVisible(true);
    }
}
