/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonDeath;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonEyes;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderDragon
extends RenderLiving {
    public ModelDragon modelDragon;
    private static final ResourceLocation enderDragonCrystalBeamTextures = new ResourceLocation("textures/entity/endercrystal/endercrystal_beam.png");
    private static final ResourceLocation enderDragonExplodingTextures;
    private static final ResourceLocation enderDragonTextures;

    /*
     * WARNING - void declaration
     */
    public void drawRechargeRay(EntityDragon entityDragon, double d, double d2, double d3, float f) {
        int a;
        RenderDragon a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntityDragon entityDragon2 = entityDragon;
        float a8 = MathHelper.cos(((float)entityDragon2.healingEnderCrystal.innerRotation + f) * 0.2f) / 2.0f + 0.5f;
        a8 = (a8 * a8 + a8) * 0.2f;
        void v1 = a7;
        float a9 = (float)(entityDragon2.healingEnderCrystal.lastTickPosX - v1.bodyHelper - (a7.posX - a7.bodyHelper) * (double)(1.0f - a6));
        float a10 = (float)((double)a8 + a7.healingEnderCrystal.motionY - 1.0 - a7.entityLivingToAttack - (a7.slowed - a7.entityLivingToAttack) * (double)(1.0f - a6));
        float a11 = (float)(v1.healingEnderCrystal.posZ - a7.limbSwingAmount - (a7.deathTicks - a7.limbSwingAmount) * (double)(1.0f - a6));
        float f2 = a9;
        float f3 = a11;
        float a12 = MathHelper.abs(f2 * f2 + f3 * f3);
        float f4 = a9;
        float f5 = a10;
        float f6 = a11;
        float a13 = MathHelper.abs(f4 * f4 + f5 * f5 + f6 * f6);
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a5, (float)a4 + 2.0f, (float)a3);
        GlStateManager.clearColor((float)(-Math.atan2(a11, a9)) * 180.0f / (float)Math.PI - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor((float)(-Math.atan2(a12, a10)) * 180.0f / (float)Math.PI - 90.0f, 1.0f, 0.0f, 0.0f);
        Tessellator a14 = Tessellator.getInstance();
        WorldRenderer a15 = a14.getWorldRenderer();
        RenderHelper.<clinit>();
        GlStateManager.enableDepth();
        a2.bindTexture(enderDragonCrystalBeamTextures);
        GlStateManager.colorLogicOp(7425);
        float a16 = 0.0f - ((float)a7.chunkCoordY + a6) * 0.01f;
        float f7 = a9;
        float f8 = a10;
        float f9 = a11;
        float a17 = MathHelper.abs(f7 * f7 + f8 * f8 + f9 * f9) / 32.0f - ((float)a7.chunkCoordY + a6) * 0.01f;
        a15.begin(5, DefaultVertexFormats.POSITION_NORMAL);
        int a18 = 8;
        int n = a = 0;
        while (true) {
            void a19;
            if (n > 8) break;
            float a20 = MathHelper.cos((float)(a % 8) * (float)Math.PI * 2.0f / 8.0f) * 0.75f;
            float a21 = MathHelper.sqrt_float((float)(a % 8) * (float)Math.PI * 2.0f / 8.0f) * 0.75f;
            float f10 = (float)(a % 8) * 1.0f / 8.0f;
            WorldRenderer worldRenderer = a15;
            worldRenderer.pos(a20 * 0.2f, a21 * 0.2f, 0.0).tex((double)a19, a17).color(0, 0, 0, 255).noColor();
            worldRenderer.pos(a20, a21, a13).tex((double)a19, a16).color(255, 255, 255, 255).noColor();
            n = ++a;
        }
        a14.<clinit>();
        GlStateManager.disableFog();
        GlStateManager.colorLogicOp(7424);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.pushMatrix();
    }

    static {
        enderDragonTextures = new ResourceLocation("textures/entity/enderdragon/dragon_exploding.png");
        enderDragonExplodingTextures = new ResourceLocation("textures/entity/enderdragon/dragon.png");
    }

    /*
     * WARNING - void declaration
     */
    public void rotateCorpse(EntityDragon entityDragon, float f, float f2, float f3) {
        void a;
        void a2;
        EntityDragon entityDragon2 = entityDragon;
        float a3 = (float)entityDragon2.getMovementOffsets(7, f3)[0];
        void v1 = a2;
        float a4 = (float)(entityDragon2.getMovementOffsets(5, f3)[1] - v1.getMovementOffsets(10, (float)a)[1]);
        GlStateManager.clearColor(-a3, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a4 * 10.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.translate(0.0f, 0.0f, 1.0f);
        if (v1.maxHurtTime > 0) {
            RenderDragon a5;
            float f4;
            float a6 = ((float)a2.maxHurtTime + a - 1.0f) / 20.0f * 1.6f;
            a6 = MathHelper.abs(a6);
            if (f4 > 1.0f) {
                a6 = 1.0f;
            }
            GlStateManager.clearColor(a6 * a5.getDeathMaxRotation((EntityLivingBase)a2), 0.0f, 0.0f, 1.0f);
        }
    }

    public void renderModel(EntityDragon a, float a2, float a3, float a4, float a5, float a6, float a7) {
        RenderDragon a8;
        if (a.deathTicks > 0) {
            float a9 = (float)a.deathTicks / 200.0f;
            GlStateManager.bindTexture(515);
            GlStateManager.disableTexture2D();
            GlStateManager.alphaFunc(516, a9);
            a8.bindTexture(enderDragonTextures);
            ((ModelBase)((Object)a8.enderDragonExplodingTextures)).render(a, a2, a3, a4, a5, a6, a7);
            GlStateManager.alphaFunc(516, 0.1f);
            GlStateManager.bindTexture(514);
        }
        a8.canRenderName((Entity)a);
        ((ModelBase)((Object)a8.enderDragonExplodingTextures)).render(a, a2, a3, a4, a5, a6, a7);
        if (a.isLeashed > 0) {
            GlStateManager.bindTexture(514);
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableFog();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0f, 0.0f, 0.0f, 0.5f);
            ((ModelBase)((Object)a8.enderDragonExplodingTextures)).render(a, a2, a3, a4, a5, a6, a7);
            GlStateManager.disableNormalize();
            GlStateManager.<clinit>();
            GlStateManager.bindTexture(515);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityDragon entityDragon, double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void v0 = a6;
        BossStatus.setBossStatus((IBossDisplayData)v0, false);
        super.renderLeash((EntityLiving)v0, (double)a5, (double)a4, (double)a3, (float)a2, (float)a);
        if (v0.healingEnderCrystal != null) {
            RenderDragon a7;
            a7.drawRechargeRay((EntityDragon)a6, (double)a5, (double)a4, (double)a3, (float)a);
        }
    }

    public ResourceLocation getEntityTexture(EntityDragon a) {
        return enderDragonExplodingTextures;
    }

    public RenderDragon(RenderManager a) {
        RenderDragon a2;
        RenderDragon renderDragon = a2;
        super(a, new ModelDragon(0.0f), 0.5f);
        renderDragon.modelDragon = (ModelDragon)((Object)renderDragon.enderDragonExplodingTextures);
        RenderDragon renderDragon2 = a2;
        RenderDragon renderDragon3 = a2;
        renderDragon3.removeLayer(new LayerEnderDragonEyes(renderDragon3));
        a2.removeLayer(new LayerEnderDragonDeath());
    }
}

