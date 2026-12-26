/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntitySkeleton;

public class ModelSkeleton
extends ModelZombie {
    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelSkeleton a5;
        a5.aimedBow = ((EntitySkeleton)a).getSkeletonType() == 1;
        super.setLivingAnimations(a, a2, a3, a4);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSkeleton a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
    }

    /*
     * WARNING - void declaration
     */
    public ModelSkeleton(float f, boolean bl) {
        super((float)a, 0.0f, 64, 32);
        void a;
        ModelSkeleton a2;
        if (!bl) {
            ModelSkeleton modelSkeleton = a2;
            modelSkeleton.bipedLeftLeg = new ModelRenderer(a2, 40, 16);
            a2.bipedLeftLeg.method1829(-1.0f, -2.0f, -1.0f, 2, 12, 2, (float)a);
            modelSkeleton.bipedLeftLeg.setRotationPoint(-5.0f, 2.0f, 0.0f);
            ModelSkeleton modelSkeleton2 = a2;
            modelSkeleton.bipedLeftArm = new ModelRenderer(a2, 40, 16);
            modelSkeleton.bipedLeftArm.isHidden = true;
            modelSkeleton.bipedLeftArm.method1829(-1.0f, -2.0f, -1.0f, 2, 12, 2, (float)a);
            modelSkeleton.bipedLeftArm.setRotationPoint(5.0f, 2.0f, 0.0f);
            ModelSkeleton modelSkeleton3 = a2;
            modelSkeleton.bipedRightLeg = new ModelRenderer(a2, 0, 16);
            modelSkeleton.bipedRightLeg.method1829(-1.0f, 0.0f, -1.0f, 2, 12, 2, (float)a);
            modelSkeleton.bipedRightLeg.setRotationPoint(-2.0f, 12.0f, 0.0f);
            ModelSkeleton modelSkeleton4 = a2;
            modelSkeleton.bipedRightArm = new ModelRenderer(a2, 0, 16);
            modelSkeleton.bipedRightArm.isHidden = true;
            modelSkeleton.bipedRightArm.method1829(-1.0f, 0.0f, -1.0f, 2, 12, 2, (float)a);
            modelSkeleton.bipedRightArm.setRotationPoint(2.0f, 12.0f, 0.0f);
        }
    }

    public ModelSkeleton() {
        a(0.0f, false);
        ModelSkeleton a;
    }
}

