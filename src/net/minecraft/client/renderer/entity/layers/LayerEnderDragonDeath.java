/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.boss.EntityDragon;

public class LayerEnderDragonDeath
implements LayerRenderer {
    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(EntityDragon a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.deathTicks > 0) {
            int a9;
            Tessellator a10 = Tessellator.getInstance();
            WorldRenderer a11 = a10.getWorldRenderer();
            RenderHelper.<clinit>();
            float a12 = ((float)a.deathTicks + a4) / 200.0f;
            float a13 = 0.0f;
            if (a12 > 0.8f) {
                a13 = (a12 - 0.8f) / 0.2f;
            }
            Random a14 = new Random(432L);
            GlStateManager.enableRescaleNormal();
            GlStateManager.colorLogicOp(7425);
            GlStateManager.enableFog();
            GlStateManager.blendFunc(770, 1);
            GlStateManager.enableTexture2D();
            GlStateManager.disableFog();
            GlStateManager.depthMask(false);
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, -1.0f, -2.0f);
            int n = a9 = 0;
            while (true) {
                void a15;
                float f = a12;
                if (!((float)n < (f + f * f) / 2.0f * 60.0f)) break;
                Random random = a14;
                GlStateManager.clearColor(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.clearColor(random.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.clearColor(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.clearColor(random.nextFloat() * 360.0f + a12 * 90.0f, 0.0f, 0.0f, 1.0f);
                float a16 = random.nextFloat() * 20.0f + 5.0f + a13 * 10.0f;
                float f2 = random.nextFloat() * 2.0f + 1.0f + a13 * 2.0f;
                WorldRenderer worldRenderer = a11;
                WorldRenderer worldRenderer2 = a11;
                WorldRenderer worldRenderer3 = a11;
                worldRenderer3.begin(6, DefaultVertexFormats.BLOCK);
                worldRenderer3.pos(0.0, 0.0, 0.0).color(255, 255, 255, (int)(255.0f * (1.0f - a13))).noColor();
                worldRenderer2.pos(-0.866 * (double)a15, a16, -0.5f * a15).color(255, 0, 255, 0).noColor();
                worldRenderer2.pos(0.866 * (double)a15, a16, -0.5f * a15).color(255, 0, 255, 0).noColor();
                worldRenderer.pos(0.0, a16, 1.0f * a15).color(255, 0, 255, 0).noColor();
                worldRenderer.pos(-0.866 * (double)a15, a16, -0.5f * a15).color(255, 0, 255, 0).noColor();
                a10.<clinit>();
                n = ++a9;
            }
            GlStateManager.pushMatrix();
            GlStateManager.depthMask(true);
            GlStateManager.enableDepth();
            GlStateManager.<clinit>();
            GlStateManager.colorLogicOp(7424);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableNormalize();
            GlStateManager.disableTexture2D();
            RenderHelper.enableGUIStandardItemLighting();
        }
    }

    public LayerEnderDragonDeath() {
        LayerEnderDragonDeath a;
    }
}

