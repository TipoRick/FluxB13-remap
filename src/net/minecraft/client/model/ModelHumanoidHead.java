/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelLeashKnot;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelHumanoidHead
extends ModelLeashKnot {
    private final ModelRenderer head;

    public ModelHumanoidHead() {
        ModelHumanoidHead a;
        ModelHumanoidHead modelHumanoidHead = a;
        super(0, 0, 64, 64);
        modelHumanoidHead.head = new ModelRenderer(a, 32, 0);
        a.head.method1829(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.25f);
        modelHumanoidHead.head.setRotationPoint(0.0f, 0.0f, 0.0f);
    }

    @Override
    public void setRotationAngles(float f, float f2, float f3, float f4, float f5, float f6, Entity entity) {
        ModelHumanoidHead a;
        super.setRotationAngles(f, f2, f3, f4, f5, f6, entity);
        this.head.offsetZ = a.field_110723_a.offsetZ;
        a.head.offsetY = a.field_110723_a.offsetY;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelHumanoidHead a8;
        ModelHumanoidHead modelHumanoidHead = a8;
        super.render(a, a2, a3, a4, a5, a6, a7);
        modelHumanoidHead.head.render(a7);
    }
}

