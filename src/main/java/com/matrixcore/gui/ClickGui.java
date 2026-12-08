package com.matrixcore.gui;

import com.matrixcore.MatrixCore;
import com.matrixcore.module.Category;
import com.matrixcore.module.Module;
import com.matrixcore.setting.NumSetting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import java.util.*;

public class ClickGui extends Screen {
    public static NumSetting dragging;
    public static int dragX, dragW;
    public static Module listening;

    private final List<Panel> panels = new ArrayList<>();

    public ClickGui() {
        super(Component.literal("MatrixCore"));
        int x = 10;
        for (Category c : Category.values()) {
            panels.add(new Panel(c.name(), x, 10));
            x += 120;
        }
        panels.add(new Panel("Profiles", x, 10));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        for (Panel p : panels) {
            p.render(graphics, delta);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (Panel p : panels) {
            if (p.mouseClicked(mouseX, mouseY, button)) return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (Panel p : panels) {
            p.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        }
    }

    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        for (Panel p : panels) {
            p.mouseReleased(mouseX, mouseY, button);
        }
        super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}