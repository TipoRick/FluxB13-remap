/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.realms.RealmsScrolledSelectionList;

public class GuiSlotRealmsProxy
extends GuiSlot {
    private final RealmsScrolledSelectionList selectionList;

    @Override
    public void drawBackground() {
        GuiSlotRealmsProxy a;
        a.selectionList.renderBackground();
    }

    @Override
    public void handleMouseInput() {
        GuiSlotRealmsProxy a;
        super.bindAmountScrolled();
    }

    @Override
    public int getSize() {
        GuiSlotRealmsProxy a;
        return a.left;
    }

    @Override
    public boolean isSelected(int a) {
        GuiSlotRealmsProxy a2;
        return a2.selectionList.isSelectedItem(a);
    }

    public int getWidth() {
        GuiSlotRealmsProxy a;
        return a.top;
    }

    /*
     * WARNING - void declaration
     */
    public GuiSlotRealmsProxy(RealmsScrolledSelectionList realmsScrolledSelectionList, int n, int n2, int n3, int n4, int n5) {
        super(Minecraft.getMinecraft(), (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiSlotRealmsProxy a6;
        a6.selectionList = realmsScrolledSelectionList;
    }

    public int getMouseY() {
        GuiSlotRealmsProxy a;
        return a.selectionList.getMaxPosition();
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiSlotRealmsProxy a7;
        a7.selectionList.renderItem(a, a2, a3, a4, a5, a6);
    }

    public int getMouseX() {
        GuiSlotRealmsProxy a;
        return a.selectionList.ym();
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiSlotRealmsProxy a5;
        a5.selectionList.selectItem(a, a2, a3, a4);
    }

    @Override
    public int getContentHeight() {
        GuiSlotRealmsProxy a;
        return a.selectionList.getScroll();
    }

    @Override
    public int getScrollBarX() {
        GuiSlotRealmsProxy a;
        return a.scrollDownButtonID;
    }
}

