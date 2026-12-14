package dev.nikos.visuals.module;

import net.minecraft.util.math.MathHelper;

public final class Setting {
    public final String name;
    public final float min, max, step;
    public float value;

    public Setting(String name, float min, float max, float step, float def) {
        this.name = name; this.min = min; this.max = max; this.step = step; this.value = def;
    }

    public void set(float v) {
        v = MathHelper.clamp(v, min, max);
        if (step > 0) v = Math.round((v - min) / step) * step + min;
        value = MathHelper.clamp(v, min, max);
    }

    public float get() { return value; }

    public String display() {
        return step >= 1 ? String.valueOf((int) value) : String.format("%.2f", value);
    }
}
