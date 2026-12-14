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

    /** Color Saturation - post-process shader, 5 presets: 0.0 / 0.5 / 1.5 / 2.0 / 3.0 */
    public static final class Saturation extends Module {
        public final Setting level = add(new Setting("Level", 0, 4, 1, 2));
        private static final Identifier[] IDS = new Identifier[5];
        static { for (int i = 0; i < 5; i++) IDS[i] = Identifier.of("nikosvisuals", "saturation_" + i); }
        private Identifier applied;

        public Saturation() { super("Color Saturation"); }

        public void reset() { applied = null; }

        public void tick(MinecraftClient mc) {
            Identifier want = enabled ? IDS[(int) level.get()] : null;
            if (!Objects.equals(want, applied)) {
                if (want == null) mc.gameRenderer.disablePostProcessor();
                else ((GameRendererAccessor) mc.gameRenderer).nikos$setPostProcessor(want);
                applied = want;
            }
        }
    }

    /** Animations - swing duration of your hand (vanilla = 6) */
    public static final class Animations extends Module {
        public final Setting swingDuration = add(new Setting("Swing Duration", 1, 20, 1, 12));
        public Animations() { super("Animations"); }
    }

    /** View Model - position and size of held item */
    public static final class ViewModel extends Module {
        public final Setting x = add(new Setting("X", -1f, 1f, 0.05f, 0f));
        public final Setting y = add(new Setting("Y", -1f, 1f, 0.05f, 0f));
        public final Setting z = add(new Setting("Z", -1.5f, 1f, 0.05f, 0f));
        public final Setting scale = add(new Setting("Scale", 0.1f, 2f, 0.05f, 1f));
        public ViewModel() { super("View Model"); }
    }

    /** Target HUD - panel with the last attacked entity */
    public static final class TargetHud extends Module {
        public final Setting posX = add(new Setting("Pos X", 0f, 1f, 0.01f, 0.55f));
        public final Setting posY = add(new Setting("Pos Y", 0f, 1f, 0.01f, 0.6f));
        public TargetHud() { super("Target HUD"); }
    }

    /** Target Render - box around the target in the world */
    public static final class TargetRender extends Module {
        public final Setting hue = add(new Setting("Hue", 0f, 1f, 0.01f, 0f));
        public TargetRender() { super("Target Render"); }
    }

    /** Hit Sound - 0 Orb, 1 Crit, 2 Ding, 3 Level up */
    public static final class HitSound extends Module {
        public final Setting sound = add(new Setting("Sound", 0, 3, 1, 0));
        public final Setting volume = add(new Setting("Volume", 0f, 1f, 0.05f, 0.8f));
        public final Setting pitch = add(new Setting("Pitch", 0.5f, 2f, 0.05f, 1f));
        public HitSound() { super("Hit Sound"); }

        public SoundEvent event() {
            return switch ((int) sound.get()) {
                case 1 -> SoundEvents.ENTITY_PLAYER_ATTACK_CRIT;
                case 2 -> SoundEvents.ENTITY_ARROW_HIT_PLAYER;
                case 3 -> SoundEvents.ENTITY_PLAYER_LEVELUP;
                default -> SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
            };
        }
    }

    /** Name Tag - always show nametags of other players (also while sneaking) */
    public static final class NameTag extends Module {
        public NameTag() { super("Name Tag"); }
    }

    /** Tracers - lines from the crosshair to players */
    public static final class Tracers extends Module {
        public final Setting hue = add(new Setting("Hue", 0f, 1f, 0.01f, 0.5f));
        public final Setting range = add(new Setting("Range", 8f, 256f, 1f, 128f));
        public Tracers() { super("Tracers"); }
    }
}
