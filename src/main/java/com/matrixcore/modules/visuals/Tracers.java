package com.matrixcore.modules.visuals;

import com.matrixcore.event.Render3DEvent;
import com.matrixcore.event.Subscribe;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.NumSetting;
import com.matrixcore.util.RenderUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class Tracers extends Module {
    private final NumSetting range = num("Range", 128, 16, 256, 8);

    public Tracers() { super("Tracers", Category.VISUALS); }

    @Subscribe private void onRender(Render3DEvent e) {
        if (mc.level == null || mc.player == null) return;
        var cam = mc.gameRenderer.getMainCamera();
        Vec3 look = Vec3.directionFromRotation(cam.getXRot(), cam.getYRot());
        Vec3 start = e.cam().add(look);
        for (Entity ent : mc.level.getEntities().getAll()) {
            if (!(ent instanceof Player p) || p == mc.player || p.distanceTo(mc.player) > range.get()) continue;
            RenderUtil.line(e, start, p.getBoundingBox().getCenter(), 0xFF40C0FF);
        }
    }
}