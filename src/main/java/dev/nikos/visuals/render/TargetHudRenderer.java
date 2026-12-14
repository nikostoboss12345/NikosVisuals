package dev.nikos.visuals.render;

import dev.nikos.visuals.NikosVisualsClient;
import dev.nikos.visuals.module.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public final class TargetHudRenderer {
    private TargetHudRenderer() {}

    public static void render(DrawContext ctx, RenderTickCounter tick) {
        if (!Modules.TARGET_HUD.enabled) return;
        LivingEntity t = NikosVisualsClient.target;
        if (t == null) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        TextRenderer tr = mc.textRenderer;
        int bw = 150, bh = 44;
        int x = (int) (ctx.getScaledWindowWidth() * Modules.TARGET_HUD.posX.get()) - bw / 2;
        int y = (int) (ctx.getScaledWindowHeight() * Modules.TARGET_HUD.posY.get()) - bh / 2;

        ctx.fill(x, y, x + bw, y + bh, 0xB0101010);
        ctx.fill(x, y, x + 2, y + bh, 0xFF55AAFF);

        int textX = x + 8;
        if (t instanceof AbstractClientPlayerEntity p) {
            PlayerSkinDrawer.draw(ctx, p.getSkinTextures(), x + 6, y + 6, 32);
            textX = x + 44;
        }
        ctx.drawText(tr, t.getName().getString(), textX, y + 6, 0xFFFFFFFF, true);

        float hp = Math.max(0, t.getHealth() + t.getAbsorptionAmount());
        float frac = MathHelper.clamp(t.getHealth() / t.getMaxHealth(), 0f, 1f);
        int barX = textX, barW = x + bw - 6 - barX, barY = y + 20;
        ctx.fill(barX, barY, barX + barW, barY + 8, 0xFF303030);
        int color = 0xFF000000 | MathHelper.hsvToRgb(frac / 3f, 0.9f, 1f);
        ctx.fill(barX, barY, barX + (int) (barW * frac), barY + 8, color);
        ctx.drawText(tr, String.format("%.1f HP", hp), barX, y + 31, 0xFFDDDDDD, true);
    }
}
