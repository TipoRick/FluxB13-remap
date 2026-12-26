/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.util.ResourceLocation;

public class RenderSilverfish
extends RenderLiving {
    private static final ResourceLocation silverfishTextures = new ResourceLocation("textures/entity/silverfish.png");

    public float getDeathMaxRotation(EntitySilverfish a) {
        return 180.0f;
    }

    public ResourceLocation getEntityTexture(EntitySilverfish a) {
        return silverfishTextures;
    }

    public RenderSilverfish(RenderManager a) {
        RenderSilverfish a2;
        ModelSilverfish modelSilverfish;
        modelSilverfish.<clinit>();
        super(a, modelSilverfish, 0.3f);
    }
}

