/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderArrow
extends Render {
    private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");

    public ResourceLocation getEntityTexture(EntityArrow a) {
        return arrowTextures;
    }

    public RenderArrow(RenderManager a) {
        super(a);
        RenderArrow a2;
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityArrow a, double a2, double a3, double a4, float a5, float a6) {
        int a7;
        void a8;
        void a9;
        RenderArrow a10;
        a10.canRenderName(a);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        EntityArrow entityArrow = a;
        EntityArrow entityArrow2 = a;
        GlStateManager.clearColor(entityArrow.prevRotationYaw + (entityArrow2.prevDistanceWalkedModified - a.prevRotationYaw) * a6 - 90.0f, 0.0f, 1.0f, 0.0f);
        EntityArrow entityArrow3 = a;
        GlStateManager.clearColor((float)(entityArrow.damage + (entityArrow3.arrowShake - entityArrow3.damage) * a6), 0.0f, 0.0f, 1.0f);
        Tessellator a11 = Tessellator.getInstance();
        WorldRenderer a12 = a11.getWorldRenderer();
        int a13 = 0;
        float a14 = 0.0f;
        float a15 = 0.5f;
        float a16 = (float)(0 + a13 * 10) / 32.0f;
        float a17 = (float)(5 + a13 * 10) / 32.0f;
        float a18 = 0.0f;
        float a19 = 0.15625f;
        float f = (float)(5 + a13 * 10) / 32.0f;
        float a20 = (float)(10 + a13 * 10) / 32.0f;
        float a21 = 0.05625f;
        GlStateManager.enableAlpha();
        float f2 = (float)entityArrow2.ticksInGround - a6;
        if (a9 > 0.0f) {
            float a22 = -MathHelper.cos((float)(a9 * 3.0f)) * a9;
            GlStateManager.clearColor(a22, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.clearColor(45.0f, 1.0f, 0.0f, 0.0f);
        float f3 = a21;
        GlStateManager.scale(f3, f3, f3);
        GlStateManager.translate(-4.0f, 0.0f, 0.0f);
        GL11.glNormal3f((float)a21, (float)0.0f, (float)0.0f);
        WorldRenderer worldRenderer = a12;
        WorldRenderer worldRenderer2 = a12;
        WorldRenderer worldRenderer3 = a12;
        WorldRenderer worldRenderer4 = a12;
        WorldRenderer worldRenderer5 = a12;
        worldRenderer5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer5.pos(-7.0, -2.0, -2.0).tex(a18, (double)a8).noColor();
        worldRenderer4.pos(-7.0, -2.0, 2.0).tex(a19, (double)a8).noColor();
        worldRenderer4.pos(-7.0, 2.0, 2.0).tex(a19, a20).noColor();
        worldRenderer3.pos(-7.0, 2.0, -2.0).tex(a18, a20).noColor();
        a11.<clinit>();
        GL11.glNormal3f((float)(-a21), (float)0.0f, (float)0.0f);
        worldRenderer3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(-7.0, 2.0, -2.0).tex(a18, (double)a8).noColor();
        worldRenderer2.pos(-7.0, 2.0, 2.0).tex(a19, (double)a8).noColor();
        worldRenderer.pos(-7.0, -2.0, 2.0).tex(a19, a20).noColor();
        worldRenderer.pos(-7.0, -2.0, -2.0).tex(a18, a20).noColor();
        a11.<clinit>();
        int n = a7 = 0;
        while (true) {
            if (n >= 4) break;
            GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glNormal3f((float)0.0f, (float)0.0f, (float)a21);
            WorldRenderer worldRenderer6 = a12;
            WorldRenderer worldRenderer7 = a12;
            a12.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            worldRenderer7.pos(-8.0, -2.0, 0.0).tex(a14, a16).noColor();
            worldRenderer7.pos(8.0, -2.0, 0.0).tex(a15, a16).noColor();
            worldRenderer6.pos(8.0, 2.0, 0.0).tex(a15, a17).noColor();
            worldRenderer6.pos(-8.0, 2.0, 0.0).tex(a14, a17).noColor();
            a11.<clinit>();
            n = ++a7;
        }
        GlStateManager.enableCull();
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }
}

