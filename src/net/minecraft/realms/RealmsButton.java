/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiButtonRealmsProxy;
import net.minecraft.util.ResourceLocation;

public class RealmsButton {
    private GuiButtonRealmsProxy proxy;
    public static final ResourceLocation WIDGETS_LOCATION = new ResourceLocation("textures/gui/widgets.png");

    public int id() {
        RealmsButton a;
        return a.proxy.getId();
    }

    /*
     * WARNING - void declaration
     */
    public RealmsButton(int n, int n2, int n3, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        RealmsButton a5;
        RealmsButton realmsButton = this;
        a5.proxy = new GuiButtonRealmsProxy(a5, (int)a4, (int)a3, (int)a2, (String)a);
    }

    public int getWidth() {
        RealmsButton a;
        return a.proxy.getPositionY();
    }

    public void render(int a, int a2) {
    }

    public int getHeight() {
        RealmsButton a;
        return a.proxy.getButtonWidth();
    }

    /*
     * WARNING - void declaration
     */
    public RealmsButton(int n, int n2, int n3, int n4, int n5, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        RealmsButton a7;
        RealmsButton realmsButton = this;
        a7.proxy = new GuiButtonRealmsProxy(a7, (int)a6, (int)a5, (int)a4, (String)a3, (int)a2, (int)a);
    }

    public int y() {
        RealmsButton a;
        return a.proxy.getHeight();
    }

    public GuiButton getProxy() {
        RealmsButton a;
        return a.proxy;
    }

    public void msg(String a) {
        RealmsButton a2;
        a2.proxy.setText(a);
    }

    public void active(boolean a) {
        RealmsButton a2;
        a2.proxy.setEnabled(a);
    }

    public void blit(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsButton a7;
        a7.proxy.method2949(a, a2, a3, a4, a5, a6);
    }

    public void clicked(int a, int a2) {
    }

    public int getYImage(boolean a) {
        RealmsButton a2;
        return a2.proxy.func_154312_c(a);
    }

    public void released(int a, int a2) {
        RealmsButton a3;
        a3.proxy.drawButton(Minecraft.getMinecraft(), a, a2);
    }

    public boolean active() {
        RealmsButton a;
        return a.proxy.getEnabled();
    }

    public void renderBg(int a, int a2) {
    }
}

