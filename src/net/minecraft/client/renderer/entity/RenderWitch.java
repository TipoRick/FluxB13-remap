/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItemWitch;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.util.ResourceLocation;

public class RenderWitch
extends RenderLiving {
    private static final ResourceLocation witchTextures = new ResourceLocation("textures/entity/witch.png");

    public void doRender(EntityWitch a, double a2, double a3, double a4, float a5, float a6) {
        RenderWitch a7;
        ((ModelWitch)a7.mainModel).field_82900_g = a.getHeldItem() != null;
        super.renderLeash(a, a2, a3, a4, a5, a6);
    }

    public RenderWitch(RenderManager renderManager) {
        super(renderManager, new ModelWitch(0.0f), 0.5f);
        RenderWitch a;
        RenderWitch renderWitch = this;
        RenderWitch renderWitch2 = a;
        renderWitch2.removeLayer(new LayerHeldItemWitch(renderWitch2));
    }

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0f, 0.1875f, 0.0f);
    }

    public ResourceLocation getEntityTexture(EntityWitch a) {
        return witchTextures;
    }

    public void preRenderCallback(EntityWitch a, float a2) {
        GlStateManager.scale(0.9375f, 0.9375f, 0.9375f);
    }
}

