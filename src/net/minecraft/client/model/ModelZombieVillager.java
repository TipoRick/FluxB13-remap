/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelZombieVillager
extends ModelBiped {
    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelZombieVillager a8;
        ModelZombieVillager modelZombieVillager = a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        float a9 = MathHelper.cos(modelZombieVillager.bipedLeftArm * (float)Math.PI);
        float a10 = MathHelper.cos((1.0f - (1.0f - a8.bipedLeftArm) * (1.0f - a8.bipedLeftArm)) * (float)Math.PI);
        a8.bipedLeftLeg.textureHeight = 0.0f;
        modelZombieVillager.bipedLeftArm.textureHeight = 0.0f;
        modelZombieVillager.bipedLeftLeg.offsetZ = -(0.1f - a9 * 0.6f);
        modelZombieVillager.bipedLeftArm.offsetZ = 0.1f - a9 * 0.6f;
        modelZombieVillager.bipedLeftLeg.offsetY = -1.5707964f;
        modelZombieVillager.bipedLeftArm.offsetY = -1.5707964f;
        modelZombieVillager.bipedLeftLeg.offsetY -= a9 * 1.2f - a10 * 0.4f;
        modelZombieVillager.bipedLeftArm.offsetY -= a9 * 1.2f - a10 * 0.4f;
        modelZombieVillager.bipedLeftLeg.textureHeight += MathHelper.sqrt_float(a3 * 0.09f) * 0.05f + 0.05f;
        modelZombieVillager.bipedLeftArm.textureHeight -= MathHelper.sqrt_float(a3 * 0.09f) * 0.05f + 0.05f;
        modelZombieVillager.bipedLeftLeg.offsetY += MathHelper.cos(a3 * 0.067f) * 0.05f;
        modelZombieVillager.bipedLeftArm.offsetY -= MathHelper.cos(a3 * 0.067f) * 0.05f;
    }

    public ModelZombieVillager(float a, float a2, boolean a3) {
        super(a, 0.0f, 64, a3 ? 32 : 64);
        ModelZombieVillager a4;
        if (a3) {
            a4.bipedHeadwear = new ModelRenderer(a4, 0, 0);
            a4.bipedHeadwear.method1829(-4.0f, -10.0f, -4.0f, 8, 8, 8, a);
            a4.bipedHeadwear.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
            return;
        }
        ModelZombieVillager modelZombieVillager = a4;
        a4.bipedHeadwear = new ModelRenderer(a4);
        modelZombieVillager.bipedHeadwear.setRotationPoint(0.0f, 0.0f + a2, 0.0f);
        modelZombieVillager.bipedHeadwear.setTextureSize(0, 32).method1829(-4.0f, -10.0f, -4.0f, 8, 10, 8, a);
        modelZombieVillager.bipedHeadwear.setTextureSize(24, 32).method1829(-1.0f, -3.0f, -6.0f, 2, 4, 2, a);
    }

    public ModelZombieVillager() {
        a(0.0f, 0.0f, false);
        ModelZombieVillager a;
    }
}

