/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelArmorStandArmor
extends ModelBiped {
    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        if (a7 instanceof EntityArmorStand) {
            ModelArmorStandArmor a8;
            EntityArmorStand a9 = (EntityArmorStand)a7;
            ModelArmorStandArmor modelArmorStandArmor = a8;
            modelArmorStandArmor.bipedHeadwear.offsetY = (float)Math.PI / 180 * a9.getHeadRotation().getY();
            modelArmorStandArmor.bipedHeadwear.offsetZ = (float)Math.PI / 180 * a9.getHeadRotation().getZ();
            modelArmorStandArmor.bipedHeadwear.textureHeight = (float)Math.PI / 180 * a9.getHeadRotation().getX();
            modelArmorStandArmor.bipedHeadwear.setRotationPoint(0.0f, 1.0f, 0.0f);
            modelArmorStandArmor.bipedHead.offsetY = (float)Math.PI / 180 * a9.getLeftArmRotation().getY();
            modelArmorStandArmor.bipedHead.offsetZ = (float)Math.PI / 180 * a9.getLeftArmRotation().getZ();
            modelArmorStandArmor.bipedHead.textureHeight = (float)Math.PI / 180 * a9.getLeftArmRotation().getX();
            modelArmorStandArmor.bipedLeftArm.offsetY = (float)Math.PI / 180 * a9.getBodyRotation().getY();
            modelArmorStandArmor.bipedLeftArm.offsetZ = (float)Math.PI / 180 * a9.getBodyRotation().getZ();
            modelArmorStandArmor.bipedLeftArm.textureHeight = (float)Math.PI / 180 * a9.getBodyRotation().getX();
            modelArmorStandArmor.bipedLeftLeg.offsetY = (float)Math.PI / 180 * a9.getRightLegRotation().getY();
            modelArmorStandArmor.bipedLeftLeg.offsetZ = (float)Math.PI / 180 * a9.getRightLegRotation().getZ();
            modelArmorStandArmor.bipedLeftLeg.textureHeight = (float)Math.PI / 180 * a9.getRightLegRotation().getX();
            modelArmorStandArmor.bipedRightArm.offsetY = (float)Math.PI / 180 * a9.getRightArmRotation().getY();
            modelArmorStandArmor.bipedRightArm.offsetZ = (float)Math.PI / 180 * a9.getRightArmRotation().getZ();
            modelArmorStandArmor.bipedRightArm.textureHeight = (float)Math.PI / 180 * a9.getRightArmRotation().getX();
            modelArmorStandArmor.bipedRightArm.setRotationPoint(1.9f, 11.0f, 0.0f);
            modelArmorStandArmor.bipedRightLeg.offsetY = (float)Math.PI / 180 * a9.getLeftLegRotation().getY();
            modelArmorStandArmor.bipedRightLeg.offsetZ = (float)Math.PI / 180 * a9.getLeftLegRotation().getZ();
            modelArmorStandArmor.bipedRightLeg.textureHeight = (float)Math.PI / 180 * a9.getLeftLegRotation().getX();
            modelArmorStandArmor.bipedRightLeg.setRotationPoint(-1.9f, 11.0f, 0.0f);
            ModelArmorStandArmor.copyModelAngles(modelArmorStandArmor.bipedHeadwear, a8.bipedBody);
        }
    }

    public ModelArmorStandArmor(float a) {
        a2(a, 64, 32);
        ModelArmorStandArmor a2;
    }

    public ModelArmorStandArmor(float a, int a2, int a3) {
        super(a, 0.0f, a2, a3);
        ModelArmorStandArmor a4;
    }

    public ModelArmorStandArmor() {
        a(0.0f);
        ModelArmorStandArmor a;
    }
}

