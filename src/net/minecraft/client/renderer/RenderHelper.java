/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderHelper {
    private static FloatBuffer colorBuffer;
    private static final Vec3 LIGHT0_POS;
    private static final Vec3 LIGHT1_POS;

    public static void disableStandardItemLighting() {
        GlStateManager.disableRescaleNormal();
        GlStateManager.clearColor(-30.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(165.0f, 1.0f, 0.0f, 0.0f);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.pushMatrix();
    }

    private static FloatBuffer setColorBuffer(double a, double a2, double a3, double a4) {
        return RenderHelper.setColorBuffer((float)a, (float)a2, (float)a3, (float)a4);
    }

    private static FloatBuffer setColorBuffer(float a, float a2, float a3, float a4) {
        colorBuffer.clear();
        colorBuffer.put(a).put(a2).put(a3).put(a4);
        colorBuffer.flip();
        return colorBuffer;
    }

    public void enableStandardItemLighting() {
        RenderHelper a;
        a();
    }

    public static void enableGUIStandardItemLighting() {
        GlStateManager.enableColorLogic();
        GlStateManager.enableLight(0);
        GlStateManager.enableLight(1);
        GlStateManager.disableColorLogic();
        GlStateManager.colorMaterial(1032, 5634);
        float a = 0.4f;
        float a2 = 0.6f;
        float a3 = 0.0f;
        GL11.glLight((int)16384, (int)4611, (FloatBuffer)RenderHelper.setColorBuffer(RenderHelper.LIGHT0_POS.zCoord, RenderHelper.LIGHT0_POS.yCoord, RenderHelper.LIGHT0_POS.xCoord, 0.0));
        float f = a2;
        GL11.glLight((int)16384, (int)4609, (FloatBuffer)RenderHelper.setColorBuffer(f, f, f, 1.0f));
        GL11.glLight((int)16384, (int)4608, (FloatBuffer)RenderHelper.setColorBuffer(0.0f, 0.0f, 0.0f, 1.0f));
        float f2 = a3;
        GL11.glLight((int)16384, (int)4610, (FloatBuffer)RenderHelper.setColorBuffer(f2, f2, f2, 1.0f));
        GL11.glLight((int)16385, (int)4611, (FloatBuffer)RenderHelper.setColorBuffer(RenderHelper.LIGHT1_POS.zCoord, RenderHelper.LIGHT1_POS.yCoord, RenderHelper.LIGHT1_POS.xCoord, 0.0));
        float f3 = a2;
        GL11.glLight((int)16385, (int)4609, (FloatBuffer)RenderHelper.setColorBuffer(f3, f3, f3, 1.0f));
        GL11.glLight((int)16385, (int)4608, (FloatBuffer)RenderHelper.setColorBuffer(0.0f, 0.0f, 0.0f, 1.0f));
        float f4 = a3;
        GL11.glLight((int)16385, (int)4610, (FloatBuffer)RenderHelper.setColorBuffer(f4, f4, f4, 1.0f));
        GlStateManager.colorLogicOp(7424);
        float f5 = a;
        GL11.glLightModel((int)2899, (FloatBuffer)RenderHelper.setColorBuffer(f5, f5, f5, 1.0f));
    }

    static {
        GlStateManager.disableAlpha();
        GlStateManager.clear(0);
        GlStateManager.clear(1);
        GlStateManager.method3219();
    }

    static {
        colorBuffer = GLAllocation.createDirectFloatBuffer(16);
        LIGHT0_POS = new Vec3(0.2f, 1.0, -0.7f).normalize();
        LIGHT1_POS = new Vec3(-0.2f, 1.0, 0.7f).normalize();
    }
}

