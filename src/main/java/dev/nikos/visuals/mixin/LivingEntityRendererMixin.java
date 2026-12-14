package dev.nikos.visuals.mixin;

import dev.nikos.visuals.module.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @Inject(method = "hasLabel", at = @At("HEAD"), cancellable = true)
    private void nikos$nameTag(LivingEntity entity, double squaredDistance, CallbackInfoReturnable<Boolean> cir) {
        if (Modules.NAME_TAG.enabled && entity instanceof PlayerEntity && entity != MinecraftClient.getInstance().player) {
            cir.setReturnValue(true);
        }
    }
}
