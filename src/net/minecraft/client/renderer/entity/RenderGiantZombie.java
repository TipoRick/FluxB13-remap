/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderGiantZombie$1;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.util.ResourceLocation;

public class RenderGiantZombie
extends RenderLiving {
    private static final ResourceLocation zombieTextures = new ResourceLocation("textures/entity/zombie/zombie.png");
    private float scale;

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0f, 0.1875f, 0.0f);
    }

    /*
     * WARNING - void declaration
     */
    public RenderGiantZombie(RenderManager renderManager, ModelBase modelBase, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        RenderGiantZombie a5;
        RenderGiantZombie renderGiantZombie = a5;
        super((RenderManager)a4, (ModelBase)a3, (float)(a2 * a));
        renderGiantZombie.scale = f2;
        RenderGiantZombie renderGiantZombie2 = a5;
        renderGiantZombie.removeLayer(new LayerHeldItem(a5));
        RenderGiantZombie renderGiantZombie3 = a5;
        RenderGiantZombie renderGiantZombie4 = a5;
        renderGiantZombie4.removeLayer(new RenderGiantZombie$1(renderGiantZombie4, a5));
    }

    public ResourceLocation getEntityTexture(EntityGiantZombie a) {
        return zombieTextures;
    }

    public void preRenderCallback(EntityGiantZombie a, float a2) {
        RenderGiantZombie a3;
        RenderGiantZombie renderGiantZombie = a3;
        GlStateManager.scale(renderGiantZombie.scale, renderGiantZombie.scale, a3.scale);
    }
}

