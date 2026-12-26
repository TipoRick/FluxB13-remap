/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.gui.GuiSlotRealmsProxy;
import net.minecraft.realms.Tezzelator;

public class RealmsScrolledSelectionList {
    private final GuiSlotRealmsProxy proxy;

    public void renderList(int a, int a2, int a3, int a4) {
    }

    public int width() {
        RealmsScrolledSelectionList a;
        return a.proxy.getSize();
    }

    /*
     * WARNING - void declaration
     */
    public RealmsScrolledSelectionList(int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        RealmsScrolledSelectionList a6;
        RealmsScrolledSelectionList realmsScrolledSelectionList = this;
        a6.proxy = new GuiSlotRealmsProxy(a6, (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
    }

    public int ym() {
        return 0;
    }

    public void scroll(int a) {
        RealmsScrolledSelectionList a2;
        a2.proxy.setSlotXBoundsFromLeft(a);
    }

    public boolean isSelectedItem(int a) {
        return false;
    }

    public void renderBackground() {
    }

    public void renderItem(int a, int a2, int a3, int a4, Tezzelator a5, int a6, int a7) {
    }

    public void render(int a, int a2, float a3) {
        RealmsScrolledSelectionList a4;
        a4.proxy.drawScreen(a, a2, a3);
    }

    public int xm() {
        RealmsScrolledSelectionList a;
        return a.proxy.getContentHeight();
    }

    public int getItemCount() {
        RealmsScrolledSelectionList a;
        return a.proxy.getScrollBarX();
    }

    public int getMaxPosition() {
        return 0;
    }

    public int getScrollbarPosition() {
        RealmsScrolledSelectionList a;
        return a.proxy.getWidth();
    }

    public int getScroll() {
        RealmsScrolledSelectionList a;
        return a.proxy.getSize() / 2 + 124;
    }

    public static String method3235(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        int n5 = 1 << 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public void mouseEvent() {
        RealmsScrolledSelectionList a;
        a.proxy.handleMouseInput();
    }

    public void selectItem(int a, boolean a2, int a3, int a4) {
    }

    public void renderItem(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsScrolledSelectionList a7;
        a7.renderItem(a, a2, a3, a4, Tezzelator.instance, a5, a6);
    }
}

