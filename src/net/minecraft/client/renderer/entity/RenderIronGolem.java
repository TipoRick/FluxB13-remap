/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerIronGolemFlower;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.util.ResourceLocation;

public class RenderIronGolem
extends RenderLiving {
    private static final ResourceLocation ironGolemTextures = new ResourceLocation("textures/entity/iron_golem.png");

    public RenderIronGolem(RenderManager renderManager) {
        super(renderManager, new ModelIronGolem(), 0.5f);
        RenderIronGolem a;
        RenderIronGolem renderIronGolem = this;
        RenderIronGolem renderIronGolem2 = a;
        renderIronGolem2.removeLayer(new LayerIronGolemFlower(renderIronGolem2));
    }

    public void rotateCorpse(EntityIronGolem a, float a2, float a3, float a4) {
        RenderIronGolem a5;
        EntityIronGolem entityIronGolem = a;
        super.rotateCorpse(entityIronGolem, a2, a3, a4);
        if ((double)entityIronGolem.experienceValue >= 0.01) {
            float a6 = 13.0f;
            EntityIronGolem entityIronGolem2 = a;
            float a7 = (Math.abs((entityIronGolem2.jumpMovementFactor - entityIronGolem2.experienceValue * (1.0f - a4) + 6.0f) % a6 - a6 * 0.5f) - a6 * 0.25f) / (a6 * 0.25f);
            GlStateManager.clearColor(6.5f * a7, 0.0f, 0.0f, 1.0f);
        }
    }

    public ResourceLocation getEntityTexture(EntityIronGolem a) {
        return ironGolemTextures;
    }
}

