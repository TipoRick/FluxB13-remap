/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 */
package net.minecraft.util;

import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class MouseHelper {
    public int deltaX;
    public int deltaY;

    public MouseHelper() {
        MouseHelper a;
        Mouse.setGrabbed((boolean)true);
        MouseHelper mouseHelper = a;
        mouseHelper.deltaX = 0;
        mouseHelper.deltaY = 0;
    }

    public static String method1983(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ 2;
        int cfr_ignored_0 = 4 << 4 ^ 4 << 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 5) << 1;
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

    public void grabMouseCursor() {
        MouseHelper a;
        MouseHelper mouseHelper = a;
        mouseHelper.deltaX = Mouse.getDX();
        mouseHelper.deltaY = Mouse.getDY();
    }

    public void ungrabMouseCursor() {
        Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
        Mouse.setGrabbed((boolean)false);
    }

    public void mouseXYChange() {
        MouseHelper a;
        ((Object)a)();
    }
}

