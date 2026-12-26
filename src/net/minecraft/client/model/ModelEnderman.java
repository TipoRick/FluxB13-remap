/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelEnderman
extends ModelBiped {
    public boolean isCarrying;
    public boolean isAttacking;

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelEnderman a8;
        ModelEnderman modelEnderman = a8;
        ModelEnderman modelEnderman2 = a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        modelEnderman2.bipedHeadwear.compiled = true;
        float a9 = -14.0f;
        modelEnderman.bipedHead.offsetY = 0.0f;
        modelEnderman2.bipedHead.rotateAngleX = a9;
        modelEnderman.bipedHead.rotationPointZ = -0.0f;
        modelEnderman.isCarrying.offsetY -= 0.0f;
        modelEnderman.bipedRightArm.offsetY -= 0.0f;
        modelEnderman.isAttacking.offsetY = (float)((double)a8.isAttacking.offsetY * 0.5);
        modelEnderman.bipedLeftArm.offsetY = (float)((double)a8.bipedLeftArm.offsetY * 0.5);
        modelEnderman.isCarrying.offsetY = (float)((double)a8.isCarrying.offsetY * 0.5);
        modelEnderman.bipedRightArm.offsetY = (float)((double)a8.bipedRightArm.offsetY * 0.5);
        float a10 = 0.4f;
        if (modelEnderman.isAttacking.offsetY > a10) {
            a8.isAttacking.offsetY = a10;
        }
        if (a8.bipedLeftArm.offsetY > a10) {
            a8.bipedLeftArm.offsetY = a10;
        }
        if (a8.isAttacking.offsetY < -a10) {
            a8.isAttacking.offsetY = -a10;
        }
        if (a8.bipedLeftArm.offsetY < -a10) {
            a8.bipedLeftArm.offsetY = -a10;
        }
        if (a8.isCarrying.offsetY > a10) {
            a8.isCarrying.offsetY = a10;
        }
        if (a8.bipedRightArm.offsetY > a10) {
            a8.bipedRightArm.offsetY = a10;
        }
        if (a8.isCarrying.offsetY < -a10) {
            a8.isCarrying.offsetY = -a10;
        }
        if (a8.bipedRightArm.offsetY < -a10) {
            a8.bipedRightArm.offsetY = -a10;
        }
        if (a8.isAttacking) {
            ModelEnderman modelEnderman3 = a8;
            modelEnderman3.isAttacking.offsetY = -0.5f;
            modelEnderman3.bipedLeftArm.offsetY = -0.5f;
            modelEnderman3.isAttacking.textureHeight = 0.05f;
            modelEnderman3.bipedLeftArm.textureHeight = -0.05f;
        }
        a8.isAttacking.rotationPointZ = 0.0f;
        a8.bipedLeftArm.rotationPointZ = 0.0f;
        a8.isCarrying.rotationPointZ = 0.0f;
        a8.bipedRightArm.rotationPointZ = 0.0f;
        a8.isCarrying.rotateAngleX = 9.0f + a9;
        a8.bipedRightArm.rotateAngleX = 9.0f + a9;
        a8.bipedHeadwear.rotationPointZ = -0.0f;
        a8.bipedHeadwear.rotateAngleX = a9 + 1.0f;
        a8.bipedBody.rotationPointY = a8.bipedHeadwear.rotationPointY;
        a8.bipedBody.rotateAngleX = a8.bipedHeadwear.rotateAngleX;
        a8.bipedBody.rotationPointZ = a8.bipedHeadwear.rotationPointZ;
        a8.bipedBody.offsetY = a8.bipedHeadwear.offsetY;
        a8.bipedBody.offsetZ = a8.bipedHeadwear.offsetZ;
        a8.bipedBody.textureHeight = a8.bipedHeadwear.textureHeight;
        if (a8.isCarrying) {
            float a11 = 1.0f;
            a8.bipedHeadwear.rotateAngleX -= a11 * 5.0f;
        }
    }

    public ModelEnderman(float a) {
        ModelEnderman a2;
        ModelEnderman modelEnderman = a2;
        ModelEnderman modelEnderman2 = a2;
        super(0.0f, -14.0f, 64, 32);
        float a3 = -14.0f;
        ModelEnderman modelEnderman3 = a2;
        modelEnderman.bipedBody = new ModelRenderer(a2, 0, 16);
        modelEnderman2.bipedBody.method1829(-4.0f, -8.0f, -4.0f, 8, 8, 8, a - 0.5f);
        modelEnderman.bipedBody.setRotationPoint(0.0f, 0.0f + a3, 0.0f);
        ModelEnderman modelEnderman4 = a2;
        modelEnderman.bipedHead = new ModelRenderer(a2, 32, 16);
        modelEnderman.bipedHead.method1829(-4.0f, 0.0f, -2.0f, 8, 12, 4, a);
        modelEnderman.bipedHead.setRotationPoint(0.0f, 0.0f + a3, 0.0f);
        ModelEnderman modelEnderman5 = a2;
        modelEnderman.isAttacking = new ModelRenderer(a2, 56, 0);
        modelEnderman.isAttacking.method1829(-1.0f, -2.0f, -1.0f, 2, 30, 2, a);
        modelEnderman.isAttacking.setRotationPoint(-3.0f, 2.0f + a3, 0.0f);
        ModelEnderman modelEnderman6 = a2;
        modelEnderman.bipedLeftArm = new ModelRenderer(a2, 56, 0);
        modelEnderman.bipedLeftArm.isHidden = true;
        modelEnderman.bipedLeftArm.method1829(-1.0f, -2.0f, -1.0f, 2, 30, 2, a);
        modelEnderman.bipedLeftArm.setRotationPoint(5.0f, 2.0f + a3, 0.0f);
        ModelEnderman modelEnderman7 = a2;
        modelEnderman.isCarrying = new ModelRenderer(a2, 56, 0);
        modelEnderman.isCarrying.method1829(-1.0f, 0.0f, -1.0f, 2, 30, 2, a);
        modelEnderman.isCarrying.setRotationPoint(-2.0f, 12.0f + a3, 0.0f);
        ModelEnderman modelEnderman8 = a2;
        modelEnderman.bipedRightArm = new ModelRenderer(a2, 56, 0);
        modelEnderman.bipedRightArm.isHidden = true;
        modelEnderman.bipedRightArm.method1829(-1.0f, 0.0f, -1.0f, 2, 30, 2, a);
        modelEnderman.bipedRightArm.setRotationPoint(2.0f, 12.0f + a3, 0.0f);
    }
}

