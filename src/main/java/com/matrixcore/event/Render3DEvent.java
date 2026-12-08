package com.matrixcore.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.Vec3;

public record Render3DEvent(PoseStack matrices, MultiBufferSource consumers, Vec3 cam, float partial) implements Event {}