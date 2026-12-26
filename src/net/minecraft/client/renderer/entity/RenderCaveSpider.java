/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.util.ResourceLocation;

public class RenderCaveSpider
extends RenderSpider {
    private static final ResourceLocation caveSpiderTextures = new ResourceLocation("textures/entity/spider/cave_spider.png");

    public RenderCaveSpider(RenderManager a) {
        RenderCaveSpider a2;
        RenderCaveSpider renderCaveSpider = a2;
        super(a);
        renderCaveSpider.caveSpiderTextures *= 0.7f;
    }

    public void preRenderCallback(EntityCaveSpider a, float a2) {
        GlStateManager.scale(0.7f, 0.7f, 0.7f);
    }

    public ResourceLocation getEntityTexture(EntityCaveSpider a) {
        return caveSpiderTextures;
    }
}

