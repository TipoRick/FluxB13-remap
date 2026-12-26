/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelMagmaCube;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.util.ResourceLocation;

public class RenderMagmaCube
extends RenderLiving {
    private static final ResourceLocation magmaCubeTextures = new ResourceLocation("textures/entity/slime/magmacube.png");

    public RenderMagmaCube(RenderManager a) {
        super(a, new ModelMagmaCube(), 0.25f);
        RenderMagmaCube a2;
    }

    public void preRenderCallback(EntityMagmaCube a, float a2) {
        EntityMagmaCube entityMagmaCube = a;
        int a3 = entityMagmaCube.getAttackStrength();
        EntityMagmaCube entityMagmaCube2 = a;
        float a4 = 1.0f / ((entityMagmaCube.squishAmount + (entityMagmaCube2.prevSquishFactor - entityMagmaCube2.squishAmount) * a2) / ((float)a3 * 0.5f + 1.0f) + 1.0f);
        float a5 = a3;
        GlStateManager.scale(a4 * a5, 1.0f / a4 * a5, a4 * a5);
    }

    public ResourceLocation getEntityTexture(EntityMagmaCube a) {
        return magmaCubeTextures;
    }
}

