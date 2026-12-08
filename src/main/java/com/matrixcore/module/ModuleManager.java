package com.matrixcore.module;

import com.matrixcore.gui.ClickGui;
import com.matrixcore.modules.base.BaseFinder;
import com.matrixcore.modules.combat.KillAura;
import com.matrixcore.modules.movement.Speed;
import com.matrixcore.modules.visuals.Esp;
import com.matrixcore.modules.visuals.Tracers;
import com.matrixcore.modules.visuals.StorageEsp;
import com.matrixcore.modules.visuals.FullBright;
import com.matrixcore.util.Keys;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import java.util.*;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    private final Set<Integer> held = new HashSet<>();
    private boolean guiKeyHeld;

    public void init() {
        modules.addAll(List.of(
                new Esp(), new Tracers(), new StorageEsp(), new FullBright(),
                new KillAura(), new Speed(),
                BaseFinder.INSTANCE
        ));
    }

    public List<Module> all() { return modules; }
    public List<Module> byCategory(Category c) { return modules.stream().filter(m -> m.category == c).toList(); }

    public void pollKeys() {
        Minecraft mc = Minecraft.getInstance();

        // CHANGED: GLFW.GLFW_KEY_RIGHT_SHIFT -> GLFW.GLFW_KEY_HOME
        boolean g = Keys.down(GLFW.GLFW_KEY_HOME);

        if (g && !guiKeyHeld && mc.screen == null) {
            mc.setScreen(new ClickGui());
        }
        guiKeyHeld = g;

        if (mc.screen != null) return;
        for (Module m : modules) {
            if (m.keybind < 0) continue;
            boolean d = Keys.down(m.keybind);
            if (d && held.add(m.keybind)) m.toggle();
            else if (!d) held.remove(m.keybind);
        }
    }
}