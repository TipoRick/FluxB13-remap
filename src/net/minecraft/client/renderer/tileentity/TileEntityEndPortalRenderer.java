/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager$TexGen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class2620;

public class TileEntityEndPortalRenderer
extends TileEntitySpecialRenderer {
    private static final Random field_147527_e;
    public FloatBuffer field_147528_b = GLAllocation.createDirectFloatBuffer(16);
    private static final ResourceLocation END_SKY_TEXTURE;
    private static final ResourceLocation END_PORTAL_TEXTURE;

    public TileEntityEndPortalRenderer() {
        TileEntityEndPortalRenderer a;
    }

    public void method150(Class2620 a, double a2, double a3, double a4, float a5, int a6) {
        int a7;
        TileEntityEndPortalRenderer a8;
        TileEntityEndPortalRenderer tileEntityEndPortalRenderer = a8;
        float a9 = (float)((TileEntityRendererDispatcher)((Object)tileEntityEndPortalRenderer.END_PORTAL_TEXTURE)).staticPlayerX;
        float a10 = (float)((TileEntityRendererDispatcher)((Object)tileEntityEndPortalRenderer.END_PORTAL_TEXTURE)).entityZ;
        float a11 = (float)((TileEntityRendererDispatcher)((Object)tileEntityEndPortalRenderer.END_PORTAL_TEXTURE)).entityX;
        GlStateManager.disableAlpha();
        field_147527_e.setSeed(31100L);
        float a12 = 0.75f;
        int n = a7 = 0;
        while (true) {
            float a13;
            if (n >= 16) break;
            GlStateManager.disableRescaleNormal();
            float a14 = 16 - a7;
            float f = 0.0625f;
            float a15 = 1.0f / (a14 + 1.0f);
            if (a7 == 0) {
                a8.bindTexture(END_SKY_TEXTURE);
                a15 = 0.1f;
                a14 = 65.0f;
                a13 = 0.125f;
                GlStateManager.enableFog();
                GlStateManager.blendFunc(770, 771);
            }
            if (a7 >= 1) {
                a8.bindTexture(END_PORTAL_TEXTURE);
            }
            if (a7 == 1) {
                GlStateManager.enableFog();
                GlStateManager.blendFunc(1, 1);
                a13 = 0.5f;
            }
            float a16 = (float)(-(a3 + (double)a12));
            float a17 = a16 + (float)ActiveRenderInfo.getPosition().yCoord;
            float a18 = a16 + a14 + (float)ActiveRenderInfo.getPosition().yCoord;
            float a19 = a17 / a18;
            a19 = (float)(a3 + (double)a12) + a19;
            GlStateManager.translate(a9, a19, a11);
            GlStateManager.texGen(GlStateManager$TexGen.Q, 9217);
            GlStateManager.texGen(GlStateManager$TexGen.S, 9217);
            GlStateManager.texGen(GlStateManager$TexGen.R, 9217);
            GlStateManager.texGen(GlStateManager$TexGen.T, 9216);
            GlStateManager.texGen(GlStateManager$TexGen.Q, 9473, a8.func_147525_a(1.0f, 0.0f, 0.0f, 0.0f));
            GlStateManager.texGen(GlStateManager$TexGen.S, 9473, a8.func_147525_a(0.0f, 0.0f, 1.0f, 0.0f));
            GlStateManager.texGen(GlStateManager$TexGen.R, 9473, a8.func_147525_a(0.0f, 0.0f, 0.0f, 1.0f));
            GlStateManager.texGen(GlStateManager$TexGen.T, 9474, a8.func_147525_a(0.0f, 1.0f, 0.0f, 0.0f));
            GlStateManager.enableTexGenCoord(GlStateManager$TexGen.Q);
            GlStateManager.enableTexGenCoord(GlStateManager$TexGen.S);
            GlStateManager.enableTexGenCoord(GlStateManager$TexGen.R);
            GlStateManager.enableTexGenCoord(GlStateManager$TexGen.T);
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5890);
            GlStateManager.disableRescaleNormal();
            GlStateManager.enablePolygonOffset();
            GlStateManager.translate(0.0f, (float)(Minecraft.getSystemTime() % 700000L) / 700000.0f, 0.0f);
            float f2 = a13;
            GlStateManager.scale(f2, f2, f2);
            GlStateManager.translate(0.5f, 0.5f, 0.0f);
            int n2 = a7;
            GlStateManager.clearColor((float)(n2 * n2 * 4321 + a7 * 9) * 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.translate(-0.5f, -0.5f, 0.0f);
            GlStateManager.translate(-a9, -a11, -a10);
            a17 = a16 + (float)ActiveRenderInfo.getPosition().yCoord;
            GlStateManager.translate((float)ActiveRenderInfo.getPosition().zCoord * a14 / a17, (float)ActiveRenderInfo.getPosition().xCoord * a14 / a17, -a10);
            Tessellator a20 = Tessellator.getInstance();
            WorldRenderer a21 = a20.getWorldRenderer();
            a21.begin(7, DefaultVertexFormats.BLOCK);
            float a22 = (field_147527_e.nextFloat() * 0.5f + 0.1f) * a15;
            float a23 = (field_147527_e.nextFloat() * 0.5f + 0.4f) * a15;
            float a24 = (field_147527_e.nextFloat() * 0.5f + 0.5f) * a15;
            if (a7 == 0) {
                a23 = a24 = 1.0f * a15;
                a22 = a24;
            }
            WorldRenderer worldRenderer = a21;
            double d = a2;
            WorldRenderer worldRenderer2 = a21;
            worldRenderer2.pos(a2, a3 + (double)a12, a4).color(a22, a23, a24, 1.0f).noColor();
            worldRenderer2.pos(a2, a3 + (double)a12, a4 + 1.0).color(a22, a23, a24, 1.0f).noColor();
            worldRenderer.pos(d + 1.0, a3 + (double)a12, a4 + 1.0).color(a22, a23, a24, 1.0f).noColor();
            worldRenderer.pos(d + 1.0, a3 + (double)a12, a4).color(a22, a23, a24, 1.0f).noColor();
            a20.<clinit>();
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5888);
            a8.bindTexture(END_SKY_TEXTURE);
            n = ++a7;
        }
        GlStateManager.<clinit>();
        GlStateManager.disableTexGenCoord(GlStateManager$TexGen.Q);
        GlStateManager.disableTexGenCoord(GlStateManager$TexGen.S);
        GlStateManager.disableTexGenCoord(GlStateManager$TexGen.R);
        GlStateManager.disableTexGenCoord(GlStateManager$TexGen.T);
        GlStateManager.enableColorLogic();
    }

    static {
        END_SKY_TEXTURE = new ResourceLocation("textures/environment/end_sky.png");
        END_PORTAL_TEXTURE = new ResourceLocation("textures/entity/end_portal.png");
        field_147527_e = new Random(31100L);
    }

    private FloatBuffer func_147525_a(float f, float f2, float f3, float f4) {
        TileEntityEndPortalRenderer a;
        Buffer buffer = this.field_147528_b.clear();
        TileEntityEndPortalRenderer tileEntityEndPortalRenderer = a;
        this.field_147528_b.put(f).put(f2).put(f3).put(f4);
        tileEntityEndPortalRenderer.field_147528_b.flip();
        return tileEntityEndPortalRenderer.field_147528_b;
    }
}

