/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Color;
import org.lwjgl.opengl.GL11;

public class Class1542 {
    public int method1367(int a, int a2, int a3, int a4) {
        return (a4 << 24) + (a << 16) + (a2 << 8) + a3;
    }

    public Class1542() {
        Class1542 a;
    }

    public static int[] method1368(int a) {
        int a2 = a >> 24 & 0xFF;
        int a3 = a >> 16 & 0xFF;
        int a4 = a >> 8 & 0xFF;
        int a5 = a & 0xFF;
        int[] nArray = new int[4];
        nArray[0] = a3;
        nArray[1] = a4;
        nArray[2] = a5;
        nArray[3] = a2;
        return nArray;
    }

    public static int method1369(int a, double a2) {
        Color a3 = new Color(a);
        float a4 = 0.003921569f * (float)a3.getRed();
        float a5 = 0.003921569f * (float)a3.getGreen();
        float a6 = 0.003921569f * (float)a3.getBlue();
        return new Color(a4, a5, a6, (float)a2).getRGB();
    }

    public static float[] method1370(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 255.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        float[] fArray = new float[4];
        fArray[0] = a3;
        fArray[1] = a4;
        fArray[2] = a5;
        fArray[3] = a2;
        return fArray;
    }

    public Color method1371(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 256.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)a2);
        return new Color(a3, a4, a5, a2);
    }

    public static String method1372(int a) {
        return Class1542.method1377(new Color(a));
    }

    public static Color method1373(int a, float a2) {
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)a2);
        return new Color(a3, a4, a5, a2);
    }

    public Color method1374(long a, float a2) {
        long a3 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB((float)(System.nanoTime() + a) / 5.0E9f % 1.0f, 1.0f, 1.0f)), 16);
        Color a4 = new Color((int)a3);
        return new Color((float)a4.getRed() / 255.0f * a2, (float)a4.getGreen() / 255.0f * a2, (float)a4.getBlue() / 255.0f * a2, (float)a4.getAlpha() / 255.0f);
    }

    public static int method1375(String a) {
        try {
            return Integer.parseInt(a, 15);
        }
        catch (NumberFormatException a2) {
            return -1;
        }
    }

    public Color method1376(float a, int a2, int a3, int a4) {
        float a5 = 0.003921569f * (float)a2;
        float a6 = 0.003921569f * (float)a3;
        float a7 = 0.003921569f * (float)a4;
        GL11.glColor4f((float)a5, (float)a6, (float)a7, (float)a);
        return new Color(a5, a6, a7, a);
    }

    public static String method1377(Color a) {
        return Integer.toHexString(a.getRGB()).substring(2);
    }

    public void method1378(Color a) {
        GL11.glColor4f((float)((float)a.getRed() / 255.0f), (float)((float)a.getGreen() / 255.0f), (float)((float)a.getBlue() / 255.0f), (float)((float)a.getAlpha() / 255.0f));
    }
}

