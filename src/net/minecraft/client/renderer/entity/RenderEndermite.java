/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.util.ResourceLocation;

public class RenderEndermite
extends RenderLiving {
    private static final ResourceLocation ENDERMITE_TEXTURES = new ResourceLocation("textures/entity/endermite.png");

    public RenderEndermite(RenderManager a) {
        RenderEndermite a2;
        ModelEnderMite modelEnderMite;
        modelEnderMite.<clinit>();
        super(a, modelEnderMite, 0.3f);
    }

    public ResourceLocation getEntityTexture(EntityEndermite a) {
        return ENDERMITE_TEXTURES;
    }

    public float getDeathMaxRotation(EntityEndermite a) {
        return 180.0f;
    }
}

