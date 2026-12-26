/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class Class88 {
    private float floatValue;
    private float floatValue2;
    private ModelRenderer modelRenderer;
    private float floatValue3;
    private int intValue;
    private float floatValue4;
    private int intValue2;
    private float floatValue5;
    private float floatValue6;
    private int intValue3;
    private int intValue4;
    private int intValue5;
    private float floatValue7;
    private float floatValue8;

    public void method2064(Tessellator a, float a2) {
        Class88 a3;
        Class88 class88 = a3;
        Class88 class882 = a3;
        GlStateManager.translate(class88.floatValue8 * a2, class882.floatValue4 * a2, a3.floatValue6 * a2);
        float a4 = class88.floatValue3;
        float a5 = class882.floatValue7;
        float a6 = class88.floatValue2;
        float a7 = class88.floatValue;
        if (class88.modelRenderer.isHidden) {
            Class88 class883 = a3;
            a4 = class883.floatValue7;
            a5 = class883.floatValue3;
        }
        if (a3.modelRenderer.showModel) {
            Class88 class884 = a3;
            a6 = class884.floatValue;
            a7 = class884.floatValue2;
        }
        Class88 class885 = a3;
        Class88.method2066(a, a4, a6, a5, a7, class885.intValue, class885.intValue2, a2 * (float)a3.intValue5, a3.modelRenderer.rotateAngleY, a3.modelRenderer.rotationPointX);
        GlStateManager.translate(-a3.floatValue8 * a2, -a3.floatValue4 * a2, -a3.floatValue6 * a2);
    }

    public static String method2065(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 2 << 3 ^ 2;
        int n5 = 3 ^ 5;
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

    /*
     * WARNING - void declaration
     */
    public Class88(ModelRenderer modelRenderer, int n, int n2, float f, float f2, float f3, int n3, int n4, int n5, float f4) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        void a10;
        Class88 a11;
        Class88 class88 = a11;
        Class88 class882 = a11;
        Class88 class883 = a11;
        Class88 class884 = a11;
        Class88 class885 = a11;
        Class88 class886 = a11;
        Class88 class887 = a11;
        Class88 class888 = a11;
        Class88 class889 = a11;
        Class88 class8810 = a11;
        Class88 class8811 = a11;
        Class88 class8812 = a11;
        Class88 class8813 = a11;
        Class88 class8814 = a11;
        class8814.modelRenderer = null;
        class8814.intValue4 = 0;
        class8813.intValue3 = 0;
        class8813.floatValue8 = 0.0f;
        class8812.floatValue4 = 0.0f;
        class8812.floatValue6 = 0.0f;
        class8811.intValue = 0;
        class8811.intValue2 = 0;
        class8810.intValue5 = 0;
        class8810.floatValue5 = 0.0f;
        class889.floatValue3 = 0.0f;
        class889.floatValue2 = 0.0f;
        class888.floatValue7 = 0.0f;
        class888.floatValue = 0.0f;
        class887.modelRenderer = a10;
        class887.intValue4 = a9;
        class886.intValue3 = a8;
        class886.floatValue8 = a7;
        class885.floatValue4 = a6;
        class885.floatValue6 = a5;
        class884.intValue = a4;
        class884.intValue2 = a3;
        class883.intValue5 = a2;
        class883.floatValue5 = a;
        class882.floatValue3 = (float)a9 / a10.rotateAngleY;
        class882.floatValue2 = (float)a8 / a10.rotationPointX;
        class88.floatValue7 = (float)(a9 + a4) / a10.rotateAngleY;
        class88.floatValue = (float)(n2 + a3) / a10.rotationPointX;
    }

    public static void method2066(Tessellator a, float a2, float a3, float a4, float a5, int a6, int a7, float a8, float a9, float a10) {
        float a11;
        float a12;
        float a13;
        int a14;
        if (a8 < 6.25E-4f) {
            a8 = 6.25E-4f;
        }
        float a15 = a4 - a2;
        float a16 = a5 - a3;
        double a17 = MathHelper.wrapAngleTo180_float(a15) * (a9 / 16.0f);
        double a18 = MathHelper.wrapAngleTo180_float(a16) * (a10 / 16.0f);
        Tessellator tessellator = a;
        WorldRenderer a19 = tessellator.getWorldRenderer();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)-1.0f);
        WorldRenderer worldRenderer = a19;
        double d = a17;
        WorldRenderer worldRenderer2 = a19;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(0.0, 0.0, 0.0).tex(a2, a3).noColor();
        a19.pos(d, 0.0, 0.0).tex(a4, a3).noColor();
        worldRenderer.pos(d, a18, 0.0).tex(a4, a5).noColor();
        worldRenderer.pos(0.0, a18, 0.0).tex(a2, a5).noColor();
        tessellator.<clinit>();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)1.0f);
        WorldRenderer worldRenderer3 = a19;
        double d2 = a17;
        WorldRenderer worldRenderer4 = a19;
        worldRenderer4.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer4.pos(0.0, a18, a8).tex(a2, a5).noColor();
        a19.pos(d2, a18, a8).tex(a4, a5).noColor();
        worldRenderer3.pos(d2, 0.0, a8).tex(a4, a3).noColor();
        worldRenderer3.pos(0.0, 0.0, a8).tex(a2, a3).noColor();
        tessellator.<clinit>();
        float a20 = 0.5f * a15 / (float)a6;
        float a21 = 0.5f * a16 / (float)a7;
        GL11.glNormal3f((float)-1.0f, (float)0.0f, (float)0.0f);
        a19.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        int n = a14 = 0;
        while (n < a6) {
            a13 = (float)a14 / (float)a6;
            float f = a2 + a15 * a13 + a20;
            WorldRenderer worldRenderer5 = a19;
            float f2 = a13;
            a19.pos((double)a13 * a17, 0.0, a8).tex(a12, a3).noColor();
            a19.pos((double)f2 * a17, 0.0, 0.0).tex(a12, a3).noColor();
            worldRenderer5.pos((double)f2 * a17, a18, 0.0).tex(a12, a5).noColor();
            worldRenderer5.pos((double)a13 * a17, a18, a8).tex(a12, a5).noColor();
            n = ++a14;
        }
        a.<clinit>();
        GL11.glNormal3f((float)1.0f, (float)0.0f, (float)0.0f);
        a19.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        int n2 = a14 = 0;
        while (n2 < a6) {
            a13 = (float)a14 / (float)a6;
            a12 = a2 + a15 * a13 + a20;
            a11 = a13 + 1.0f / (float)a6;
            WorldRenderer worldRenderer6 = a19;
            float f = a11;
            a19.pos((double)a11 * a17, a18, a8).tex(a12, a5).noColor();
            a19.pos((double)f * a17, a18, 0.0).tex(a12, a5).noColor();
            worldRenderer6.pos((double)f * a17, 0.0, 0.0).tex(a12, a3).noColor();
            worldRenderer6.pos((double)a11 * a17, 0.0, a8).tex(a12, a3).noColor();
            n2 = ++a14;
        }
        a.<clinit>();
        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        a19.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        int n3 = a14 = 0;
        while (n3 < a7) {
            a13 = (float)a14 / (float)a7;
            a12 = a3 + a16 * a13 + a21;
            a11 = a13 + 1.0f / (float)a7;
            WorldRenderer worldRenderer7 = a19;
            double d3 = a17;
            a19.pos(0.0, (double)a11 * a18, 0.0).tex(a2, a12).noColor();
            a19.pos(d3, (double)a11 * a18, 0.0).tex(a4, a12).noColor();
            worldRenderer7.pos(d3, (double)a11 * a18, a8).tex(a4, a12).noColor();
            worldRenderer7.pos(0.0, (double)a11 * a18, a8).tex(a2, a12).noColor();
            n3 = ++a14;
        }
        a.<clinit>();
        GL11.glNormal3f((float)0.0f, (float)-1.0f, (float)0.0f);
        a19.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        int n4 = a14 = 0;
        while (n4 < a7) {
            a13 = (float)a14 / (float)a7;
            a12 = a3 + a16 * a13 + a21;
            WorldRenderer worldRenderer8 = a19;
            WorldRenderer worldRenderer9 = a19;
            worldRenderer9.pos(a17, (double)a13 * a18, 0.0).tex(a4, a12).noColor();
            worldRenderer9.pos(0.0, (double)a13 * a18, 0.0).tex(a2, a12).noColor();
            worldRenderer8.pos(0.0, (double)a13 * a18, a8).tex(a2, a12).noColor();
            worldRenderer8.pos(a17, (double)a13 * a18, a8).tex(a4, a12).noColor();
            n4 = ++a14;
        }
        a.<clinit>();
    }
}

