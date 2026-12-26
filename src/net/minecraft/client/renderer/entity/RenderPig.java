/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerSaddle;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.util.ResourceLocation;

public class RenderPig
extends RenderLiving {
    private static final ResourceLocation pigTextures = new ResourceLocation("textures/entity/pig/pig.png");

    public ResourceLocation getEntityTexture(EntityPig a) {
        return pigTextures;
    }

    public RenderPig(RenderManager renderManager, ModelBase modelBase, float f) {
        super(renderManager, modelBase, f);
        RenderPig a;
        RenderPig renderPig = this;
        RenderPig renderPig2 = a;
        renderPig2.removeLayer(new LayerSaddle(renderPig2));
    }
}

