/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderGiantZombie;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class RenderGiantZombie$1
extends LayerBipedArmor {
    public final RenderGiantZombie field_177197_a;

    @Override
    public void initArmor() {
        RenderGiantZombie$1 a;
        RenderGiantZombie$1 renderGiantZombie$1 = a;
        renderGiantZombie$1.field_177186_d = new ModelZombie(0.5f, true);
        RenderGiantZombie$1 renderGiantZombie$12 = a;
        renderGiantZombie$1.field_177189_c = new ModelZombie(1.0f, true);
    }

    /*
     * WARNING - void declaration
     */
    public RenderGiantZombie$1(RenderGiantZombie renderGiantZombie, RendererLivingEntity rendererLivingEntity) {
        RenderGiantZombie$1 a;
        void a2;
        a.field_177197_a = a2;
        super(rendererLivingEntity);
    }
}

