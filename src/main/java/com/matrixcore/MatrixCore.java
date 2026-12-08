package com.matrixcore;

import com.matrixcore.config.ConfigManager;
import com.matrixcore.event.EventBus;
import com.matrixcore.event.Render3DEvent;
import com.matrixcore.event.TickEvent;
import com.matrixcore.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;

public class MatrixCore implements ClientModInitializer {
    public static final EventBus BUS = new EventBus();
    public static final ModuleManager MODULES = new ModuleManager();
    public static final ConfigManager CONFIG = new ConfigManager();

    @Override public void onInitializeClient() {
        MODULES.init();
        CONFIG.loadLast();

        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            MODULES.pollKeys();
            if (c.player != null && c.level != null) {
                BUS.post(new TickEvent());
            }
        });

        WorldRenderEvents.AFTER_TRANSLUCENT.register(ctx ->
            BUS.post(new Render3DEvent(ctx.matrixStack(), ctx.consumers(),
                    ctx.camera().getPosition(),
                    ctx.tickCounter().getGameTimeDeltaPartialTick(false))));
    }
}