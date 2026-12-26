/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class PotionHealthBoost
extends Potion {
    public PotionHealthBoost(int a, ResourceLocation a2, boolean a3, int a4) {
        super(a, a2, a3, a4);
        PotionHealthBoost a5;
    }

    @Override
    public void removeAttributesModifiersFromEntity(EntityLivingBase a, BaseAttributeMap a2, int a3) {
        PotionHealthBoost a4;
        EntityLivingBase entityLivingBase = a;
        super.applyAttributesModifiersToEntity(entityLivingBase, a2, a3);
        if (entityLivingBase.getSoundPitch() > a.getAIMoveSpeed()) {
            EntityLivingBase entityLivingBase2 = a;
            entityLivingBase2.setAbsorptionAmount(entityLivingBase2.getAIMoveSpeed());
        }
    }
}

