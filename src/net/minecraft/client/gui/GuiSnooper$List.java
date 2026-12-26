/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiSnooper;

public class GuiSnooper$List
extends GuiSlot {
    public final GuiSnooper field_148206_k;

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiSnooper$List a7;
        a7.field_148206_k.fontRendererObj.drawString((String)GuiSnooper.access$100(a7.field_148206_k).get(a), 10, a3, 0xFFFFFF);
        a7.field_148206_k.fontRendererObj.drawString((String)GuiSnooper.access$000(a7.field_148206_k).get(a), 230, a3, 0xFFFFFF);
    }

    @Override
    public int getSize() {
        GuiSnooper$List a;
        return GuiSnooper.access$100(a.field_148206_k).size();
    }

    @Override
    public int getScrollBarX() {
        GuiSnooper$List a;
        return a.left - 10;
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
    }

    @Override
    public boolean isSelected(int a) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiSnooper$List(GuiSnooper guiSnooper) {
        GuiSnooper$List a;
        void a2;
        a.field_148206_k = a2;
        void v0 = a2;
        super((Minecraft)((Object)guiSnooper.field_146606_s), v0.eventButton, v0.width, 80, a2.width - 40, a2.fontRendererObj.FONT_HEIGHT + 1);
    }

    @Override
    public void drawBackground() {
    }
}

