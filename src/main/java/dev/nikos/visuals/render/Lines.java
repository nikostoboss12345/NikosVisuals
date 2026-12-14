package dev.nikos.visuals.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.*;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

/** Tiny helper for drawing coloured GL lines through walls. Coordinates are relative to the camera. */
public final class Lines {
    private final Matrix4f m;
    private BufferBuilder b;
    private int n;

    public Lines(Matrix4f m) { this.m = m; }

    private BufferBuilder buf() {
        if (b == null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableDepthTest();
            b = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        }
        return b;
    }

    public void line(Vec3d a, Vec3d c, int argb) {
        BufferBuilder bb = buf();
        bb.vertex(m, (float) a.x, (float) a.y, (float) a.z).color(argb);
        bb.vertex(m, (float) c.x, (float) c.y, (float) c.z).color(argb);
        n += 2;
    }

    public void box(Box x, int argb) {
        Vec3d[] c = {
                new Vec3d(x.minX, x.minY, x.minZ), new Vec3d(x.maxX, x.minY, x.minZ),
                new Vec3d(x.maxX, x.minY, x.maxZ), new Vec3d(x.minX, x.minY, x.maxZ),
                new Vec3d(x.minX, x.maxY, x.minZ), new Vec3d(x.maxX, x.maxY, x.minZ),
                new Vec3d(x.maxX, x.maxY, x.maxZ), new Vec3d(x.minX, x.maxY, x.maxZ)};
        int[][] e = {{0,1},{1,2},{2,3},{3,0},{4,5},{5,6},{6,7},{7,4},{0,4},{1,5},{2,6},{3,7}};
        for (int[] p : e) line(c[p[0]], c[p[1]], argb);
    }

    public void end() {
        if (b != null && n > 0) {
            BufferRenderer.drawWithGlobalProgram(b.end());
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }
}
