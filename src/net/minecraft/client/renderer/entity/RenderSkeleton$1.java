/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelSkeleton;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

public class RenderSkeleton$1
extends LayerBipedArmor {
    public final RenderSkeleton field_177199_a;

    /*
     * WARNING - void declaration
     */
    public RenderSkeleton$1(RenderSkeleton renderSkeleton, RendererLivingEntity rendererLivingEntity) {
        RenderSkeleton$1 a;
        void a2;
        a.field_177199_a = a2;
        super(rendererLivingEntity);
    }

    @Override
    public void initArmor() {
        RenderSkeleton$1 a;
        RenderSkeleton$1 renderSkeleton$1 = a;
        renderSkeleton$1.field_177186_d = new ModelSkeleton(0.5f, true);
        RenderSkeleton$1 renderSkeleton$12 = a;
        renderSkeleton$1.field_177189_c = new ModelSkeleton(1.0f, true);
    }
}

