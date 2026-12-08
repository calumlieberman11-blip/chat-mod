package com.matrixcore.modules.combat;

import com.matrixcore.event.Subscribe;
import com.matrixcore.event.TickEvent;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.BoolSetting;
import com.matrixcore.setting.EnumSetting;
import com.matrixcore.setting.NumSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class KillAura extends Module {
    private final NumSetting range = num("Range", 4.0, 2.0, 6.0, 0.5);
    private final EnumSetting<TargetMode> targetMode = choice("Target", TargetMode.ARMOR);
    private final BoolSetting swing = bool("Swing Hand", true);

    public KillAura() { super("KillAura", Category.COMBAT); }

    @Subscribe private void onTick(TickEvent e) {
        if (mc.player == null || mc.targetedEntity == null) return;
        Entity target = mc.targetedEntity;
        if (!(target instanceof PlayerEntity)) return;
        if (target.distanceTo(mc.player) <= range.get()) {
            if (swing.get()) mc.player.swingHand(Hand.MAIN_HAND);
            mc.interactionManager.attackEntity(mc.player, target);
        }
    }

    public enum TargetMode { ARMOR, HEALTH, DISTANCE }
}