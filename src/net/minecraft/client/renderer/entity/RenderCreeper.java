/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerCreeperCharge;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderCreeper
extends RenderLiving {
    private static final ResourceLocation creeperTextures = new ResourceLocation("textures/entity/creeper/creeper.png");

    public int getColorMultiplier(EntityCreeper a, float a2, float a3) {
        float a4 = a.getCreeperFlashIntensity(a3);
        if ((int)(a4 * 10.0f) % 2 == 0) {
            return 0;
        }
        int a5 = (int)(a4 * 0.2f * 255.0f);
        a5 = MathHelper.clamp_int(a5, 0, 255);
        return a5 << 24 | 0xFFFFFF;
    }

    public RenderCreeper(RenderManager renderManager) {
        super(renderManager, new ModelCreeper(), 0.5f);
        RenderCreeper a;
        RenderCreeper renderCreeper = this;
        RenderCreeper renderCreeper2 = a;
        renderCreeper2.removeLayer(new LayerCreeperCharge(renderCreeper2));
    }

    public ResourceLocation getEntityTexture(EntityCreeper a) {
        return creeperTextures;
    }

    public void preRenderCallback(EntityCreeper a, float a2) {
        float a3;
        float a4 = a.getCreeperFlashIntensity(a2);
        float a5 = 1.0f + MathHelper.cos(a4 * 100.0f) * a4 * 0.01f;
        a4 = MathHelper.clamp_float(a4, 0.0f, 1.0f);
        a4 *= a4;
        a4 *= a4;
        float f = a3 = (1.0f + a4 * 0.4f) * a5;
        GlStateManager.scale(f, (1.0f + a4 * 0.1f) / a5, f);
    }
}

