/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;

public class ModelIronGolem
extends ModelBase {
    public ModelRenderer ironGolemHead;
    public ModelRenderer ironGolemBody;
    public ModelRenderer ironGolemRightArm;
    public ModelRenderer ironGolemLeftArm;
    public ModelRenderer ironGolemLeftLeg;
    public ModelRenderer ironGolemRightLeg;

    @Override
    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
        ModelIronGolem a5;
        EntityIronGolem a6 = (EntityIronGolem)a;
        int a7 = a6.getAttackTimer();
        if (a7 > 0) {
            ModelIronGolem modelIronGolem = a5;
            modelIronGolem.ironGolemBody.offsetY = -2.0f + 1.5f * a5.func_78172_a((float)a7 - a4, 10.0f);
            modelIronGolem.ironGolemLeftArm.offsetY = -2.0f + 1.5f * a5.func_78172_a((float)a7 - a4, 10.0f);
            return;
        }
        int a8 = a6.getHoldRoseTick();
        if (a8 > 0) {
            ModelIronGolem modelIronGolem = a5;
            modelIronGolem.ironGolemBody.offsetY = -0.8f + 0.025f * a5.func_78172_a(a8, 70.0f);
            modelIronGolem.ironGolemLeftArm.offsetY = 0.0f;
            return;
        }
        ModelIronGolem modelIronGolem = a5;
        modelIronGolem.ironGolemBody.offsetY = (-0.2f + 1.5f * a5.func_78172_a(a2, 13.0f)) * a3;
        modelIronGolem.ironGolemLeftArm.offsetY = (-0.2f - 1.5f * a5.func_78172_a(a2, 13.0f)) * a3;
    }

    public ModelIronGolem(float a) {
        a2(a, -7.0f);
        ModelIronGolem a2;
    }

    public ModelIronGolem(float a, float a2) {
        ModelIronGolem a3;
        ModelIronGolem modelIronGolem = a3;
        ModelIronGolem modelIronGolem2 = a3;
        int a4 = 128;
        int a5 = 128;
        ModelIronGolem modelIronGolem3 = a3;
        modelIronGolem.ironGolemHead = new ModelRenderer(a3).setTextureOffset(a4, a5);
        modelIronGolem2.ironGolemHead.setRotationPoint(0.0f, 0.0f + a2, -2.0f);
        modelIronGolem.ironGolemHead.setTextureSize(0, 0).method1829(-4.0f, -12.0f, -5.5f, 8, 10, 8, a);
        modelIronGolem.ironGolemHead.setTextureSize(24, 0).method1829(-1.0f, -5.0f, -7.5f, 2, 4, 2, a);
        ModelIronGolem modelIronGolem4 = a3;
        modelIronGolem.ironGolemRightArm = new ModelRenderer(a3).setTextureOffset(a4, a5);
        modelIronGolem.ironGolemRightArm.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
        modelIronGolem.ironGolemRightArm.setTextureSize(0, 40).method1829(-9.0f, -2.0f, -6.0f, 18, 12, 11, a);
        modelIronGolem.ironGolemRightArm.setTextureSize(0, 70).method1829(-4.5f, 10.0f, -3.0f, 9, 5, 6, a + 0.5f);
        ModelIronGolem modelIronGolem5 = a3;
        modelIronGolem.ironGolemBody = new ModelRenderer(a3).setTextureOffset(a4, a5);
        modelIronGolem.ironGolemBody.setRotationPoint(0.0f, -7.0f, 0.0f);
        modelIronGolem.ironGolemBody.setTextureSize(60, 21).method1829(-13.0f, -2.5f, -3.0f, 4, 30, 6, a);
        ModelIronGolem modelIronGolem6 = a3;
        modelIronGolem.ironGolemLeftArm = new ModelRenderer(a3).setTextureOffset(a4, a5);
        modelIronGolem.ironGolemLeftArm.setRotationPoint(0.0f, -7.0f, 0.0f);
        modelIronGolem.ironGolemLeftArm.setTextureSize(60, 58).method1829(9.0f, -2.5f, -3.0f, 4, 30, 6, a);
        ModelIronGolem modelIronGolem7 = a3;
        modelIronGolem.ironGolemRightLeg = new ModelRenderer(a3, 0, 22).setTextureOffset(a4, a5);
        modelIronGolem.ironGolemRightLeg.setRotationPoint(-4.0f, 18.0f + a2, 0.0f);
        modelIronGolem.ironGolemRightLeg.setTextureSize(37, 0).method1829(-3.5f, -3.0f, -3.0f, 6, 16, 5, a);
        ModelIronGolem modelIronGolem8 = a3;
        modelIronGolem.ironGolemLeftLeg = new ModelRenderer(a3, 0, 22).setTextureOffset(a4, a5);
        modelIronGolem.ironGolemLeftLeg.isHidden = true;
        modelIronGolem.ironGolemLeftLeg.setTextureSize(60, 0).setRotationPoint(5.0f, 18.0f + a2, 0.0f);
        modelIronGolem.ironGolemLeftLeg.method1829(-3.5f, -3.0f, -3.0f, 6, 16, 5, a);
    }

    @Override
    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
        ModelIronGolem a8;
        ModelIronGolem modelIronGolem = a8;
        modelIronGolem.setRotationAngles(a2, a3, a4, a5, a6, a7, a);
        modelIronGolem.ironGolemHead.render(a7);
        modelIronGolem.ironGolemRightArm.render(a7);
        modelIronGolem.ironGolemRightLeg.render(a7);
        modelIronGolem.ironGolemLeftLeg.render(a7);
        modelIronGolem.ironGolemBody.render(a7);
        modelIronGolem.ironGolemLeftArm.render(a7);
    }

    private float func_78172_a(float a, float a2) {
        return (Math.abs(a % a2 - a2 * 0.5f) - a2 * 0.25f) / (a2 * 0.25f);
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelIronGolem a8;
        ModelIronGolem modelIronGolem = a8;
        modelIronGolem.ironGolemHead.offsetZ = a4 / 57.295776f;
        modelIronGolem.ironGolemHead.offsetY = a5 / 57.295776f;
        modelIronGolem.ironGolemRightLeg.offsetY = -1.5f * a8.func_78172_a(a, 13.0f) * a2;
        modelIronGolem.ironGolemLeftLeg.offsetY = 1.5f * a8.func_78172_a(a, 13.0f) * a2;
        modelIronGolem.ironGolemRightLeg.offsetZ = 0.0f;
        modelIronGolem.ironGolemLeftLeg.offsetZ = 0.0f;
    }

    public ModelIronGolem() {
        a(0.0f);
        ModelIronGolem a;
    }
}

