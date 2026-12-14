package dev.nikos.visuals.render;

import dev.nikos.visuals.NikosVisualsClient;
import dev.nikos.visuals.module.Modules;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class WorldVisuals {
    private WorldVisuals() {}

    public static void render(WorldRenderContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || ctx.matrixStack() == null) return;

        boolean tracers = Modules.TRACERS.enabled;
        LivingEntity target = NikosVisualsClient.target;
        boolean targetBox = Modules.TARGET_RENDER.enabled && target != null;
        if (!tracers && !targetBox) return;

        Vec3d cam = ctx.camera().getPos();
        float td = ctx.tickCounter().getTickDelta(true);
        Matrix4f m = ctx.matrixStack().peek().getPositionMatrix();
        Lines lines = new Lines(m);

        if (tracers) {
            Vec3d start = Vec3d.fromPolar(ctx.camera().getPitch(), ctx.camera().getYaw()).multiply(0.5);
            int col = 0xFF000000 | MathHelper.hsvToRgb(Modules.TRACERS.hue.get(), 1f, 1f);
            float range = Modules.TRACERS.range.get();
            for (Entity e : ctx.world().getEntities()) {
                if (!(e instanceof PlayerEntity) || e == mc.player || !e.isAlive()) continue;
                if (mc.player.distanceTo(e) > range) continue;
                Vec3d p = e.getLerpedPos(td).add(0, e.getHeight() / 2.0, 0).subtract(cam);
                lines.line(start, p, col);
            }
        }

        if (targetBox) {
            Vec3d d = target.getLerpedPos(td).subtract(target.getPos());
            Box bb = target.getBoundingBox().offset(d).offset(cam.negate());
            lines.box(bb, 0xFF000000 | MathHelper.hsvToRgb(Modules.TARGET_RENDER.hue.get(), 1f, 1f));
        }

        lines.end();
    }
}
