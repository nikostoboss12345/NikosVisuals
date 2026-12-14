package dev.nikos.visuals.mixin;

import dev.nikos.visuals.module.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
    private void nikos$swing(CallbackInfoReturnable<Integer> cir) {
        if (!Modules.ANIMATIONS.enabled) return;
        if ((Object) this != MinecraftClient.getInstance().player) return;
        cir.setReturnValue((int) Modules.ANIMATIONS.swingDuration.get());
    }
}
