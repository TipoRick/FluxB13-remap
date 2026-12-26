/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.profiler.Profiler;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class471;
import today.flux.utility.SystemInfo;

public class Class1305 {
    private static long longValue;
    private static long[] array;
    private static long[] array2;
    public static Class471 class471;
    private static long[] array3;
    public static Class471 class4712;
    private static long longValue2;
    private static long longValue3;
    private static long[] array4;
    private static boolean[] array5;
    private static long longValue4;
    private static long[] array6;
    public static Class471 class4713;
    public static Class471 class4714;
    private static long longValue5;
    private static Profiler profiler;
    private static long[] array7;
    public static Class471 class4715;
    private static long longValue6;
    public static Class471 class4716;
    public static Class471 class4717;
    public static boolean flag;
    private static int intValue;
    private static long longValue7;
    private static GameSettings gameSettings;
    private static long[] array8;
    private static long[] array9;
    private static Minecraft mc;
    private static long longValue8;
    private static int intValue2;

    /*
     * WARNING - void declaration
     */
    public static void method2370(ScaledResolution a) {
        if (gameSettings != null && Class1305.gameSettings.flag29) {
            int a2;
            int a3;
            void a4;
            long a5 = System.nanoTime();
            GlStateManager.deleteTexture(256);
            GlStateManager.matrixMode(5889);
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableColorLogic();
            GlStateManager.enablePolygonOffset();
            GlStateManager.ortho(0.0, Class1305.mc.leftClickCounter, Class1305.mc.tempDisplayHeight, 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(5888);
            GlStateManager.disableRescaleNormal();
            GlStateManager.enablePolygonOffset();
            GlStateManager.translate(0.0f, 0.0f, -2000.0f);
            GL11.glLineWidth((float)1.0f);
            GlStateManager.enableRescaleNormal();
            Tessellator a6 = Tessellator.getInstance();
            WorldRenderer worldRenderer = a6.getWorldRenderer();
            a4.begin(1, DefaultVertexFormats.BLOCK);
            int n = a3 = 0;
            while (n < array7.length) {
                a2 = (a3 - intValue2 & array7.length - 1) * 100 / array7.length;
                a2 += 155;
                float a7 = Class1305.mc.tempDisplayHeight;
                long a8 = 0L;
                if (array5[a3]) {
                    int n2 = a3;
                    int n3 = a2;
                    Class1305.method2375(n2, array7[n2], n3, n3 / 2, 0, a7, (WorldRenderer)a4);
                } else {
                    int n4 = a2;
                    Class1305.method2375(a3, array7[a3], n4, n4, n4, a7, (WorldRenderer)a4);
                    int n5 = a3;
                    a7 -= (float)Class1305.method2375(n5, array3[n5], a2 / 2, a2 / 2, a2 / 2, a7, (WorldRenderer)a4);
                    int n6 = a3;
                    a7 -= (float)Class1305.method2375(n6, array9[n6], 0, a2, 0, a7, (WorldRenderer)a4);
                    int n7 = a3;
                    int n8 = a2;
                    a7 -= (float)Class1305.method2375(n7, array4[n7], n8, n8, 0, a7, (WorldRenderer)a4);
                    int n9 = a3;
                    a7 -= (float)Class1305.method2375(n9, array[n9], a2, 0, 0, a7, (WorldRenderer)a4);
                    int n10 = a3;
                    int n11 = a2;
                    a7 -= (float)Class1305.method2375(n10, array8[n10], n11, 0, n11, a7, (WorldRenderer)a4);
                    int n12 = a3;
                    a7 -= (float)Class1305.method2375(n12, array2[n12], 0, 0, a2, a7, (WorldRenderer)a4);
                    int n13 = a3;
                    int n14 = a2;
                    float f = a7 - (float)Class1305.method2375(n13, array6[n13], 0, n14, n14, a7, (WorldRenderer)a4);
                }
                n = ++a3;
            }
            a6.<clinit>();
            GlStateManager.matrixMode(5889);
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5888);
            GlStateManager.pushMatrix();
            GlStateManager.disableNormalize();
            float a22 = 1.0f - (float)((double)(System.currentTimeMillis() - longValue) / 1000.0);
            a22 = SystemInfo.method2511(a22, 0.0f, 1.0f);
            a2 = (int)(170.0f + a22 * 85.0f);
            int a7 = (int)(100.0f + a22 * 55.0f);
            int a9 = (int)(10.0f + a22 * 10.0f);
            int a10 = a2 << 16 | a7 << 8 | a9;
            int a11 = 512 / a.getScaledHeight() + 2;
            int a12 = Class1305.mc.tempDisplayHeight / a.getScaledHeight() - 8;
            GuiIngame a13 = Class1305.mc.ingameGUI;
            GuiIngame.drawRect(a11 - 1, a12 - 1, a11 + 50, a12 + 10, -1605349296);
            Class1305.mc.standardGalacticFontRenderer.drawString(new StringBuilder().insert(0, " ").append(intValue).append(" MB/s").toString(), a11, a12, a10);
            longValue7 = System.nanoTime() - a5;
        }
    }

    public static boolean method2371() {
        return flag;
    }

    private static long method2372() {
        Runtime a = Runtime.getRuntime();
        return a.totalMemory() - a.freeMemory();
    }

    public static boolean method2373() {
        long l;
        long a = System.currentTimeMillis();
        long a2 = Class1305.method2372();
        boolean a3 = false;
        if (a2 < longValue8) {
            double a4 = (double)longValue4 / 1000000.0;
            double a5 = (double)longValue2 / 1000.0;
            int a6 = (int)(a4 / a5);
            if (a6 > 0) {
                intValue = a6;
            }
            longValue = a;
            longValue6 = a2;
            longValue2 = 0L;
            longValue4 = 0L;
            a3 = true;
            l = a;
        } else {
            longValue2 = a - longValue;
            longValue4 = a2 - longValue6;
            l = a;
        }
        longValue3 = l;
        longValue8 = a2;
        return a3;
    }

    public static void method2374() {
        if (mc == null) {
            mc = Minecraft.getMinecraft();
            gameSettings = Class1305.mc.gameSettings;
            profiler = Class1305.mc.mcProfiler;
        }
        if (Class1305.gameSettings.flag10 && Class1305.gameSettings.flag29) {
            flag = true;
            long a = System.nanoTime();
            if (longValue5 == -1L) {
                longValue5 = a;
                return;
            }
            int a2 = intValue2 & array7.length - 1;
            ++intValue2;
            boolean a3 = Class1305.method2373();
            Class1305.array7[a2] = a - longValue5 - longValue7;
            Class1305.array6[a2] = Class1305.class4713.longValue2;
            Class1305.array2[a2] = Class1305.class4717.longValue2;
            Class1305.array8[a2] = Class1305.class4714.longValue2;
            Class1305.array[a2] = Class1305.class4715.longValue2;
            Class1305.array4[a2] = Class1305.class4712.longValue2;
            Class1305.array9[a2] = Class1305.class4716.longValue2;
            Class1305.array3[a2] = Class1305.class471.longValue2;
            Class1305.array5[a2] = a3;
            Class471.method246(class4713);
            Class471.method246(class4717);
            Class471.method246(class4712);
            Class471.method246(class4715);
            Class471.method246(class4714);
            Class471.method246(class4716);
            Class471.method246(class471);
            longValue5 = System.nanoTime();
            return;
        }
        flag = false;
        longValue5 = -1L;
    }

    public Class1305() {
        Class1305 a;
    }

    private static long method2375(int a, long a2, int a3, int a4, int a5, float a6, WorldRenderer a7) {
        long a8 = a2 / 200000L;
        if (a8 < 3L) {
            return 0L;
        }
        WorldRenderer worldRenderer = a7;
        int n = a;
        worldRenderer.pos((float)n + 0.5f, a6 - (float)a8 + 0.5f, 0.0).color(a3, a4, a5, 255).noColor();
        worldRenderer.pos((float)n + 0.5f, a6 + 0.5f, 0.0).color(a3, a4, a5, 255).noColor();
        return a8;
    }

    static {
        flag = false;
        class4713 = new Class471();
        class4717 = new Class471();
        class4714 = new Class471();
        class4715 = new Class471();
        class4712 = new Class471();
        class4716 = new Class471();
        class471 = new Class471();
        array7 = new long[512];
        array6 = new long[512];
        array2 = new long[512];
        array8 = new long[512];
        array = new long[512];
        array4 = new long[512];
        array9 = new long[512];
        array3 = new long[512];
        array5 = new boolean[512];
        intValue2 = 0;
        longValue5 = -1L;
        longValue7 = 0L;
        longValue = System.currentTimeMillis();
        longValue6 = Class1305.method2372();
        longValue3 = longValue;
        longValue8 = longValue6;
        longValue2 = 1L;
        longValue4 = 0L;
        intValue = 0;
    }
}

