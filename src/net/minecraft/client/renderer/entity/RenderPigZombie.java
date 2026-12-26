/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPigZombie$1;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.util.ResourceLocation;

public class RenderPigZombie
extends RenderBiped {
    private static final ResourceLocation ZOMBIE_PIGMAN_TEXTURE = new ResourceLocation("textures/entity/zombie_pigman.png");

    public ResourceLocation getEntityTexture(EntityPigZombie a) {
        return ZOMBIE_PIGMAN_TEXTURE;
    }

    public RenderPigZombie(RenderManager renderManager) {
        super(renderManager, new ModelZombie(), 0.5f, 1.0f);
        RenderPigZombie a;
        RenderPigZombie renderPigZombie = this;
        RenderPigZombie renderPigZombie2 = a;
        renderPigZombie2.removeLayer(new LayerHeldItem(renderPigZombie2));
        RenderPigZombie renderPigZombie3 = a;
        RenderPigZombie renderPigZombie4 = a;
        renderPigZombie4.removeLayer(new RenderPigZombie$1(renderPigZombie4, a));
    }
}

