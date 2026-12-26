/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class Class2422 {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void method1925(String a, int a2, int a3, int a4, int a5, boolean a6) {
        try {
            double a7;
            AbstractClientPlayer.getDownloadImageSkin(AbstractClientPlayer.getLocationSkin(a), a).loadTexture(Minecraft.getMinecraft().getResourceManager());
            Minecraft.getMinecraft().getTextureManager().deleteTexture(AbstractClientPlayer.getLocationSkin(a));
            Tessellator a8 = Tessellator.getInstance();
            WorldRenderer a9 = a8.getWorldRenderer();
            GL11.glEnable((int)3042);
            if (a6) {
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            } else {
                GL11.glColor4f((float)0.9f, (float)0.9f, (float)0.9f, (float)1.0f);
            }
            double a10 = 32.0;
            double a11 = 32.0;
            double a12 = 32.0;
            double d = 32.0;
            WorldRenderer worldRenderer = a9;
            WorldRenderer worldRenderer2 = a9;
            int n = a2;
            WorldRenderer worldRenderer3 = a9;
            worldRenderer3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            worldRenderer3.pos((double)a2 + 0.0, (double)a3 + (double)a5, 0.0).tex((float)(a12 + 0.0) * 0.00390625f, (float)(a7 + a11) * 0.00390625f).noColor();
            a9.pos((double)n + (double)a4, (double)a3 + (double)a5, 0.0).tex((float)(a12 + a10) * 0.00390625f, (float)(a7 + a11) * 0.00390625f).noColor();
            worldRenderer2.pos((double)n + (double)a4, (double)a3 + 0.0, 0.0).tex((float)(a12 + a10) * 0.00390625f, (float)(a7 + 0.0) * 0.00390625f).noColor();
            worldRenderer2.pos((double)a2 + 0.0, (double)a3 + 0.0, 0.0).tex((float)(a12 + 0.0) * 0.00390625f, (float)(a7 + 0.0) * 0.00390625f).noColor();
            a8.<clinit>();
            a10 = 32.0;
            a11 = 32.0;
            a12 = 160.0;
            a7 = 32.0;
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            worldRenderer.pos((double)a2 + 0.0, (double)a3 + (double)a5, 0.0).tex((float)(a12 + 0.0) * 0.00390625f, (float)(a7 + a11) * 0.00390625f).noColor();
            worldRenderer.pos((double)a2 + (double)a4, (double)a3 + (double)a5, 0.0).tex((float)(a12 + a10) * 0.00390625f, (float)(a7 + a11) * 0.00390625f).noColor();
            worldRenderer.pos((double)a2 + (double)a4, (double)a3 + 0.0, 0.0).tex((float)(a12 + a10) * 0.00390625f, (float)(a7 + 0.0) * 0.00390625f).noColor();
            worldRenderer.pos((double)a2 + 0.0, (double)a3 + 0.0, 0.0).tex((float)(a12 + 0.0) * 0.00390625f, (float)(a7 + 0.0) * 0.00390625f).noColor();
            a8.<clinit>();
            GL11.glDisable((int)3042);
            return;
        }
        catch (Exception a13) {
            a13.printStackTrace();
            return;
        }
    }

    public static String method1926(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = 4 << 4 ^ (3 ^ 5) << 1;
        int n5 = 2 << 3;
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

    public Class2422() {
        Class2422 a;
    }
}

