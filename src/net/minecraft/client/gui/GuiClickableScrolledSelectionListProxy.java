/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.realms.RealmsClickableScrolledSelectionList;
import net.minecraft.realms.Tezzelator;
import org.lwjgl.input.Mouse;

public class GuiClickableScrolledSelectionListProxy
extends GuiSlot {
    private final RealmsClickableScrolledSelectionList field_178046_u;

    @Override
    public boolean isSelected(int a) {
        GuiClickableScrolledSelectionListProxy a2;
        return a2.field_178046_u.isSelectedItem(a);
    }

    @Override
    public int getSize() {
        GuiClickableScrolledSelectionListProxy a;
        return a.field_178046_u.getScroll();
    }

    @Override
    public void drawBackground() {
        GuiClickableScrolledSelectionListProxy a;
        GuiClickableScrolledSelectionListProxy guiClickableScrolledSelectionListProxy = a;
        super.bindAmountScrolled();
        if (guiClickableScrolledSelectionListProxy.scrollMultiplier > 0.0f && Mouse.getEventButtonState()) {
            GuiClickableScrolledSelectionListProxy guiClickableScrolledSelectionListProxy2 = a;
            GuiClickableScrolledSelectionListProxy guiClickableScrolledSelectionListProxy3 = a;
            GuiClickableScrolledSelectionListProxy guiClickableScrolledSelectionListProxy4 = a;
            guiClickableScrolledSelectionListProxy2.field_178046_u.customMouseEvent(guiClickableScrolledSelectionListProxy2.slotHeight, guiClickableScrolledSelectionListProxy3.width, guiClickableScrolledSelectionListProxy3.scrollUpButtonID, guiClickableScrolledSelectionListProxy4.amountScrolled, guiClickableScrolledSelectionListProxy4.intValue);
        }
    }

    public int func_178044_e() {
        GuiClickableScrolledSelectionListProxy a;
        return a.left;
    }

    public int func_178042_f() {
        GuiClickableScrolledSelectionListProxy a;
        return a.field_178046_u.getScrollbarPosition();
    }

    /*
     * WARNING - void declaration
     */
    public GuiClickableScrolledSelectionListProxy(RealmsClickableScrolledSelectionList realmsClickableScrolledSelectionList, int n, int n2, int n3, int n4, int n5) {
        super(Minecraft.getMinecraft(), (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiClickableScrolledSelectionListProxy a6;
        a6.field_178046_u = realmsClickableScrolledSelectionList;
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiClickableScrolledSelectionListProxy a7;
        a7.field_178046_u.renderItem(a, a2, a3, a4, a5, a6);
    }

    public void func_178043_a(int a, int a2, int a3, Tezzelator a4) {
        GuiClickableScrolledSelectionListProxy a5;
        a5.field_178046_u.renderSelected(a, a2, a3, a4);
    }

    @Override
    public void handleMouseInput() {
        GuiClickableScrolledSelectionListProxy a;
        a.field_178046_u.mouseEvent();
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiClickableScrolledSelectionListProxy a5;
        a5.field_178046_u.selectItem(a, a2, a3, a4);
    }

    @Override
    public void drawSelectionBox(int a, int a2, int a3, int a4) {
        int a5;
        GuiClickableScrolledSelectionListProxy a6;
        int a7 = a6.func_178042_f();
        int n = a5 = 0;
        while (n < a7) {
            int a8 = a2 + a5 * a6.intValue + a6.scrollUpButtonID;
            int a9 = a6.intValue - 4;
            if (a8 > a6.width || a8 + a9 < a6.slotHeight) {
                a6.func_178040_a(a5, a, a8);
            }
            if (a6.enabled && a6.isSelected(a5)) {
                GuiClickableScrolledSelectionListProxy guiClickableScrolledSelectionListProxy = a6;
                guiClickableScrolledSelectionListProxy.func_178043_a(guiClickableScrolledSelectionListProxy.left, a8, a9, Tezzelator.instance);
            }
            a6.drawSlot(a5++, a, a8, a9, a3, a4);
            n = a5;
        }
    }

    public int func_178045_g() {
        GuiClickableScrolledSelectionListProxy a;
        return a.top;
    }

    @Override
    public int getContentHeight() {
        GuiClickableScrolledSelectionListProxy a;
        return a.scrollDownButtonID;
    }

    @Override
    public int getScrollBarX() {
        GuiClickableScrolledSelectionListProxy a;
        return a.field_178046_u.ym();
    }
}

