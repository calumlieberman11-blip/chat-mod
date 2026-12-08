package com.matrixcore.module;

import com.matrixcore.MatrixCore;
import com.matrixcore.setting.BoolSetting;
import com.matrixcore.setting.EnumSetting;
import com.matrixcore.setting.NumSetting;
import com.matrixcore.setting.Setting;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    public final String name;
    public final Category category;
    public final List<Setting<?>> settings = new ArrayList<>();
    public int keybind = -1;
    public boolean expanded;
    private boolean enabled;
    protected final Minecraft mc = Minecraft.getInstance();

    protected Module(String name, Category c) {
        this.name = name;
        this.category = c;
    }

    protected <T> Setting<T> addSetting(Setting<T> s) { settings.add(s); return s; }
    protected BoolSetting bool(String n, boolean d) { var s = new BoolSetting(n, d); return addSetting(s); }
    protected NumSetting num(String n, double d, double mn, double mx, double st) {
        var s = new NumSetting(n, d, mn, mx, st); return addSetting(s);
    }
    protected <E extends Enum<E>> EnumSetting<E> choice(String n, E d) {
        var s = new EnumSetting<>(n, d); return addSetting(s);
    }

    public boolean isEnabled() { return enabled; }
    public void toggle() { setEnabled(!enabled); }
    public void setEnabled(boolean on) {
        if (on == enabled) return;
        enabled = on;
        if (on) { MatrixCore.BUS.register(this); onEnable(); }
        else { MatrixCore.BUS.unregister(this); onDisable(); }
    }
    protected void onEnable() {}
    protected void onDisable() {}
}