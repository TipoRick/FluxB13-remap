/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Properties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import today.flux.misc.Class2715;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class1972 {
    private float[] array;
    private boolean flag;
    private float floatValue;
    public String text;
    private int intValue;
    private int intValue2;
    private int intValue3;
    public static final float[] array2;
    private int intValue4;
    public int intValue5;
    private int intValue6;

    /*
     * WARNING - void declaration
     */
    private void method2628(Tessellator a, int a2) {
        void a3;
        Tessellator tessellator = a;
        WorldRenderer a4 = tessellator.getWorldRenderer();
        double a5 = (double)(a2 % 3) / 3.0;
        double d = (double)(a2 / 3) / 2.0;
        WorldRenderer worldRenderer = a4;
        WorldRenderer worldRenderer2 = a4;
        a4.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(-100.0, -100.0, -100.0).tex(a5, (double)a3).noColor();
        worldRenderer2.pos(-100.0, -100.0, 100.0).tex(a5, (double)(a3 + 0.5)).noColor();
        worldRenderer.pos(100.0, -100.0, 100.0).tex(a5 + 0.3333333333333333, (double)(a3 + 0.5)).noColor();
        worldRenderer.pos(100.0, -100.0, -100.0).tex(a5 + 0.3333333333333333, (double)a3).noColor();
        tessellator.<clinit>();
    }

    private int method2629(String a) {
        if (a == null) {
            return -1;
        }
        String[] a2 = SystemInfo.method2589(a, ":");
        if (a2.length != 2) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid time: ").append(a).toString());
            return -1;
        }
        String a3 = a2[0];
        int a4 = SystemInfo.method2578(a3, -1);
        int a5 = SystemInfo.method2578(a2[1], -1);
        if (a4 >= 0) {
            if (a4 <= 23 && a5 >= 0) {
                if (a5 <= 59) {
                    if ((a4 -= 6) < 0) {
                        a4 += 24;
                    }
                    return a4 * 1000 + (int)((double)a5 / 60.0 * 1000.0);
                }
            }
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Invalid time: ").append(a).toString());
        return -1;
    }

    public boolean method2630(String a) {
        Class1972 a2;
        if (a2.text == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "No source texture: ").append(a).toString());
            return false;
        }
        Class1972 class1972 = a2;
        class1972.text = Class655.method267(class1972.text, Class655.method258(a));
        if (class1972.intValue >= 0 && a2.intValue4 >= 0 && a2.intValue6 >= 0) {
            Class1972 class19722 = a2;
            Class1972 class19723 = a2;
            int a3 = class19722.method2635(class19722.intValue4 - class19723.intValue);
            if (class19723.intValue2 < 0) {
                Class1972 class19724 = a2;
                class19724.intValue2 = class19724.method2635(class19724.intValue6 - a3);
            }
            Class1972 class19725 = a2;
            Class1972 class19726 = a2;
            int a4 = class19725.method2635(class19725.intValue2 - class19726.intValue4);
            int a5 = class19725.method2635(class19726.intValue6 - a2.intValue2);
            int a6 = class19725.method2635(class19725.intValue - a2.intValue6);
            int a7 = a3 + a4 + a5 + a6;
            if (a7 != 24000) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid fadeIn/fadeOut times, sum is more than 24h: ").append(a7).toString());
                return false;
            }
            if (a2.floatValue < 0.0f) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid speed: ").append(a2.floatValue).toString());
                return false;
            }
            return true;
        }
        SystemInfo.method2481("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
        return false;
    }

    private boolean method2631(String a, boolean a2) {
        if (a == null) {
            return a2;
        }
        if (a.toLowerCase().equals("true")) {
            return true;
        }
        if (a.toLowerCase().equals("false")) {
            return false;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown boolean: ").append(a).toString());
        return a2;
    }

    static {
        float[] fArray = new float[3];
        fArray[0] = 1.0f;
        fArray[1] = 0.0f;
        fArray[2] = 0.0f;
        array2 = fArray;
    }

    private float[] method2632(String a, float[] a2) {
        int a3;
        if (a == null) {
            return a2;
        }
        String[] a4 = SystemInfo.method2589(a, " ");
        if (a4.length != 3) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid axis: ").append(a).toString());
            return a2;
        }
        float[] a5 = new float[3];
        int n = a3 = 0;
        while (n < a4.length) {
            int n2 = a3;
            a5[n2] = SystemInfo.method2561(a4[n2], Float.MIN_VALUE);
            if (a5[a3] == Float.MIN_VALUE) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid axis: ").append(a).toString());
                return a2;
            }
            if (a5[a3] < -1.0f || a5[a3] > 1.0f) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid axis values: ").append(a).toString());
                return a2;
            }
            n = ++a3;
        }
        float a22 = a5[0];
        float a6 = a5[1];
        float a7 = a5[2];
        float f = a22;
        float f2 = a6;
        float f3 = a7;
        if (f * f + f2 * f2 + f3 * f3 < 1.0E-5f) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid axis values: ").append(a).toString());
            return a2;
        }
        float[] fArray = new float[3];
        fArray[0] = a7;
        fArray[1] = a6;
        fArray[2] = -a22;
        return fArray;
    }

    private boolean method2633(int a, int a2, int a3) {
        if (a2 <= a3) {
            if (a >= a2 && a <= a3) {
                return true;
            }
            return false;
        }
        if (a >= a2 || a <= a3) {
            return true;
        }
        return false;
    }

    public void method2634(int a, float a2, float a3) {
        float f;
        Class1972 a4;
        float a5 = a3 * a4.method2637(a);
        a5 = SystemInfo.method2511(a5, 0.0f, 1.0f);
        if (f >= 1.0E-4f) {
            Class1972 class1972 = a4;
            GlStateManager.disableLight(class1972.intValue5);
            Class2715.method3064(class1972.intValue3, a5);
            GlStateManager.disableRescaleNormal();
            if (class1972.flag) {
                GlStateManager.clearColor(a2 * 360.0f * a4.floatValue, a4.array[0], a4.array[1], a4.array[2]);
            }
            Tessellator a6 = Tessellator.getInstance();
            GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(-90.0f, 0.0f, 0.0f, 1.0f);
            Class1972 class19722 = a4;
            Tessellator tessellator = a6;
            Class1972 class19723 = a4;
            Tessellator tessellator2 = a6;
            a4.method2628(tessellator2, 4);
            GlStateManager.disableRescaleNormal();
            GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
            class19723.method2628(tessellator2, 1);
            GlStateManager.pushMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.clearColor(-90.0f, 1.0f, 0.0f, 0.0f);
            class19723.method2628(a6, 0);
            GlStateManager.pushMatrix();
            GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
            a4.method2628(tessellator, 5);
            GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
            class19722.method2628(tessellator, 2);
            GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
            class19722.method2628(a6, 3);
            GlStateManager.pushMatrix();
        }
    }

    private int method2635(int a) {
        int n = a;
        while (true) {
            if (n < 24000) break;
            n = a -= 24000;
        }
        int n2 = a;
        while (n2 < 0) {
            n2 = a += 24000;
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public Class1972(Properties properties, String string) {
        void a;
        Class1972 a2;
        void a3;
        void v0 = a3;
        Class1972 class1972 = a2;
        Class1972 class19722 = a2;
        Class1972 class19723 = a2;
        Class1972 class19724 = a2;
        a2.text = null;
        class19724.intValue = -1;
        class19724.intValue4 = -1;
        class19723.intValue2 = -1;
        class19723.intValue6 = -1;
        class19722.intValue3 = 1;
        class19722.flag = false;
        class1972.floatValue = 1.0f;
        class1972.array = array2;
        class1972.intValue5 = -1;
        a2.text = a3.getProperty("source", (String)a);
        a2.intValue = a2.method2629(a3.getProperty("startFadeIn"));
        a2.intValue4 = a2.method2629(a3.getProperty("endFadeIn"));
        a2.intValue2 = a2.method2629(a3.getProperty("startFadeOut"));
        a2.intValue6 = a2.method2629(v0.getProperty("endFadeOut"));
        a2.intValue3 = Class2715.method3063(v0.getProperty("blend"));
        a2.flag = a2.method2631(a3.getProperty("rotate"), true);
        a2.floatValue = a2.method2636(a3.getProperty("speed"), 1.0f);
        a2.array = a2.method2632(properties.getProperty("axis"), array2);
    }

    private float method2636(String a, float a2) {
        if (a == null) {
            return a2;
        }
        float a3 = SystemInfo.method2561(a, Float.MIN_VALUE);
        if (a3 == Float.MIN_VALUE) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid value: ").append(a).toString());
            return a2;
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    private float method2637(int n) {
        void a;
        Class1972 a2;
        Class1972 class1972 = a2;
        if (class1972.method2633(n, this.intValue, class1972.intValue4)) {
            Class1972 class19722 = a2;
            Class1972 class19723 = a2;
            int a3 = class19722.method2635(class19722.intValue4 - class19723.intValue);
            int a4 = class19723.method2635((int)(a - a2.intValue));
            return (float)a4 / (float)a3;
        }
        Class1972 class19724 = a2;
        if (a2.method2633((int)a, class19724.intValue4, class19724.intValue2)) {
            return 1.0f;
        }
        Class1972 class19725 = a2;
        if (a2.method2633((int)a, class19725.intValue2, class19725.intValue6)) {
            Class1972 class19726 = a2;
            Class1972 class19727 = a2;
            int a5 = class19726.method2635(class19726.intValue6 - class19727.intValue2);
            int a6 = class19727.method2635((int)(a - a2.intValue2));
            return 1.0f - (float)a6 / (float)a5;
        }
        return 0.0f;
    }

    public boolean method2638(int n) {
        Class1972 a;
        Class1972 class1972 = a;
        if (!class1972.method2633(n, this.intValue6, class1972.intValue)) {
            return true;
        }
        return false;
    }
}

