/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySheep;

public class ModelSheep1
extends ModelQuadruped {
    private float headRotationAngleX;

    public ModelSheep1() {
        ModelSheep1 a;
        ModelSheep1 modelSheep1 = a;
        ModelSheep1 modelSheep12 = a;
        ModelSheep1 modelSheep13 = a;
        super(12, 0.0f);
        modelSheep13.leg3 = new ModelRenderer(a, 0, 0);
        a.leg3.method1829(-3.0f, -4.0f, -4.0f, 6, 6, 6, 0.6f);
        modelSheep13.leg3.setRotationPoint(0.0f, 6.0f, -8.0f);
        ModelSheep1 modelSheep14 = a;
        modelSheep13.head = new ModelRenderer(a, 28, 8);
        modelSheep13.head.method1829(-4.0f, -10.0f, -7.0f, 8, 16, 6, 1.75f);
        modelSheep12.head.setRotationPoint(0.0f, 5.0f, 2.0f);
        float a2 = 0.5f;
        ModelSheep1 modelSheep15 = a;
        modelSheep1.headRotationAngleX = (float)new ModelRenderer(a, 0, 16);
        modelSheep12.headRotationAngleX.method1829(-2.0f, 0.0f, -2.0f, 4, 6, 4, a2);
        modelSheep1.headRotationAngleX.setRotationPoint(-3.0f, 12.0f, 7.0f);
        ModelSheep1 modelSheep16 = a;
        modelSheep1.leg1 = new ModelRenderer(a, 0, 16);
        modelSheep1.leg1.method1829(-2.0f, 0.0f, -2.0f, 4, 6, 4, a2);
        modelSheep1.leg1.setRotationPoint(3.0f, 12.0f, 7.0f);
        ModelSheep1 modelSheep17 = a;
        modelSheep1.body = new ModelRenderer(a, 0, 16);
        modelSheep1.body.method1829(-2.0f, 0.0f, -2.0f, 4, 6, 4, a2);
        modelSheep1.body.setRotationPoint(-3.0f, 12.0f, -5.0f);
        ModelSheep1 modelSheep18 = a;
        modelSheep1.leg2 = new ModelRenderer(a, 0, 16);
        modelSheep1.leg2.method1829(-2.0f, 0.0f, -2.0f, 4, 6, 4, a2);
        modelSheep1.leg2.setRotationPoint(3.0f, 12.0f, -5.0f);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelSheep1 a5;
        super.setLivingAnimations(a, a2, a3, a4);
        a5.leg3.rotateAngleX = 6.0f + ((EntitySheep)a).getHeadRotationPointY(a4) * 9.0f;
        a5.headRotationAngleX = ((EntitySheep)a).getHeadRotationAngleX(a4);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSheep1 a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        a8.leg3.offsetY = a8.headRotationAngleX;
    }
}

