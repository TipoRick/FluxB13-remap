/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.util.ResourceLocation;

public class RenderLeashKnot
extends Render {
    private static final ResourceLocation leashKnotTextures = new ResourceLocation("textures/entity/lead_knot.png");
    private ModelSkeletonHead modelSkeletonHead;

    public RenderLeashKnot(RenderManager renderManager) {
        super(renderManager);
        RenderLeashKnot a;
        RenderLeashKnot renderLeashKnot = a;
        renderLeashKnot.modelSkeletonHead = new ModelSkeletonHead();
    }

    public ResourceLocation getEntityTexture(EntityLeashKnot a) {
        return leashKnotTextures;
    }

    public void doRender(EntityLeashKnot a, double a2, double a3, double a4, float a5, float a6) {
        RenderLeashKnot a7;
        GlStateManager.disableRescaleNormal();
        GlStateManager.enableDepth();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        float a8 = 0.0625f;
        GlStateManager.enableAlpha();
        GlStateManager.scale(-1.0f, -1.0f, 1.0f);
        GlStateManager.disableTexture2D();
        a7.canRenderName(a);
        a7.modelSkeletonHead.render(a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, a8);
        GlStateManager.pushMatrix();
        super.doRender(a, a2, a3, a4, a5, a6);
    }
}

