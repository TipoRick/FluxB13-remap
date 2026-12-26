/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySheep;

public class ModelSheep2
extends ModelQuadruped {
    private float headRotationAngleX;

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSheep2 a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        a8.leg3.offsetY = a8.headRotationAngleX;
    }

    public ModelSheep2() {
        ModelSheep2 a;
        ModelSheep2 modelSheep2 = a;
        super(12, 0.0f);
        modelSheep2.leg3 = new ModelRenderer(a, 0, 0);
        a.leg3.method1829(-3.0f, -4.0f, -6.0f, 6, 6, 8, 0.0f);
        modelSheep2.leg3.setRotationPoint(0.0f, 6.0f, -8.0f);
        ModelSheep2 modelSheep22 = a;
        modelSheep2.head = new ModelRenderer(a, 28, 8);
        modelSheep2.head.method1829(-4.0f, -10.0f, -7.0f, 8, 16, 6, 0.0f);
        modelSheep2.head.setRotationPoint(0.0f, 5.0f, 2.0f);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelSheep2 a5;
        super.setLivingAnimations(a, a2, a3, a4);
        a5.leg3.rotateAngleX = 6.0f + ((EntitySheep)a).getHeadRotationPointY(a4) * 9.0f;
        a5.headRotationAngleX = ((EntitySheep)a).getHeadRotationAngleX(a4);
    }
}

