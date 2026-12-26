/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelSnowMan;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerSnowmanHead;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.util.ResourceLocation;

public class RenderSnowMan
extends RenderLiving {
    private static final ResourceLocation snowManTextures = new ResourceLocation("textures/entity/snowman.png");

    public ResourceLocation getEntityTexture(EntitySnowman a) {
        return snowManTextures;
    }

    @Override
    public ModelSnowMan getMainModel() {
        RenderSnowMan a;
        return (ModelSnowMan)super.getMainModel();
    }

    public RenderSnowMan(RenderManager renderManager) {
        super(renderManager, new ModelSnowMan(), 0.5f);
        RenderSnowMan a;
        RenderSnowMan renderSnowMan = this;
        RenderSnowMan renderSnowMan2 = a;
        renderSnowMan2.removeLayer(new LayerSnowmanHead(renderSnowMan2));
    }
}

