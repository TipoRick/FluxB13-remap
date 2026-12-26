/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderBat
extends RenderLiving {
    private static final ResourceLocation batTextures = new ResourceLocation("textures/entity/bat.png");

    public ResourceLocation getEntityTexture(EntityBat a) {
        return batTextures;
    }

    public void preRenderCallback(EntityBat a, float a2) {
        GlStateManager.scale(0.35f, 0.35f, 0.35f);
    }

    public RenderBat(RenderManager a) {
        super(a, new ModelBat(), 0.25f);
        RenderBat a2;
    }

    public void rotateCorpse(EntityBat a, float a2, float a3, float a4) {
        RenderBat renderBat;
        RenderBat a5;
        if (!a.getCanSpawnHere()) {
            GlStateManager.translate(0.0f, MathHelper.sqrt_float(a2 * 0.3f) * 0.1f, 0.0f);
            renderBat = a5;
        } else {
            GlStateManager.translate(0.0f, -0.1f, 0.0f);
            renderBat = a5;
        }
        super.rotateCorpse(a, a2, a3, a4);
    }
}

