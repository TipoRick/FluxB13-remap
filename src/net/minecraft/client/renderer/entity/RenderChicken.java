/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderChicken
extends RenderLiving {
    private static final ResourceLocation chickenTextures = new ResourceLocation("textures/entity/chicken.png");

    /*
     * WARNING - void declaration
     */
    public float handleRotationFloat(EntityChicken entityChicken, float f) {
        void a;
        void a2;
        EntityChicken entityChicken2 = entityChicken;
        void v1 = a2;
        float a3 = entityChicken2.destPos + (entityChicken2.wingRotDelta - v1.destPos) * a;
        void v2 = a2;
        float a4 = v1.wingRotation + (v2.field_70884_g - v2.wingRotation) * a;
        return (MathHelper.cos(a3) + 1.0f) * a4;
    }

    public RenderChicken(RenderManager a, ModelBase a2, float a3) {
        super(a, a2, a3);
        RenderChicken a4;
    }

    public ResourceLocation getEntityTexture(EntityChicken a) {
        return chickenTextures;
    }
}

