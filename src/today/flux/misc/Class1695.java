/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.utility.Wrapper;

@Deprecated
public class Class1695 {
    public static void method1685(float a, float a2, float a3, float a4, int a5, int a6) {
        Class1695.method1698();
        GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        Class1695.method1687(a *= 2.0f, a2 *= 2.0f, a4 *= 2.0f, a6);
        Class1695.method1687((a3 *= 2.0f) - 1.0f, a2, a4, a6);
        Class1695.method1686(a, a3 - 1.0f, a2, a6);
        Class1695.method1686(a, a3 - 2.0f, a4 - 1.0f, a6);
        Class1695.method1697(a + 1.0f, a2 + 1.0f, a3 - 1.0f, a4 - 1.0f, a5);
        GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
        Class1695.method1696();
    }

    public static void method1686(float a, float a2, float a3, int a4) {
        if (a2 < a) {
            float f = a;
            a = a2;
            a2 = f;
        }
        float f = a3;
        Class1695.method1697(a, f, a2 + 1.0f, f + 1.0f, a4);
    }

    public static void method1687(float a, float a2, float a3, int a4) {
        if (a3 < a2) {
            float f = a2;
            a2 = a3;
            a3 = f;
        }
        Class1695.method1697(a, a2 + 1.0f, a + 1.0f, a3, a4);
    }

    public static void method1688(float a, float a2, float a3, float a4, float a5, int a6, int a7) {
        Class1695.method1698();
        RenderUtil.method656(a6);
        Class1695.method1691(a + a5, a2 + a5, a3 - a5, a4 - a5);
        RenderUtil.method656(a7);
        float f = a2;
        Class1695.method1691(a + a5, f, a3 - a5, f + a5);
        float f2 = a;
        Class1695.method1691(f2, a2, f2 + a5, a4);
        Class1695.method1691(a3 - a5, a2, a3, a4);
        Class1695.method1691(a + a5, a4 - a5, a3 - a5, a4);
        Class1695.method1696();
    }

    public static void method1689(double a, double a2, double a3, double a4, double a5, double a6, double a7, Color a8) {
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glBlendFunc((int)770, (int)771);
        RenderUtil.method604(a8);
        GL11.glLineWidth((float)((float)a7));
        GL11.glBegin((int)3);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glVertex2d((double)a3, (double)a4);
        GL11.glVertex2d((double)a5, (double)a6);
        GL11.glEnd();
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
    }

    public static void method1690(float a, float a2, float a3, float a4, int a5, int a6) {
        Class1695.method1698();
        GL11.glShadeModel((int)7425);
        GL11.glBegin((int)7);
        RenderUtil.method656(a5);
        GL11.glVertex2f((float)a, (float)a4);
        GL11.glVertex2f((float)a3, (float)a4);
        RenderUtil.method656(a6);
        GL11.glVertex2f((float)a3, (float)a2);
        GL11.glVertex2f((float)a, (float)a2);
        GL11.glEnd();
        GL11.glShadeModel((int)7424);
        Class1695.method1696();
    }

    public static void method1691(float a, float a2, float a3, float a4) {
        GL11.glBegin((int)7);
        GL11.glVertex2f((float)a, (float)a4);
        GL11.glVertex2f((float)a3, (float)a4);
        GL11.glVertex2f((float)a3, (float)a2);
        GL11.glVertex2f((float)a, (float)a2);
        GL11.glEnd();
    }

    public static void method1692(float a, float a2, float a3, int a4, int a5) {
        if (a2 < a) {
            float f = a;
            a = a2;
            a2 = f;
        }
        float f = a3;
        Class1695.method1690(a, f, a2 + 1.0f, f + 1.0f, a4, a5);
    }

    public static void method1693(String a, float a2, float a3, int a4) {
        Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(a, a2, a3, a4);
    }

    public static String method1694(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 4;
        int cfr_ignored_0 = 5 << 3 ^ 2;
        int n4 = n2;
        int n5 = 4 << 4 ^ (2 ^ 5) << 1;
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

    /*
     * WARNING - void declaration
     */
    public static void method1695(int n, int n2, double d, Color color) {
        double a;
        void a2;
        RenderUtil.method604((Color)a2);
        GlStateManager.disableTexture2D();
        GlStateManager.enableFog();
        GL11.glDisable((int)3553);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.alphaFunc(516, 0.001f);
        Tessellator a3 = Tessellator.getInstance();
        WorldRenderer a4 = a3.getWorldRenderer();
        double d2 = a = 0.0;
        while (d2 < 360.0) {
            void a5;
            void a6;
            int a7;
            void a8;
            double a9 = a * Math.PI / 180.0;
            double a10 = (a - 1.0) * Math.PI / 180.0;
            double[] dArray = new double[4];
            dArray[0] = Math.cos(a9) * a8;
            dArray[1] = -Math.sin(a9) * a8;
            dArray[2] = Math.cos(a10) * a8;
            dArray[3] = -Math.sin(a10) * a8;
            double[] dArray2 = dArray;
            WorldRenderer worldRenderer = a4;
            worldRenderer.begin(6, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos((double)a7 + a6[2], (double)a5 + a6[3], 0.0);
            a4.pos((double)a7 + a6[0], (double)a5 + a6[1], 0.0);
            a4.pos(a7, (double)a5, 0.0);
            a3.<clinit>();
            d2 = a += 1.0;
        }
        GlStateManager.<clinit>();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableTexture2D();
        GL11.glEnable((int)3553);
    }

    public static void method1696() {
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
        GL11.glDisable((int)2848);
        GL11.glHint((int)3154, (int)4352);
        GL11.glHint((int)3155, (int)4352);
    }

    public Class1695() {
        Class1695 a;
    }

    public static void method1697(float a, float a2, float a3, float a4, int a5) {
        Class1695.method1698();
        RenderUtil.method656(a5);
        Class1695.method1691(a, a2, a3, a4);
        Class1695.method1696();
    }

    public static void method1698() {
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        GL11.glHint((int)3155, (int)4354);
    }

    public void method1699(String a, int a2, int a3, int a4) {
        GL11.glPushMatrix();
        GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        Class1695.method1693(a, a2 * 2, a3 * 2, a4);
        GL11.glPopMatrix();
    }
}

