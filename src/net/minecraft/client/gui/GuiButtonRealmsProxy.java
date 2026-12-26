/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.realms.RealmsButton;

public class GuiButtonRealmsProxy
extends GuiButton {
    private RealmsButton realmsButton;

    @Override
    public void mouseReleased(int a, int a2) {
        GuiButtonRealmsProxy a3;
        a3.realmsButton.clicked(a, a2);
    }

    public void setEnabled(boolean a) {
        a.enabled = a;
    }

    @Override
    public int getHoverState(boolean a) {
        GuiButtonRealmsProxy a2;
        return a2.realmsButton.getYImage(a);
    }

    public int getId() {
        GuiButtonRealmsProxy a;
        return a.id;
    }

    @Override
    public int getButtonWidth() {
        GuiButtonRealmsProxy a;
        return super.getButtonWidth();
    }

    /*
     * WARNING - void declaration
     */
    public GuiButtonRealmsProxy(RealmsButton realmsButton, int n, int n2, int n3, String string, int n4, int n5) {
        super((int)a6, (int)a5, (int)a4, (int)a3, (int)a2, (String)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        GuiButtonRealmsProxy a7;
        a7.realmsButton = realmsButton;
    }

    public int getPositionY() {
        GuiButtonRealmsProxy a;
        return a.width;
    }

    public RealmsButton getRealmsButton() {
        GuiButtonRealmsProxy a;
        return a.realmsButton;
    }

    public void setText(String a) {
        a.displayString = a;
    }

    @Override
    public void mouseDragged(Minecraft a, int a2, int a3) {
        GuiButtonRealmsProxy a4;
        a4.realmsButton.render(a2, a3);
    }

    public int func_154312_c(boolean a) {
        GuiButtonRealmsProxy a2;
        return super.getHoverState(a);
    }

    public int getHeight() {
        GuiButtonRealmsProxy a;
        return a.xPosition;
    }

    public boolean getEnabled() {
        GuiButtonRealmsProxy a;
        return a.enabled;
    }

    /*
     * WARNING - void declaration
     */
    public GuiButtonRealmsProxy(RealmsButton realmsButton, int n, int n2, int n3, String string) {
        super((int)a4, (int)a3, (int)a2, (String)a);
        void a;
        void a2;
        void a3;
        void a4;
        GuiButtonRealmsProxy a5;
        a5.realmsButton = realmsButton;
    }

    @Override
    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiButtonRealmsProxy a4;
        if (super.mousePressed(a, a2, a3)) {
            a4.realmsButton.renderBg(a2, a3);
        }
        return super.mousePressed(a, a2, a3);
    }
}

