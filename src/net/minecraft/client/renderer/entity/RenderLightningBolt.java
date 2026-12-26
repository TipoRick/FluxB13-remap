/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.ResourceLocation;

public class RenderLightningBolt
extends Render {
    public RenderLightningBolt(RenderManager a) {
        super(a);
        RenderLightningBolt a2;
    }

    public void doRender(EntityLightningBolt a, double a2, double a3, double a4, float a5, float a6) {
        int a7;
        Tessellator a8 = Tessellator.getInstance();
        WorldRenderer a9 = a8.getWorldRenderer();
        GlStateManager.enableRescaleNormal();
        GlStateManager.disableAlpha();
        GlStateManager.enableFog();
        GlStateManager.blendFunc(770, 1);
        double[] a10 = new double[8];
        double[] a11 = new double[8];
        double a12 = 0.0;
        double a13 = 0.0;
        Random a14 = new Random(a.boltVertex);
        int n = a7 = 7;
        while (n >= 0) {
            int n2 = a7--;
            a10[n2] = a12;
            a11[n2] = a13;
            a12 += (double)(a14.nextInt(11) - 5);
            a13 += (double)(a14.nextInt(11) - 5);
            n = a7;
        }
        int n3 = a7 = 0;
        while (true) {
            int a15;
            if (n3 >= 4) break;
            Random a16 = new Random(a.boltVertex);
            int n4 = a15 = 0;
            while (true) {
                if (n4 >= 3) break;
                int a17 = 7;
                int a18 = 0;
                if (a15 > 0) {
                    a17 = 7 - a15;
                }
                if (a15 > 0) {
                    a18 = a17 - 2;
                }
                double a19 = a10[a17] - a12;
                double a20 = a11[a17] - a13;
                int n5 = a17;
                while (n5 >= a18) {
                    int a21;
                    int a22;
                    WorldRenderer worldRenderer;
                    double a23 = a19;
                    double a24 = a20;
                    if (a15 == 0) {
                        a19 += (double)(a16.nextInt(11) - 5);
                        a20 += (double)(a16.nextInt(11) - 5);
                        worldRenderer = a9;
                    } else {
                        a19 += (double)(a16.nextInt(31) - 15);
                        a20 += (double)(a16.nextInt(31) - 15);
                        worldRenderer = a9;
                    }
                    worldRenderer.begin(5, DefaultVertexFormats.BLOCK);
                    float a25 = 0.5f;
                    float a26 = 0.45f;
                    float a27 = 0.45f;
                    float a28 = 0.5f;
                    double a29 = 0.1 + (double)a7 * 0.2;
                    if (a15 == 0) {
                        a29 *= (double)a22 * 0.1 + 1.0;
                    }
                    double a30 = 0.1 + (double)a7 * 0.2;
                    if (a15 == 0) {
                        a30 *= (double)(a22 - 1) * 0.1 + 1.0;
                    }
                    int n6 = a21 = 0;
                    while (true) {
                        double a31;
                        double a32;
                        double a33;
                        double a34;
                        block30: {
                            block29: {
                                block28: {
                                    block27: {
                                        block26: {
                                            block25: {
                                                block24: {
                                                    block23: {
                                                        if (n6 >= 5) break;
                                                        a34 = a2 + 0.5 - a29;
                                                        a33 = a4 + 0.5 - a29;
                                                        if (a21 == 1) break block23;
                                                        if (a21 != 2) break block24;
                                                    }
                                                    a34 += a29 * 2.0;
                                                }
                                                if (a21 == 2) break block25;
                                                if (a21 != 3) break block26;
                                            }
                                            a33 += a29 * 2.0;
                                        }
                                        a32 = a2 + 0.5 - a30;
                                        a31 = a4 + 0.5 - a30;
                                        if (a21 == 1) break block27;
                                        if (a21 != 2) break block28;
                                    }
                                    a32 += a30 * 2.0;
                                }
                                if (a21 == 2) break block29;
                                if (a21 != 3) break block30;
                            }
                            a31 += a30 * 2.0;
                        }
                        a9.pos(a32 + a19, a3 + (double)(a22 * 16), a31 + a20).color(0.45f, 0.45f, 0.5f, 0.3f).noColor();
                        a9.pos(a34 + a23, a3 + (double)((a22 + 1) * 16), a33 + a24).color(0.45f, 0.45f, 0.5f, 0.3f).noColor();
                        n6 = ++a21;
                    }
                    a8.<clinit>();
                    n5 = --a22;
                }
                n4 = ++a15;
            }
            n3 = ++a7;
        }
        GlStateManager.<clinit>();
        GlStateManager.enableColorLogic();
        GlStateManager.disableNormalize();
    }

    public ResourceLocation getEntityTexture(EntityLightningBolt a) {
        return null;
    }
}

