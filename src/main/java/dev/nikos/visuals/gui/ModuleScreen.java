package dev.nikos.visuals.gui;

import dev.nikos.visuals.module.Module;
import dev.nikos.visuals.module.Modules;
import dev.nikos.visuals.module.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.List;

public class ModuleScreen extends Screen {
    public ModuleScreen() { super(Text.literal("NikosVisuals")); }

    private static Text label(Module m) {
        return Text.literal(m.name + ": " + (m.enabled ? "\u00a7aON" : "\u00a7cOFF"));
    }

    @Override
    protected void init() {
        List<Module> all = Modules.ALL;
        int cw = 120, gap = 6, cols = 4, rowH = 22;
        int x0 = (width - (cols * (cw + gap) - gap)) / 2;

        int row0Max = 0;
        for (int i = 0; i < Math.min(cols, all.size()); i++) row0Max = Math.max(row0Max, (1 + all.get(i).settings.size()) * rowH);

        for (int i = 0; i < all.size(); i++) {
            Module m = all.get(i);
            int x = x0 + (i % cols) * (cw + gap);
            int y = i / cols == 0 ? 34 : 34 + row0Max + 10;

            addDrawableChild(ButtonWidget.builder(label(m), b -> { m.toggle(); b.setMessage(label(m)); })
                    .dimensions(x, y, cw, 20).build());
            for (Setting s : m.settings) {
                y += rowH;
                addDrawableChild(new SettingSlider(x, y, cw, 20, s));
            }
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, "NikosVisuals", width / 2, 14, 0xFFFFFFFF);
    }

    private static final class SettingSlider extends SliderWidget {
        private final Setting s;

        SettingSlider(int x, int y, int w, int h, Setting s) {
            super(x, y, w, h, Text.empty(), (s.value - s.min) / (s.max - s.min));
            this.s = s;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            if (s == null) return;
            setMessage(Text.literal(s.name + ": " + s.display()));
        }

        @Override
        protected void applyValue() {
            s.set(s.min + (float) value * (s.max - s.min));
        }
    }
}
