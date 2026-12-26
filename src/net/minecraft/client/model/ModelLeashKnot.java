/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelLeashKnot
extends ModelBase {
    public ModelRenderer field_110723_a;

    public ModelLeashKnot(int a, int a2, int a3, int a4) {
        ModelLeashKnot a5;
        ModelLeashKnot modelLeashKnot = a5;
        modelLeashKnot.textureWidth = a3;
        modelLeashKnot.textureHeight = a4;
        a5.field_110723_a = new ModelRenderer(a5, a, a2);
        a5.field_110723_a.method1829(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f);
        a5.field_110723_a.setRotationPoint(0.0f, 0.0f, 0.0f);
    }

    public ModelLeashKnot() {
        a(0, 35, 64, 64);
        ModelLeashKnot a;
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelLeashKnot a8;
        ModelLeashKnot modelLeashKnot = a8;
        modelLeashKnot.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelLeashKnot.field_110723_a.render(a7);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelLeashKnot a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        a8.field_110723_a.offsetZ = a4 / 57.295776f;
        a8.field_110723_a.offsetY = a5 / 57.295776f;
    }
}

