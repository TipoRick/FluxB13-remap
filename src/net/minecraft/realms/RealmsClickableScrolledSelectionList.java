/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.gui.GuiClickableScrolledSelectionListProxy;
import net.minecraft.realms.Tezzelator;

public class RealmsClickableScrolledSelectionList {
    private final GuiClickableScrolledSelectionListProxy proxy;

    public int width() {
        RealmsClickableScrolledSelectionList a;
        return a.proxy.getContentHeight();
    }

    public int ym() {
        return 0;
    }

    public int xm() {
        RealmsClickableScrolledSelectionList a;
        return a.proxy.getContentHeight();
    }

    public void renderBackground() {
        RealmsClickableScrolledSelectionList a;
        a.proxy.drawBackground();
    }

    public void scroll(int a) {
        RealmsClickableScrolledSelectionList a2;
        a2.proxy.scrollBy(a);
    }

    public static String method2242(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3;
        int cfr_ignored_0 = 1 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5 << 3 ^ 2;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public RealmsClickableScrolledSelectionList(int a, int a2, int a3, int a4, int a5) {
    }

    public int getItemCount() {
        RealmsClickableScrolledSelectionList a;
        return a.proxy.func_178044_e();
    }

    public boolean isSelectedItem(int a) {
        return false;
    }

    public void selectItem(int a, boolean a2, int a3, int a4) {
    }

    public void renderList(int a, int a2, int a3, int a4) {
    }

    public void renderItem(int a, int a2, int a3, int a4, Tezzelator a5, int a6, int a7) {
    }

    public void renderSelected(int a, int a2, int a3, Tezzelator a4) {
    }

    /*
     * WARNING - void declaration
     */
    public void itemClicked(int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        RealmsClickableScrolledSelectionList a6;
        this();
        RealmsClickableScrolledSelectionList realmsClickableScrolledSelectionList = this;
        a6.proxy = new GuiClickableScrolledSelectionListProxy(a6, (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
    }

    public void render(int a, int a2, float a3) {
        RealmsClickableScrolledSelectionList a4;
        a4.proxy.drawScreen(a, a2, a3);
    }

    public int getMaxPosition() {
        RealmsClickableScrolledSelectionList a;
        return a.proxy.func_178045_g();
    }

    public void setLeftPos(int a) {
        RealmsClickableScrolledSelectionList a2;
        a2.proxy.setSlotXBoundsFromLeft(a);
    }

    public void mouseEvent() {
    }

    public void renderItem(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsClickableScrolledSelectionList a7;
        a7.renderItem(a, a2, a3, a4, Tezzelator.instance, a5, a6);
    }

    public void customMouseEvent(int a, int a2, int a3, float a4, int a5) {
    }

    public int getScrollbarPosition() {
        return 0;
    }

    public int getScroll() {
        RealmsClickableScrolledSelectionList a;
        return a.proxy.func_178044_e() / 2 + 124;
    }
}

