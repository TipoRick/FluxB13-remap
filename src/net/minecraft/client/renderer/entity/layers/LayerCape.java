/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.util.MathHelper;

public class LayerCape
implements LayerRenderer {
    private final RenderPlayer playerRenderer;

    @Override
    public void doRenderLayer(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        LayerCape a9;
        a9.doRenderLayer((AbstractClientPlayer)a, a2, a3, a4, a5, a6, a7, a8);
    }

    public LayerCape(RenderPlayer renderPlayer) {
        LayerCape a;
        a.playerRenderer = renderPlayer;
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void doRenderLayer(AbstractClientPlayer a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.hasSkin() && !a.isInvisible() && a.isWearing(EnumPlayerModelParts.CAPE) && a.getLocationSkin() != null) {
            void a9;
            LayerCape a10;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            AbstractClientPlayer abstractClientPlayer = a;
            a10.playerRenderer.bindTexture(abstractClientPlayer.getLocationSkin());
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, 0.0f, 0.125f);
            AbstractClientPlayer abstractClientPlayer2 = a;
            double d = abstractClientPlayer2.prevChasingPosY + (a.chasingPosZ - a.prevChasingPosY) * (double)a4 - (a.inventoryContainer + (a.movedDistance - a.inventoryContainer) * (double)a4);
            AbstractClientPlayer abstractClientPlayer3 = a;
            double a11 = abstractClientPlayer2.chasingPosX + (abstractClientPlayer3.prevChasingPosZ - a.chasingPosX) * (double)a4 - (a.moveForward + (a.renderOffsetY - a.moveForward) * (double)a4);
            double a12 = abstractClientPlayer3.chasingPosY + (a.prevChasingPosX - a.chasingPosY) * (double)a4 - (a.landMovementFactor + (a.limbSwingAmount - a.landMovementFactor) * (double)a4);
            AbstractClientPlayer abstractClientPlayer4 = a;
            float a13 = abstractClientPlayer.chasingPosY + (abstractClientPlayer4.prevChasingPosZ - abstractClientPlayer4.chasingPosY) * a4;
            double a14 = MathHelper.cos(a13 * (float)Math.PI / 180.0f);
            double a15 = -MathHelper.sqrt_float(a13 * (float)Math.PI / 180.0f);
            float a16 = (float)a11 * 10.0f;
            a16 = MathHelper.clamp_float(a16, -6.0f, 32.0f);
            float a17 = (float)(a9 * a14 + a12 * a15) * 100.0f;
            float a18 = (float)(a9 * a15 - a12 * a14) * 100.0f;
            if (a17 < 0.0f) {
                a17 = 0.0f;
            }
            if (a17 > 165.0f) {
                a17 = 165.0f;
            }
            AbstractClientPlayer abstractClientPlayer5 = a;
            float a19 = abstractClientPlayer5.renderOffsetX + (abstractClientPlayer5.prevCameraYaw - a.renderOffsetX) * a4;
            AbstractClientPlayer abstractClientPlayer6 = a;
            a16 += MathHelper.cos((abstractClientPlayer6.rotationYaw + (abstractClientPlayer6.isSwingInProgress - a.rotationYaw) * a4) * 6.0f) * 32.0f * a19;
            if (abstractClientPlayer5.isSilent()) {
                a16 += 25.0f;
                GlStateManager.translate(0.0f, 0.142f, -0.0178f);
            }
            GlStateManager.clearColor(6.0f + a17 / 2.0f + a16, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(a18 / 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.clearColor(-a18 / 2.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
            ((ModelPlayer)a10.playerRenderer.getMainModel()).renderCape(0.0625f);
            GlStateManager.pushMatrix();
        }
    }
}

