/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.gui.GuiSimpleScrolledSelectionListProxy;
import net.minecraft.realms.Tezzelator;

public class RealmsSimpleScrolledSelectionList {
    private final GuiSimpleScrolledSelectionListProxy proxy;

    public int width() {
        return 0;
    }

    public void renderList(int a, int a2, int a3, int a4) {
    }

    /*
     * WARNING - void declaration
     */
    public RealmsSimpleScrolledSelectionList(int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        RealmsSimpleScrolledSelectionList a6;
        RealmsSimpleScrolledSelectionList realmsSimpleScrolledSelectionList = this;
        a6.proxy = new GuiSimpleScrolledSelectionListProxy(a6, (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
    }

    public void renderBackground() {
        RealmsSimpleScrolledSelectionList a;
        a.proxy.handleMouseInput();
    }

    public int ym() {
        RealmsSimpleScrolledSelectionList a;
        return a.proxy.getWidth() / 2 + 124;
    }

    public void mouseEvent() {
    }

    public int xm() {
        RealmsSimpleScrolledSelectionList a;
        return a.proxy.getWidth();
    }

    public void renderItem(int a, int a2, int a3, int a4, Tezzelator a5, int a6, int a7) {
    }

    public void selectItem(int a, boolean a2, int a3, int a4) {
    }

    public boolean isSelectedItem(int a) {
        return false;
    }

    public int getItemCount() {
        RealmsSimpleScrolledSelectionList a;
        return a.proxy.getContentHeight();
    }

    public void renderItem(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsSimpleScrolledSelectionList a7;
        a7.renderItem(a, a2, a3, a4, Tezzelator.instance, a5, a6);
    }

    public void render(int a, int a2, float a3) {
        RealmsSimpleScrolledSelectionList a4;
        a4.proxy.drawScreen(a, a2, a3);
    }

    public static String method2645(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 5;
        int n5 = 4 << 4 ^ 1;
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

    public int getMaxPosition() {
        RealmsSimpleScrolledSelectionList a;
        return a.proxy.getScrollBarX();
    }

    public int getScrollbarPosition() {
        return 0;
    }

    public void scroll(int a) {
        RealmsSimpleScrolledSelectionList a2;
        a2.proxy.setSlotXBoundsFromLeft(a);
    }

    public int getScroll() {
        RealmsSimpleScrolledSelectionList a;
        return a.proxy.getMouseX();
    }
}

