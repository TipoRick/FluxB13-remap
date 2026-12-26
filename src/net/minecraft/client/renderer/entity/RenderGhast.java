/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelGhast;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.util.ResourceLocation;

public class RenderGhast
extends RenderLiving {
    private static final ResourceLocation ghastTextures;
    private static final ResourceLocation ghastShootingTextures;

    public RenderGhast(RenderManager a) {
        super(a, new ModelGhast(), 0.5f);
        RenderGhast a2;
    }

    static {
        ghastShootingTextures = new ResourceLocation("textures/entity/ghast/ghast.png");
        ghastTextures = new ResourceLocation("textures/entity/ghast/ghast_shooting.png");
    }

    /*
     * WARNING - void declaration
     */
    public void preRenderCallback(EntityGhast a, float a2) {
        void a3;
        float a4 = 1.0f;
        float a5 = (8.0f + a4) / 2.0f;
        float f = (8.0f + 1.0f / a4) / 2.0f;
        void v0 = a3;
        GlStateManager.scale((float)v0, a5, (float)v0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public ResourceLocation getEntityTexture(EntityGhast a) {
        if (a.isAttacking()) {
            return ghastTextures;
        }
        return ghastShootingTextures;
    }
}

