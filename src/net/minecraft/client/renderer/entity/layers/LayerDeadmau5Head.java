/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerDeadmau5Head
implements LayerRenderer {
    private final RenderPlayer playerRenderer;

    public LayerDeadmau5Head(RenderPlayer renderPlayer) {
        LayerDeadmau5Head a;
        a.playerRenderer = renderPlayer;
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }

    public void doRenderLayer(AbstractClientPlayer a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        if (a.getName().equals("deadmau5") && a.hasPlayerInfo() && !a.isInvisible()) {
            int a9;
            LayerDeadmau5Head a10;
            a10.playerRenderer.bindTexture(a.getLocationCape());
            int n = a9 = 0;
            while (true) {
                if (n >= 2) break;
                AbstractClientPlayer abstractClientPlayer = a;
                AbstractClientPlayer abstractClientPlayer2 = a;
                AbstractClientPlayer abstractClientPlayer3 = a;
                float a11 = abstractClientPlayer.newPosY + (abstractClientPlayer.experienceTotal - abstractClientPlayer2.newPosY) * a4 - (abstractClientPlayer3.chasingPosY + (abstractClientPlayer3.prevChasingPosZ - a.chasingPosY) * a4);
                AbstractClientPlayer abstractClientPlayer4 = a;
                float a12 = abstractClientPlayer2.newRotationPitch + (abstractClientPlayer4.isJumping - abstractClientPlayer4.newRotationPitch) * a4;
                GlStateManager.disableRescaleNormal();
                GlStateManager.clearColor(a11, 0.0f, 1.0f, 0.0f);
                GlStateManager.clearColor(a12, 1.0f, 0.0f, 0.0f);
                GlStateManager.translate(0.375f * (float)(a9 * 2 - 1), 0.0f, 0.0f);
                GlStateManager.translate(0.0f, -0.375f, 0.0f);
                GlStateManager.clearColor(-a12, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(-a11, 0.0f, 1.0f, 0.0f);
                GlStateManager.scale(1.3333334f, 1.3333334f, 1.3333334f);
                ((ModelPlayer)a10.playerRenderer.getMainModel()).postRenderArm(0.0625f);
                GlStateManager.pushMatrix();
                n = ++a9;
            }
        }
    }
}

