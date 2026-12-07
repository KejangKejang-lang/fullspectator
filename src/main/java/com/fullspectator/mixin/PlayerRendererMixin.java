package com.fullspectator.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.player.PlayerModelPart;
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
        m.hat.visible = p.isPartVisible(PlayerModelPart.HAT);
        m.jacket.visible = p.isPartVisible(PlayerModelPart.JACKET);
        m.leftPants.visible = p.isPartVisible(PlayerModelPart.LEFT_PANTS_LEG);
        m.rightPants.visible = p.isPartVisible(PlayerModelPart.RIGHT_PANTS_LEG);
        m.leftSleeve.visible = p.isPartVisible(PlayerModelPart.LEFT_SLEEVE);
        m.rightSleeve.visible = p.isPartVisible(PlayerModelPart.RIGHT_SLEEVE);
    }
}
