/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelZombie
extends ModelBiped {
    public ModelZombie(float a, boolean a2) {
        super(a, 0.0f, 64, a2 ? 32 : 64);
        ModelZombie a3;
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelZombie a8;
        ModelZombie modelZombie = a8;
        super.setRotationAngles(a, a2, a3, a4, a5, a6, a7);
        float a9 = MathHelper.cos(modelZombie.bipedLeftArm * (float)Math.PI);
        float a10 = MathHelper.cos((1.0f - (1.0f - a8.bipedLeftArm) * (1.0f - a8.bipedLeftArm)) * (float)Math.PI);
        a8.bipedLeftLeg.textureHeight = 0.0f;
        modelZombie.bipedLeftArm.textureHeight = 0.0f;
        modelZombie.bipedLeftLeg.offsetZ = -(0.1f - a9 * 0.6f);
        modelZombie.bipedLeftArm.offsetZ = 0.1f - a9 * 0.6f;
        modelZombie.bipedLeftLeg.offsetY = -1.5707964f;
        modelZombie.bipedLeftArm.offsetY = -1.5707964f;
        modelZombie.bipedLeftLeg.offsetY -= a9 * 1.2f - a10 * 0.4f;
        modelZombie.bipedLeftArm.offsetY -= a9 * 1.2f - a10 * 0.4f;
        modelZombie.bipedLeftLeg.textureHeight += MathHelper.sqrt_float(a3 * 0.09f) * 0.05f + 0.05f;
        modelZombie.bipedLeftArm.textureHeight -= MathHelper.sqrt_float(a3 * 0.09f) * 0.05f + 0.05f;
        modelZombie.bipedLeftLeg.offsetY += MathHelper.cos(a3 * 0.067f) * 0.05f;
        modelZombie.bipedLeftArm.offsetY -= MathHelper.cos(a3 * 0.067f) * 0.05f;
    }

    public ModelZombie() {
        a(0.0f, false);
        ModelZombie a;
    }

    public ModelZombie(float a, float a2, int a3, int a4) {
        super(a, a2, a3, a4);
        ModelZombie a5;
    }
}

