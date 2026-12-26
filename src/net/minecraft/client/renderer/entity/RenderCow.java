/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.util.ResourceLocation;

public class RenderCow
extends RenderLiving {
    private static final ResourceLocation cowTextures = new ResourceLocation("textures/entity/cow/cow.png");

    public ResourceLocation getEntityTexture(EntityCow a) {
        return cowTextures;
    }

    public RenderCow(RenderManager a, ModelBase a2, float a3) {
        super(a, a2, a3);
        RenderCow a4;
    }
}

