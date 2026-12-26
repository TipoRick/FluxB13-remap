/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.ResourceLocation;

public class RenderOcelot
extends RenderLiving {
    private static final ResourceLocation blackOcelotTextures;
    private static final ResourceLocation ocelotTextures;
    private static final ResourceLocation redOcelotTextures;
    private static final ResourceLocation siameseOcelotTextures;

    public RenderOcelot(RenderManager a, ModelBase a2, float a3) {
        super(a, a2, a3);
        RenderOcelot a4;
    }

    public void preRenderCallback(EntityOcelot a, float a2) {
        RenderOcelot a3;
        EntityOcelot entityOcelot = a;
        super.preRenderCallback(entityOcelot, a2);
        if (entityOcelot.isTamed()) {
            GlStateManager.scale(0.8f, 0.8f, 0.8f);
        }
    }

    public ResourceLocation getEntityTexture(EntityOcelot a) {
        switch (a.getTameSkin()) {
            default: {
                return siameseOcelotTextures;
            }
            case 1: {
                while (false) {
                }
                return ocelotTextures;
            }
            case 2: {
                return redOcelotTextures;
            }
            case 3: {
                return blackOcelotTextures;
            }
        }
    }

    static {
        ocelotTextures = new ResourceLocation("textures/entity/cat/black.png");
        siameseOcelotTextures = new ResourceLocation("textures/entity/cat/ocelot.png");
        redOcelotTextures = new ResourceLocation("textures/entity/cat/red.png");
        blackOcelotTextures = new ResourceLocation("textures/entity/cat/siamese.png");
    }
}

