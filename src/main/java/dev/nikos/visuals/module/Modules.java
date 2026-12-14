package dev.nikos.visuals.module;

import dev.nikos.visuals.mixin.GameRendererAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Objects;

public final class Modules {
    private Modules() {}

    public static final Saturation SATURATION = new Saturation();
    public static final Animations ANIMATIONS = new Animations();
    public static final ViewModel VIEW_MODEL = new ViewModel();
    public static final TargetHud TARGET_HUD = new TargetHud();
    public static final TargetRender TARGET_RENDER = new TargetRender();
    public static final HitSound HIT_SOUND = new HitSound();
    public static final NameTag NAME_TAG = new NameTag();
    public static final Tracers TRACERS = new Tracers();

    public static final List<Module> ALL = List.of(
            SATURATION, ANIMATIONS, VIEW_MODEL, TARGET_HUD,
            TARGET_RENDER, HIT_SOUND, NAME_TAG, TRACERS);

    /** Color Saturation - post-process shader, 5 presets: 0.0 / 0.5 / 1.5 / 2.0 / 3.0 (6th = neutral 1.0) */
    public static final class Saturation extends Module {
        public final Setting level = add(new Setting("Level", 0, 4, 1, 2));
        private static final Identifier[] IDS = new Identifier[6];
        static { for (int i = 0; i < 6; i++) IDS[i] = Identifier.of("nikosvisuals", "saturation_" + i); }
        private Identifier applied;

        public Saturation() { super("Color Saturation"); }

        public void reset() { applied = null; }

        public void tick(MinecraftClient mc) {
            Identifier want;
            if (enabled) want = IDS[(int) level.get()];
            else want = applied != null ? IDS[5] : null;
            if (!Objects.equals(want, applied) && want != null) {
                ((GameRendererAccessor) mc.gameRenderer).nikos$setPostProcesso
