/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class ScaledResolution {
    private final double scaledWidthD;
    private int scaledWidth;
    private final double scaledHeightD;
    private int scaledHeight;
    private int scaleFactor;

    public int getScaledWidth() {
        ScaledResolution a;
        return a.scaledWidth;
    }

    /*
     * WARNING - void declaration
     */
    public ScaledResolution(Minecraft minecraft) {
        void a;
        ScaledResolution a2;
        Minecraft minecraft2 = minecraft;
        ScaledResolution scaledResolution = a2;
        void v2 = a;
        a2.scaledWidth = v2.leftClickCounter;
        scaledResolution.scaleFactor = v2.tempDisplayHeight;
        scaledResolution.scaledHeight = 1;
        boolean a3 = minecraft2.isGamePaused();
        int a4 = minecraft2.gameSettings.intValue27;
        if (a4 == 0) {
            a4 = 1000;
        }
        ScaledResolution scaledResolution2 = a2;
        while (scaledResolution2.scaledHeight < a4) {
            ScaledResolution scaledResolution3 = a2;
            if (scaledResolution3.scaledWidth / (scaledResolution3.scaledHeight + 1) < 320) break;
            ScaledResolution scaledResolution4 = a2;
            if (scaledResolution4.scaleFactor / (scaledResolution4.scaledHeight + 1) < 240) break;
            ScaledResolution scaledResolution5 = a2;
            scaledResolution2 = scaledResolution5;
            ++scaledResolution5.scaledHeight;
        }
        if (a3) {
            if (a2.scaledHeight % 2 != 0) {
                if (a2.scaledHeight != 1) {
                    --a2.scaledHeight;
                }
            }
        }
        ScaledResolution scaledResolution6 = a2;
        a2.scaledHeightD = (double)scaledResolution6.scaledWidth / (double)a2.scaledHeight;
        scaledResolution6.scaledWidthD = (double)scaledResolution6.scaleFactor / (double)a2.scaledHeight;
        scaledResolution6.scaledWidth = MathHelper.ceiling_double_int(scaledResolution6.scaledHeightD);
        scaledResolution6.scaleFactor = MathHelper.ceiling_double_int(scaledResolution6.scaledWidthD);
    }

    public double getScaledWidth_double() {
        ScaledResolution a;
        return a.scaledHeightD;
    }

    public static String method3065(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3;
        int cfr_ignored_0 = 4 << 4 ^ 1 << 1;
        int n5 = 5 << 4;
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

    public double getScaledHeight_double() {
        ScaledResolution a;
        return a.scaledWidthD;
    }

    public int getScaledHeight() {
        ScaledResolution a;
        return a.scaledHeight;
    }

    public int getScaleFactor() {
        ScaledResolution a;
        return a.scaleFactor;
    }
}

