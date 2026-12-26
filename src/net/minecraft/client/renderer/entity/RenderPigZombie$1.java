/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderPigZombie;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class RenderPigZombie$1
extends LayerBipedArmor {
    public final RenderPigZombie field_177198_a;

    /*
     * WARNING - void declaration
     */
    public RenderPigZombie$1(RenderPigZombie renderPigZombie, RendererLivingEntity rendererLivingEntity) {
        RenderPigZombie$1 a;
        void a2;
        a.field_177198_a = a2;
        super(rendererLivingEntity);
    }

    @Override
    public void initArmor() {
        RenderPigZombie$1 a;
        RenderPigZombie$1 renderPigZombie$1 = a;
        renderPigZombie$1.field_177186_d = new ModelZombie(0.5f, true);
        RenderPigZombie$1 renderPigZombie$12 = a;
        renderPigZombie$1.field_177189_c = new ModelZombie(1.0f, true);
    }
}

