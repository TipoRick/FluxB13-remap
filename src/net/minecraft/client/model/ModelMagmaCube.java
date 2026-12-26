/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMagmaCube;

public class ModelMagmaCube
extends ModelBase {
    public ModelRenderer core;
    public ModelRenderer[] segments = new ModelRenderer[8];

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelMagmaCube a5;
        int a6;
        float f;
        EntityMagmaCube a7 = (EntityMagmaCube)a;
        float a8 = a7.squishAmount + (a7.prevSquishFactor - a7.squishAmount) * a4;
        if (f < 0.0f) {
            a8 = 0.0f;
        }
        int n = a6 = 0;
        while (n < a5.segments.length) {
            ModelRenderer modelRenderer = a5.segments[a6];
            float f2 = (float)(-(4 - a6)) * a8;
            modelRenderer.rotateAngleX = f2 * 1.7f;
            n = ++a6;
        }
    }

    public ModelMagmaCube() {
        int a;
        ModelMagmaCube a2;
        int n = a = 0;
        while (n < a2.segments.length) {
            ModelMagmaCube modelMagmaCube;
            int a3 = 0;
            int a4 = a;
            if (a == 2) {
                a3 = 24;
                a4 = 10;
                modelMagmaCube = a2;
            } else {
                if (a == 3) {
                    a3 = 24;
                    a4 = 19;
                }
                modelMagmaCube = a2;
            }
            modelMagmaCube.segments[a] = new ModelRenderer(a2, a3, a4);
            a2.segments[a].addBox(-4.0f, 16 + ++a, -4.0f, 8, 1, 8);
            n = a;
        }
        a2.core = new ModelRenderer(a2, 0, 16);
        a2.core.addBox(-2.0f, 18.0f, -2.0f, 4, 4, 4);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        ModelMagmaCube a9;
        ModelMagmaCube modelMagmaCube = a9;
        modelMagmaCube.setRotationAngles((float)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (Entity)a2);
        modelMagmaCube.core.render((float)a3);
        int n = a = 0;
        while (n < a9.segments.length) {
            a9.segments[a++].render((float)a3);
            n = a;
        }
    }
}

