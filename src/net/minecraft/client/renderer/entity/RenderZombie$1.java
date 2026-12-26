/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderZombie;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class RenderZombie$1
extends LayerBipedArmor {
    public final RenderZombie field_177200_a;

    @Override
    public void initArmor() {
        RenderZombie$1 a;
        RenderZombie$1 renderZombie$1 = a;
        renderZombie$1.field_177186_d = new ModelZombie(0.5f, true);
        RenderZombie$1 renderZombie$12 = a;
        renderZombie$1.field_177189_c = new ModelZombie(1.0f, true);
    }

    /*
     * WARNING - void declaration
     */
    public RenderZombie$1(RenderZombie renderZombie, RendererLivingEntity rendererLivingEntity) {
        RenderZombie$1 a;
        void a2;
        a.field_177200_a = a2;
        super(rendererLivingEntity);
    }
}

