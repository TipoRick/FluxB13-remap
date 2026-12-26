/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerSheepWool;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.util.ResourceLocation;

public class RenderSheep
extends RenderLiving {
    private static final ResourceLocation shearedSheepTextures = new ResourceLocation("textures/entity/sheep/sheep.png");

    public RenderSheep(RenderManager renderManager, ModelBase modelBase, float f) {
        super(renderManager, modelBase, f);
        RenderSheep a;
        RenderSheep renderSheep = this;
        RenderSheep renderSheep2 = a;
        renderSheep2.removeLayer(new LayerSheepWool(renderSheep2));
    }

    public ResourceLocation getEntityTexture(EntitySheep a) {
        return shearedSheepTextures;
    }
}

