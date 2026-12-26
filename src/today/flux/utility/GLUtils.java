/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 */
package today.flux.utility;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class GLUtils {
    public static void method3097(float a, float a2, float a3, float a4, int a5, int a6) {
        GLUtils.method3124();
        GLUtils.method3123(a5);
        GL11.glBegin((int)7);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glVertex2d((double)(a + a3), (double)a2);
        GLUtils.method3123(a6);
        GL11.glVertex2d((double)(a + a3), (double)(a2 + a4));
        GL11.glVertex2d((double)a, (double)(a2 + a4));
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3098(float a, float a2, float a3, float a4) {
        int a5 = GLUtils.method3128();
        GL11.glEnable((int)3089);
        GL11.glScissor((int)((int)(a * (float)a5)), (int)((int)((float)Display.getHeight() - a2 * (float)a5)), (int)((int)(a3 * (float)a5)), (int)((int)(a4 * (float)a5)));
    }

    public static void method3099(float a, float a2, float a3, float a4) {
        int a5 = GLUtils.method3128();
        GL11.glEnable((int)3089);
        GL11.glScissor((int)((int)(a * (float)a5)), (int)((int)((float)Display.getHeight() - a2 * (float)a5)), (int)((int)(a3 * (float)a5)), (int)((int)(a4 * (float)a5)));
    }

    public static int method3100() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaleFactor();
    }

    public static int method3101(int a, int a2) {
        float a3 = a >> 24 & 0xFF;
        float a4 = Math.max((float)(a >> 16 & 0xFF) - (float)(a >> 16 & 0xFF) / (100.0f / (float)a2), 0.0f);
        float a5 = Math.max((float)(a >> 8 & 0xFF) - (float)(a >> 8 & 0xFF) / (100.0f / (float)a2), 0.0f);
        float a6 = Math.max((float)(a & 0xFF) - (float)(a & 0xFF) / (100.0f / (float)a2), 0.0f);
        return (int)((float)(((int)a3 << 24) + ((int)a4 << 16) + ((int)a5 << 8)) + a6);
    }

    public static void method3102(boolean a) {
        if (a) {
            GL11.glDepthMask((boolean)true);
            GL11.glEnable((int)2929);
        }
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3008);
        GL11.glDisable((int)2848);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void method3103(float a, float a2, float a3, int a4) {
        int a5;
        GLUtils.method3124();
        GLUtils.method3123(a4);
        int a6 = (int)Math.min(Math.max(a3, 45.0f), 360.0f);
        GL11.glBegin((int)9);
        int n = a5 = 0;
        while (n < a6) {
            double a7 = Math.PI * 2 * (double)a5 / (double)a6;
            GL11.glVertex2d((double)((double)a + Math.sin(a7) * (double)a3), (double)((double)a2 + Math.cos(a7) * (double)a3));
            n = ++a5;
        }
        GL11.glEnd();
        GLUtils.method3114();
        GLUtils.method3119(a, a2, a3, 1.5f, 0xFFFFFF);
    }

    public static int method3104(int a, int a2) {
        float a3 = Math.max((float)(a >> 24 & 0xFF) - (float)(a >> 24 & 0xFF) / (100.0f / (float)a2), 0.0f);
        float a4 = a >> 16 & 0xFF;
        float a5 = a >> 8 & 0xFF;
        float a6 = a & 0xFF;
        return (int)((float)(((int)a3 << 24) + ((int)a4 << 16) + ((int)a5 << 8)) + a6);
    }

    public static void method3105(double a, double a2, double a3, double a4, float a5, int a6) {
        GLUtils.method3124();
        GLUtils.method3123(a6);
        GL11.glLineWidth((float)a5);
        GL11.glBegin((int)1);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glVertex2d((double)a3, (double)a4);
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3106(AxisAlignedBB a, int a2, boolean a3) {
        if (a != null) {
            GLUtils.method3108(a3);
            GLUtils.method3123(a2);
            GL11.glBegin((int)3);
            AxisAlignedBB axisAlignedBB = a;
            AxisAlignedBB axisAlignedBB2 = a;
            AxisAlignedBB axisAlignedBB3 = a;
            AxisAlignedBB axisAlignedBB4 = a;
            GL11.glVertex3d((double)axisAlignedBB4.maxZ, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB5 = a;
            GL11.glVertex3d((double)axisAlignedBB4.minX, (double)axisAlignedBB5.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB5.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minZ, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)3);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minY, (double)a.maxX);
            AxisAlignedBB axisAlignedBB6 = a;
            GL11.glVertex3d((double)axisAlignedBB3.minX, (double)axisAlignedBB6.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)1);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB7 = a;
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)axisAlignedBB7.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB7.minX, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GLUtils.method3102(a3);
        }
    }

    public static void method3107(float a, float a2, float a3, float a4, float a5, Color a6, Color a7) {
        GLUtils.method3121(a, a2, a3, a4, a5, a6.getRGB(), a7.getRGB());
    }

    public static void method3108(boolean a) {
        if (a) {
            GL11.glDepthMask((boolean)false);
            GL11.glDisable((int)2929);
        }
        GL11.glDisable((int)3008);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        GL11.glLineWidth((float)1.0f);
    }

    public static String method3109(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ 5;
        int cfr_ignored_0 = 5 << 4 ^ 4 << 1;
        int n4 = n2;
        int n5 = 4 << 4 ^ 5 << 1;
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

    public static void method3110(AxisAlignedBB a, int a2) {
        GLUtils.method3125(a, a2, true);
    }

    public static void method3111(double a, double a2, double a3, double a4, double a5, double a6, int a7, boolean a8) {
        GLUtils.method3108(a8);
        GLUtils.method3123(a7);
        GL11.glBegin((int)1);
        GL11.glVertex3d((double)a, (double)a2, (double)a3);
        GL11.glVertex3d((double)a4, (double)a5, (double)a6);
        GL11.glEnd();
        GLUtils.method3102(a8);
    }

    public static void method3112(float a, float a2, float a3, float a4, float a5, int a6, float a7, int a8) {
        double a9;
        int a10;
        if (a5 < 0.0f) {
            a5 = 0.0f;
        }
        if (a5 > a3 / 2.0f) {
            a5 = a3 / 2.0f;
        }
        if (a5 > a4 / 2.0f) {
            a5 = a4 / 2.0f;
        }
        GLUtils.method3117(a + a5, a2 + a5, a3 - a5 * 2.0f, a4 - a5 * 2.0f, a6);
        GLUtils.method3117(a + a5, a2, a3 - a5 * 2.0f, a5, a6);
        GLUtils.method3117(a + a5, a2 + a4 - a5, a3 - a5 * 2.0f, a5, a6);
        float f = a5;
        GLUtils.method3117(a, a2 + a5, f, a4 - f * 2.0f, a6);
        float f2 = a5;
        GLUtils.method3117(a + a3 - a5, a2 + a5, f2, a4 - f2 * 2.0f, a6);
        GLUtils.method3124();
        GLUtils.method3123(a6);
        GL11.glBegin((int)6);
        float a11 = a + a5;
        float a12 = a2 + a5;
        GL11.glVertex2d((double)a11, (double)a12);
        int a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n = a10 = 0;
        while (true) {
            if (n >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)(a10 + 180) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n = ++a10;
        }
        GL11.glEnd();
        GL11.glBegin((int)6);
        a11 = a + a3 - a5;
        a12 = a2 + a5;
        GL11.glVertex2d((double)a11, (double)a12);
        a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n2 = a10 = 0;
        while (true) {
            if (n2 >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)(a10 + 90) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n2 = ++a10;
        }
        GL11.glEnd();
        GL11.glBegin((int)6);
        a11 = a + a5;
        a12 = a2 + a4 - a5;
        GL11.glVertex2d((double)a11, (double)a12);
        a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n3 = a10 = 0;
        while (true) {
            if (n3 >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)(a10 + 270) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n3 = ++a10;
        }
        GL11.glEnd();
        GL11.glBegin((int)6);
        a11 = a + a3 - a5;
        a12 = a2 + a4 - a5;
        GL11.glVertex2d((double)a11, (double)a12);
        a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n4 = a10 = 0;
        while (true) {
            if (n4 >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)a10 / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n4 = ++a10;
        }
        GL11.glEnd();
        GLUtils.method3123(a8);
        GL11.glLineWidth((float)a7);
        GL11.glBegin((int)3);
        a11 = a + a5;
        a12 = a2 + a5;
        int n5 = a10 = (a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f));
        while (n5 >= 0) {
            a9 = Math.PI * 2 * (double)(a10 + 180) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n5 = --a10;
        }
        GL11.glVertex2d((double)(a + a5), (double)a2);
        GL11.glVertex2d((double)(a + a3 - a5), (double)a2);
        a11 = a + a3 - a5;
        a12 = a2 + a5;
        int n6 = a10 = a13;
        while (n6 >= 0) {
            a9 = Math.PI * 2 * (double)(a10 + 90) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n6 = --a10;
        }
        GL11.glVertex2d((double)(a + a3), (double)(a2 + a5));
        GL11.glVertex2d((double)(a + a3), (double)(a2 + a4 - a5));
        a11 = a + a3 - a5;
        a12 = a2 + a4 - a5;
        int n7 = a10 = a13;
        while (n7 >= 0) {
            a9 = Math.PI * 2 * (double)a10 / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n7 = --a10;
        }
        GL11.glVertex2d((double)(a + a3 - a5), (double)(a2 + a4));
        GL11.glVertex2d((double)(a + a5), (double)(a2 + a4));
        a11 = a + a5;
        a12 = a2 + a4 - a5;
        int n8 = a10 = a13;
        while (n8 >= 0) {
            a9 = Math.PI * 2 * (double)(a10 + 270) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n8 = --a10;
        }
        GL11.glVertex2d((double)a, (double)(a2 + a4 - a5));
        GL11.glVertex2d((double)a, (double)(a2 + a5));
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3113(int a, int a2, float a3, int a4) {
        GLUtils.method3124();
        GLUtils.method3123(a4);
        GL11.glPointSize((float)a3);
        GL11.glEnable((int)2832);
        GL11.glBegin((int)0);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glEnd();
        GL11.glDisable((int)2832);
        GLUtils.method3114();
    }

    public static void method3114() {
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2884);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)2848);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.colorLogicOp(7424);
        GlStateManager.<clinit>();
        GlStateManager.disableNormalize();
    }

    public static void method3115(AxisAlignedBB a, int a2) {
        GLUtils.method3106(a, a2, true);
    }

    public static void method3116(float a, float a2, float a3, float a4, float a5, int a6, float a7, int a8) {
        double a9;
        int a10;
        if (a5 < 0.0f) {
            a5 = 0.0f;
        }
        if (a5 > a3 / 2.0f) {
            a5 = a3 / 2.0f;
        }
        if (a5 > a4 / 2.0f) {
            a5 = a4 / 2.0f;
        }
        GLUtils.method3117(a + a5, a2 + a5, a3 - a5 * 2.0f, a4 - a5 * 2.0f, a6);
        GLUtils.method3117(a + a5, a2, a3 - a5 * 2.0f, a5, a6);
        GLUtils.method3117(a, a2 + a4 - a5, a3, a5, a6);
        float f = a5;
        GLUtils.method3117(a, a2 + a5, f, a4 - f * 2.0f, a6);
        float f2 = a5;
        GLUtils.method3117(a + a3 - a5, a2 + a5, f2, a4 - f2 * 2.0f, a6);
        GLUtils.method3124();
        GLUtils.method3123(a6);
        GL11.glBegin((int)6);
        float a11 = a + a5;
        float a12 = a2 + a5;
        GL11.glVertex2d((double)a11, (double)a12);
        int a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n = a10 = 0;
        while (true) {
            if (n >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)(a10 + 180) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n = ++a10;
        }
        GL11.glEnd();
        GL11.glBegin((int)6);
        a11 = a + a3 - a5;
        a12 = a2 + a5;
        GL11.glVertex2d((double)a11, (double)a12);
        a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f);
        int n2 = a10 = 0;
        while (true) {
            if (n2 >= a13 + 1) break;
            a9 = Math.PI * 2 * (double)(a10 + 90) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n2 = ++a10;
        }
        GL11.glEnd();
        GLUtils.method3123(a8);
        GL11.glLineWidth((float)a7);
        GL11.glBegin((int)3);
        a11 = a + a5;
        a12 = a2 + a5;
        int n3 = a10 = (a13 = (int)Math.min(Math.max(a5, 10.0f), 90.0f));
        while (n3 >= 0) {
            a9 = Math.PI * 2 * (double)(a10 + 180) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n3 = --a10;
        }
        GL11.glVertex2d((double)(a + a5), (double)a2);
        GL11.glVertex2d((double)(a + a3 - a5), (double)a2);
        a11 = a + a3 - a5;
        a12 = a2 + a5;
        int n4 = a10 = a13;
        while (n4 >= 0) {
            a9 = Math.PI * 2 * (double)(a10 + 90) / (double)(a13 * 4);
            GL11.glVertex2d((double)((double)a11 + Math.sin(a9) * (double)a5), (double)((double)a12 + Math.cos(a9) * (double)a5));
            n4 = --a10;
        }
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3117(float a, float a2, float a3, float a4, int a5) {
        GLUtils.method3124();
        GLUtils.method3123(a5);
        GL11.glBegin((int)7);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glVertex2d((double)(a + a3), (double)a2);
        GL11.glVertex2d((double)(a + a3), (double)(a2 + a4));
        GL11.glVertex2d((double)a, (double)(a2 + a4));
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3118(float a, float a2, float a3, float a4, Color a5) {
        GLUtils.method3117(a, a2, a3, a4, a5.getRGB());
    }

    public static void method3119(float a, float a2, float a3, float a4, int a5) {
        int a6;
        GLUtils.method3124();
        GLUtils.method3123(a5);
        GL11.glLineWidth((float)a4);
        int a7 = (int)Math.min(Math.max(a3, 45.0f), 360.0f);
        GL11.glBegin((int)2);
        int n = a6 = 0;
        while (n < a7) {
            double a8 = Math.PI * 2 * (double)a6 / (double)a7;
            GL11.glVertex2d((double)((double)a + Math.sin(a8) * (double)a3), (double)((double)a2 + Math.cos(a8) * (double)a3));
            n = ++a6;
        }
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static void method3120(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 255.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GlStateManager.color(a3, a4, a5, a2 == 0.0f ? 1.0f : a2);
    }

    public static void method3121(float a, float a2, float a3, float a4, float a5, int a6, int a7) {
        GLUtils.method3117(a + a5, a2 + a5, a3 - a5 * 2.0f, a4 - a5 * 2.0f, a6);
        GLUtils.method3117(a, a2, a3, a5, a7);
        float f = a5;
        GLUtils.method3117(a, a2 + a5, f, a4 - f, a7);
        float f2 = a5;
        GLUtils.method3117(a + a3 - a5, a2 + a5, f2, a4 - f2, a7);
        GLUtils.method3117(a + a5, a2 + a4 - a5, a3 - a5 * 2.0f, a5, a7);
    }

    public static int method3122() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaledWidth();
    }

    public static void method3123(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 255.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)(a2 == 0.0f ? 1.0f : a2));
    }

    public static void method3124() {
        GL11.glEnable((int)3042);
        GL11.glDisable((int)2884);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glLineWidth((float)1.0f);
    }

    public static void method3125(AxisAlignedBB a, int a2, boolean a3) {
        if (a != null) {
            GLUtils.method3108(a3);
            GLUtils.method3123(a2);
            GL11.glBegin((int)7);
            AxisAlignedBB axisAlignedBB = a;
            AxisAlignedBB axisAlignedBB2 = a;
            AxisAlignedBB axisAlignedBB3 = a;
            AxisAlignedBB axisAlignedBB4 = a;
            AxisAlignedBB axisAlignedBB5 = a;
            AxisAlignedBB axisAlignedBB6 = a;
            AxisAlignedBB axisAlignedBB7 = a;
            AxisAlignedBB axisAlignedBB8 = a;
            AxisAlignedBB axisAlignedBB9 = a;
            AxisAlignedBB axisAlignedBB10 = a;
            AxisAlignedBB axisAlignedBB11 = a;
            AxisAlignedBB axisAlignedBB12 = a;
            AxisAlignedBB axisAlignedBB13 = a;
            GL11.glVertex3d((double)a.maxZ, (double)axisAlignedBB13.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB13.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB12.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB12.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB12.minX, (double)a.minZ, (double)a.maxY);
            AxisAlignedBB axisAlignedBB14 = a;
            GL11.glVertex3d((double)axisAlignedBB12.maxZ, (double)axisAlignedBB14.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB14.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB11.minX, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB11.maxZ, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB11.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minZ, (double)a.maxY);
            AxisAlignedBB axisAlignedBB15 = a;
            GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)axisAlignedBB15.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB15.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB9.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB9.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB9.minX, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB8.minX, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB8.minX, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB8.minX, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB16 = a;
            GL11.glVertex3d((double)axisAlignedBB8.minX, (double)axisAlignedBB16.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB16.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB7.minX, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB7.maxZ, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB7.minX, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB6.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB17 = a;
            GL11.glVertex3d((double)axisAlignedBB6.maxZ, (double)axisAlignedBB17.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB17.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB5.minX, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB5.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB5.minX, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB4.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB4.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB4.minX, (double)a.minY, (double)a.maxX);
            AxisAlignedBB axisAlignedBB18 = a;
            GL11.glVertex3d((double)axisAlignedBB4.maxZ, (double)axisAlignedBB18.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB18.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB3.minX, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB3.minX, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB2.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glEnd();
            GL11.glBegin((int)7);
            GL11.glVertex3d((double)axisAlignedBB2.minX, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB19 = a;
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)axisAlignedBB19.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB19.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minZ, (double)a.maxY);
            GL11.glEnd();
            GLUtils.method3102(a3);
        }
    }

    public GLUtils() {
        GLUtils a;
    }

    public static void method3126(float a, float a2, float a3, int a4) {
        float a5 = a + a3 * 0.0f;
        float a6 = a + a3 * 0.216f;
        float a7 = a + a3 * 0.33f;
        float a8 = a + a3 * 0.5f;
        float a9 = a + a3 * 0.67f;
        float a10 = a + a3 * 0.784f;
        float a11 = a + a3 * 1.0f;
        float a12 = a2 + a3 * 0.0f;
        float a13 = a2 + a3 * 0.205f;
        float a14 = a2 + a3 * 0.525f;
        float a15 = a2 + a3 * 1.139f;
        GLUtils.method3124();
        GL11.glEnable((int)2881);
        GLUtils.method3123(a4);
        GL11.glBegin((int)6);
        GL11.glVertex2d((double)a7, (double)a14);
        GL11.glVertex2d((double)a8, (double)a15);
        GL11.glVertex2d((double)a9, (double)a14);
        GL11.glVertex2d((double)a8, (double)a12);
        GL11.glEnd();
        GL11.glBegin((int)6);
        GL11.glVertex2d((double)a5, (double)a14);
        GL11.glVertex2d((double)a8, (double)a15);
        GL11.glVertex2d((double)a6, (double)a14);
        GL11.glVertex2d((double)a6, (double)a13);
        GL11.glEnd();
        GL11.glBegin((int)6);
        GL11.glVertex2d((double)a11, (double)a14);
        GL11.glVertex2d((double)a8, (double)a15);
        GL11.glVertex2d((double)a10, (double)a14);
        GL11.glVertex2d((double)a10, (double)a13);
        GL11.glEnd();
        GL11.glDisable((int)2881);
        GLUtils.method3114();
    }

    public static void method3127(float a, float a2, float a3, int a4) {
        int a5;
        GLUtils.method3124();
        GLUtils.method3123(a4);
        int a6 = (int)Math.min(Math.max(a3, 45.0f), 360.0f);
        GL11.glBegin((int)9);
        int n = a5 = 0;
        while (n < a6) {
            double a7 = Math.PI * 2 * (double)a5 / (double)a6;
            GL11.glVertex2d((double)((double)a + Math.sin(a7) * (double)a3), (double)((double)a2 + Math.cos(a7) * (double)a3));
            n = ++a5;
        }
        GL11.glEnd();
        GLUtils.method3114();
    }

    public static int method3128() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaledHeight();
    }

    public static void method3129(double a, double a2, double a3, double a4, double a5, double a6, int a7) {
        GLUtils.method3111(a, a2, a3, a4, a5, a6, a7, true);
    }

    public static void method3130(float a, float a2, float a3, float a4, float a5, int a6) {
        GLUtils.method3117(a + a5, a2 + a5, a3 - a5 * 2.0f, a5, a6);
        float f = a5;
        GLUtils.method3117(a, a2 + a5, f, a4 - f, a6);
        float f2 = a5;
        GLUtils.method3117(a + a3 - a5, a2 + a5, f2, a4 - f2, a6);
        GLUtils.method3117(a + a5, a2 + a4 - a5, a3 - a5 * 2.0f, a5, a6);
    }

    public static void method3131() {
        GL11.glDisable((int)3089);
    }
}

