package dev.nikos.visuals.module;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    public final String name;
    public boolean enabled;
    public final List<Setting> settings = new ArrayList<>();

    protected Module(String name) { this.name = name; }

    protected Setting add(Setting s) { settings.add(s); return s; }

    public void toggle() { enabled = !enabled; }
}
