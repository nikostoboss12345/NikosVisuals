package dev.nikos.visuals;

import dev.nikos.visuals.gui.ModuleScreen;
import dev.nikos.visuals.module.Modules;
import dev.nikos.visuals.render.TargetHudRenderer;
import dev.nikos.visuals.render.WorldVisuals;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public class NikosVisualsClient implements ClientModInitializer {
    /** Last entity you attacked (used by Target HUD and Target Render). */
    public static LivingEntity target;
    private static long targetTime;
    private static KeyBinding guiKey;

    @Override
    public void onInitializeClient() {
        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nikosvisuals.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.nikosvisuals"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (guiKey.wasPressed()) mc.setScreen(new ModuleScreen());
            Modules.SATURATION.tick(mc);
            if (target != null && (!target.isAlive() || System.currentTimeMillis() - targetTime > 5000)) target = null;
        });

        ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> Modules.SATURATION.reset());

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClient && entity instanceof LivingEntity living) {
                target = living;
                targetTime = System.currentTimeMillis();
                if (Modules.HIT_SOUND.enabled) {
                    MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.master(
                            Modules.HIT_SOUND.event(), Modules.HIT_SOUND.pitch.get(), Modules.HIT_SOUND.volume.get()));
                }
            }
            return ActionResult.PASS;
        });

        HudRenderCallback.EVENT.register(TargetHudRenderer::render);
        WorldRenderEvents.LAST.register(WorldVisuals::render);
    }
}
