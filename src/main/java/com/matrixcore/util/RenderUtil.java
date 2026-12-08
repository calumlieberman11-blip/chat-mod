package com.matrixcore.util;

import com.matrixcore.event.Render3DEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class RenderUtil {
    private static float a(int c) { return (c >>> 24 & 255) / 255f; }
    private static float r(int c) { return (c >>> 16 & 255) / 255f; }
    private static float g(int c) { return (c >>> 8 & 255) / 255f; }
    private static float b(int c) { return (c & 255) / 255f; }

    public static void box(Render3DEvent e, AABB box, int color) {
        VertexConsumer vc = e.consumers().getBuffer(RenderType.lines());
        AABB o = box.move(-e.cam().x, -e.cam().y, -e.cam().z);
        drawLines(e.matrices(), vc, o, r(color), g(color), b(color), a(color));
    }

    public static void line(Render3DEvent e, Vec3 from, Vec3 to, int color) {
        VertexConsumer vc = e.consumers().getBuffer(RenderType.lines());
        PoseStack.Pose pose = e.matrices().last();
        vc.addVertex(pose, (float)(from.x - e.cam().x), (float)(from.y - e.cam().y), (float)(from.z - e.cam().z))
          .setColor(r(color), g(color), b(color), a(color));
        vc.addVertex(pose, (float)(to.x - e.cam().x), (float)(to.y - e.cam().y), (float)(to.z - e.cam().z))
          .setColor(r(color), g(color), b(color), a(color));
    }

    private static void drawLines(PoseStack matrices, VertexConsumer vc, AABB box, float r, float g, float b, float a) {
        PoseStack.Pose pose = matrices.last();
        double x1 = box.minX, y1 = box.minY, z1 = box.minZ;
        double x2 = box.maxX, y2 = box.maxY, z2 = box.maxZ;

        // bottom face
        addLine(vc, pose, x1, y1, z1, x2, y1, z1, r, g, b, a);
        addLine(vc, pose, x2, y1, z1, x2, y1, z2, r, g, b, a);
        addLine(vc, pose, x2, y1, z2, x1, y1, z2, r, g, b, a);
        addLine(vc, pose, x1, y1, z2, x1, y1, z1, r, g, b, a);

        // top face
        addLine(vc, pose, x1, y2, z1, x2, y2, z1, r, g, b, a);
        addLine(vc, pose, x2, y2, z1, x2, y2, z2, r, g, b, a);
        addLine(vc, pose, x2, y2, z2, x1, y2, z2, r, g, b, a);
        addLine(vc, pose, x1, y2, z2, x1, y2, z1, r, g, b, a);

        // vertical edges
        addLine(vc, pose, x1, y1, z1, x1, y2, z1, r, g, b, a);
        addLine(vc, pose, x2, y1, z1, x2, y2, z1, r, g, b, a);
        addLine(vc, pose, x2, y1, z2, x2, y2, z2, r, g, b, a);
        addLine(vc, pose, x1, y1, z2, x1, y2, z2, r, g, b, a);
    }

    private static void addLine(VertexConsumer vc, PoseStack.Pose pose, double x1, double y1, double z1, double x2, double y2, double z2, float r, float g, float b, float a) {
        vc.addVertex(pose, (float)x1, (float)y1, (float)z1).setColor(r, g, b, a);
        vc.addVertex(pose, (float)x2, (float)y2, (float)z2).setColor(r, g, b, a);
    }
}