package com.matrixcore.modules.visuals;

import com.matrixcore.event.Render3DEvent;
import com.matrixcore.event.Subscribe;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.NumSetting;
import com.matrixcore.util.RenderUtil;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;

public class StorageEsp extends Module {
    private final NumSetting chunks = num("Chunk Radius", 4, 1, 10, 1);

    public StorageEsp() { super("StorageESP", Category.VISUALS); }

    @Subscribe private void onRender(Render3DEvent e) {
        if (mc.level == null || mc.player == null) return;
        var cp = mc.player.chunkPosition();
        int r = chunks.asInt();
        for (int x = -r; x <= r; x++) for (int z = -r; z <= r; z++) {
            LevelChunk ch = mc.level.getChunkSource().getChunk(cp.x + x, cp.z + z, false);
            if (ch == null) continue;
            for (BlockEntity be : ch.getBlockEntities().values()) {
                int col;
                if (be instanceof ChestBlockEntity || be instanceof BarrelBlockEntity) col = 0xFFFFA020;
                else if (be instanceof EnderChestBlockEntity) col = 0xFFB040FF;
                else if (be instanceof ShulkerBoxBlockEntity) col = 0xFFFF60C0;
                else if (be instanceof HopperBlockEntity || be instanceof DispenserBlockEntity) col = 0xFF909090;
                else continue;
                RenderUtil.box(e, new AABB(be.getBlockPos()), col);
            }
        }
    }
}