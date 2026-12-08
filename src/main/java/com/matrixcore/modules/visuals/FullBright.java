package com.matrixcore.modules.visuals;

import com.matrixcore.event.Subscribe;
import com.matrixcore.event.TickEvent;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class FullBright extends Module {
    public FullBright() { super("FullBright", Category.VISUALS); }
    
    @Subscribe private void tick(TickEvent e) {
        if (mc.player != null) {
            mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false));
        }
    }
    
    @Override protected void onDisable() {
        if (mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION);
    }
}