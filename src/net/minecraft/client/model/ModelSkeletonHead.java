/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSkeletonHead
extends ModelBase {
    public ModelRenderer skeletonHead;

    public ModelSkeletonHead() {
        a(0, 0, 32, 32);
        ModelSkeletonHead a;
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSkeletonHead a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        a8.skeletonHead.offsetZ = a4 / 57.295776f;
        a8.skeletonHead.offsetY = a5 / 57.295776f;
    }

    public ModelSkeletonHead(int a, int a2, int a3, int a4) {
        ModelSkeletonHead a5;
        ModelSkeletonHead modelSkeletonHead = a5;
        modelSkeletonHead.textureWidth = a3;
        modelSkeletonHead.textureHeight = a4;
        a5.skeletonHead = new ModelRenderer(a5, a, a2);
        a5.skeletonHead.method1829(-3.0f, -6.0f, -3.0f, 6, 8, 6, 0.0f);
        a5.skeletonHead.setRotationPoint(0.0f, 0.0f, 0.0f);
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelSkeletonHead a8;
        ModelSkeletonHead modelSkeletonHead = a8;
        modelSkeletonHead.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelSkeletonHead.skeletonHead.render(a7);
    }
}

