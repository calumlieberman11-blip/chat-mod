package com.matrixcore.gui;

import com.matrixcore.MatrixCore;
import com.matrixcore.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.font.TextRenderer;
import java.util.List;

public class Panel {
    public String title;
    public int x, y, w, h;
    public boolean dragging;
    public int dragStartX, dragStartY;

    public Panel(String title, int x, int y) {
        this.title = title;
        this.x = x;
        this.y = y;
        this.w = 110;
        this.h = 200;
    }

    public void render(GuiGraphics graphics, float delta) {
        graphics.fill(x, y, x + w, y + h, 0x80000000);
        graphics.drawBorder(x, y, w, h, 0xFFFFFFFF);
        graphics.drawCenteredText(graphics.font, title, x + w / 2, y + 10, 0xFFFFFFFF);

        int row = y + 30;
        for (Module m : MatrixCore.MODULES.all()) {
            if (m.category.name().equals(title) && row < y + h) {
                int color = m.isEnabled() ? 0xFF80FF80 : 0xFFFFFFFF;
                graphics.fill(x + 5, row, x + 15, row + 5, m.isEnabled() ? 0xFF80FF80 : 0x80FFFFFF);
                graphics.drawString(graphics.font, m.name, x + 20, row, color);
                row += 16;
            }
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + 18) {
            dragging = true;
            dragStartX = (int) mouseX - x;
            dragStartY = (int) mouseY - y;
            return true;
        }
        if (mouseX >= x && mouseX <= x + w && mouseY >= y + 18 && mouseY <= y + h) {
            int row = y + 30;
            for (Module m : MatrixCore.MODULES.all()) {
                if (m.category.name().equals(title) && row < y + h) {
                    if (mouseY >= row && mouseY <= row + 14) {
                        m.toggle();
                        return true;
                    }
                    row += 16;
                }
            }
        }
        return false;
    }

    public void mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging) {
            x = (int) mouseX - dragStartX;
            y = (int) mouseY - dragStartY;
        }
    }

    public void mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
    }
}