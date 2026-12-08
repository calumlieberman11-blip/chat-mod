package com.matrixcore.modules.visuals;

import com.matrixcore.event.Render3DEvent;
import com.matrixcore.event.Subscribe;
import com.matrixcore.event.TickEvent;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.BoolSetting;
import com.matrixcore.setting.EnumSetting;
import com.matrixcore.setting.NumSetting;
import com.matrixcore.util.RenderUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import java.util.*;

public class Esp extends Module {
    public enum Mode { BOX, GLOW, BOTH }
    private final EnumSetting<Mode> mode = choice("Mode", Mode.BOTH);
    private final NumSetting range = num("Range", 128, 16, 256, 8);
    private final BoolSetting healthColor = bool("Health Color", true);
    private final Set<Entity> glowing = new HashSet<>();

    public Esp() { super("ESP", Category.VISUALS); }

    @Subscribe private void onRender(Render3DEvent e) {
        if (mc.level == null || mc.player == null || mode.get() == Mode.GLOW) return;
        for (Entity ent : mc.level.getEntities().getAll()) {
            if (!(ent instanceof Player p) || p == mc.player) continue;
            if (p.distanceTo(mc.player) > range.get()) continue;
            double dx = (p.getX() - p.xo) * (e.partial() - 1);
            double dy = (p.getY() - p.yo) * (e.partial() - 1);
            double dz = (p.getZ() - p.zo) * (e.partial() - 1);
            AABB bb = p.getBoundingBox().move(dx, dy, dz);
            RenderUtil.box(e, bb, healthColor.get() ? healthColor(p) : 0xFFFF3030);
        }
    }

    @Subscribe private void onTick(TickEvent e) {
        if (mode.get() == Mode.BOTH) { clearGlow(); return; }
        for (Entity ent : mc.level.getEntities().getAll())
            if (ent instanceof Player p && p != mc.player && glowing.add(p)) p.setGlowingTag(true);
    }

    private static int healthColor(Player p) {
        float f = Math.max(0, Math.min(1, p.getHealth() / p.getMaxHealth()));
        return 0xFF000000 | ((int)(255 * (1 - f)) << 16) | ((int)(255 * f) << 8);
    }
    private void clearGlow() { glowing.forEach(en -> en.setGlowingTag(false)); glowing.clear(); }
    @Override protected void onDisable() { clearGlow(); }
}