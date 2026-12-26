/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelWither;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerWitherAura;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.util.ResourceLocation;

public class RenderWither
extends RenderLiving {
    private static final ResourceLocation invulnerableWitherTextures = new ResourceLocation("textures/entity/wither/wither_invulnerable.png");
    private static final ResourceLocation witherTextures = new ResourceLocation("textures/entity/wither/wither.png");

    public void preRenderCallback(EntityWither a, float a2) {
        float a3 = 2.0f;
        int a4 = a.getTotalArmorValue();
        if (a4 > 0) {
            a3 -= ((float)a4 - a2) / 220.0f * 0.5f;
        }
        float f = a3;
        GlStateManager.scale(f, f, f);
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityWither entityWither, double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void v0 = a6;
        BossStatus.setBossStatus((IBossDisplayData)v0, true);
        super.renderLeash((EntityLiving)v0, (double)a5, (double)a4, (double)a3, (float)a2, (float)a);
    }

    public RenderWither(RenderManager renderManager) {
        super(renderManager, new ModelWither(0.0f), 1.0f);
        RenderWither a;
        RenderWither renderWither = this;
        RenderWither renderWither2 = a;
        renderWither2.removeLayer(new LayerWitherAura(renderWither2));
    }

    public ResourceLocation getEntityTexture(EntityWither a) {
        block2: {
            block3: {
                int a2 = a.getTotalArmorValue();
                if (a2 <= 0) break block2;
                if (a2 > 80) break block3;
                if (a2 / 5 % 2 == 1) break block2;
            }
            return invulnerableWitherTextures;
        }
        return witherTextures;
    }
}

