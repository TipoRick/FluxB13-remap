/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerSpiderEyes;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.util.ResourceLocation;

public class RenderSpider
extends RenderLiving {
    private static final ResourceLocation spiderTextures = new ResourceLocation("textures/entity/spider/spider.png");

    public float getDeathMaxRotation(EntitySpider a) {
        return 180.0f;
    }

    public RenderSpider(RenderManager renderManager) {
        super(renderManager, new ModelSpider(), 1.0f);
        RenderSpider a;
        RenderSpider renderSpider = this;
        RenderSpider renderSpider2 = a;
        renderSpider2.removeLayer(new LayerSpiderEyes(renderSpider2));
    }

    public ResourceLocation getEntityTexture(EntitySpider a) {
        return spiderTextures;
    }
}

