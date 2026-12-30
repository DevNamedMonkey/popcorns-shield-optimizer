package com.MR_POPCORN_9234.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class ItemInHandRendererMixin {
    @Shadow private float equipProgressMainHand;
    @Shadow private float equipProgressOffHand;
    @Shadow private float lastEquipProgressMainHand;
    @Shadow private float lastEquipProgressOffHand;

    @Inject(method = "updateHeldItems", at = @At("TAIL"))
    private void popcornShieldOptimizer$snapShieldRaise(CallbackInfo ci) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || !player.isUsingItem() || !(player.getActiveItem().getItem() instanceof ShieldItem)) {
            return;
        }

        // The shield keeps its normal use/block pose. Snap its hand's equip interpolation
        // so the transition does not sweep through the screen when blocking starts.
        if (player.getActiveHand() == net.minecraft.util.Hand.MAIN_HAND) {
            equipProgressMainHand = 1.0F;
            lastEquipProgressMainHand = 1.0F;
        } else {
            equipProgressOffHand = 1.0F;
            lastEquipProgressOffHand = 1.0F;
        }
    }
}

