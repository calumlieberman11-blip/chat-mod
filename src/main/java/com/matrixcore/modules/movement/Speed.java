package com.matrixcore.modules.movement;

import com.matrixcore.event.Subscribe;
import com.matrixcore.event.TickEvent;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.NumSetting;

public class Speed extends Module {
    private final NumSetting speed = num("Speed", 1.2, 1.0, 3.0, 0.1);

    public Speed() { super("Speed", Category.MOVEMENT); }

    @Subscribe private void onTick(TickEvent e) {
        if (mc.player == null) return;
        if (mc.player.onGround) {
            mc.player.setVelocity(mc.player.getVelocity().x * speed.get(), 0, mc.player.getVelocity().z * speed.get());
        }
    }
}