/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import java.util.Random;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;

public class LayerArrow
implements LayerRenderer {
    private final RendererLivingEntity field_177168_a;

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public LayerArrow(RendererLivingEntity rendererLivingEntity) {
        LayerArrow a;
        a.field_177168_a = rendererLivingEntity;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doRenderLayer(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        int a9 = a.method1994();
        if (a9 > 0) {
            int a10;
            EntityLivingBase entityLivingBase = a;
            EntityArrow a11 = new EntityArrow(entityLivingBase.worldObj, entityLivingBase.movedDistance, (double)a.entityLivingToAttack, a.limbSwingAmount);
            Random a12 = new Random(a.getPortalCooldown());
            RenderHelper.<clinit>();
            int n = a10 = 0;
            while (n < a9) {
                void a13;
                void a14;
                LayerArrow a15;
                GlStateManager.disableRescaleNormal();
                ModelRenderer a16 = a15.field_177168_a.getMainModel().getRandomModelBox(a12);
                ModelBox modelBox = (ModelBox)a16.list.get(a12.nextInt(a16.list.size()));
                Random random = a12;
                a16.compileDisplayList(0.0625f);
                float a17 = a12.nextFloat();
                float a18 = random.nextFloat();
                float f = random.nextFloat();
                void v3 = a14;
                float a19 = (a14.posZ2 + (v3.posY1 - a14.posZ2) * a17) / 16.0f;
                void v4 = a14;
                float a20 = (v3.posX1 + (v4.posZ1 - v4.posX1) * a18) / 16.0f;
                void v5 = a14;
                float a21 = (v3.posY2 + (v5.posX2 - v5.posY2) * a13) / 16.0f;
                GlStateManager.translate(a19, a20, a21);
                a17 = a17 * 2.0f - 1.0f;
                a18 = a18 * 2.0f - 1.0f;
                a13 = a13 * 2.0f - 1.0f;
                a18 *= -1.0f;
                float f2 = a17 *= -1.0f;
                void v7 = a13 *= -1.0f;
                float a22 = MathHelper.abs(f2 * f2 + v7 * v7);
                a11.prevRotationYaw = a11.prevDistanceWalkedModified = (float)(Math.atan2(a17, (double)a13) * 180.0 / Math.PI);
                EntityArrow entityArrow = a11;
                entityArrow.entityCollisionReduction = entityArrow.stepHeight = (float)(Math.atan2(a18, a22) * 180.0 / Math.PI);
                double a23 = 0.0;
                double a24 = 0.0;
                double a25 = 0.0;
                a15.field_177168_a.getRenderManager().renderEntityWithPosYaw(a11, a23, a24, a25, 0.0f, a4);
                GlStateManager.pushMatrix();
                n = ++a10;
            }
            RenderHelper.enableGUIStandardItemLighting();
        }
    }
}

