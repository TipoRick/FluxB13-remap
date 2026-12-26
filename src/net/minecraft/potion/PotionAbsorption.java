/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class PotionAbsorption
extends Potion {
    /*
     * WARNING - void declaration
     */
    @Override
    public void removeAttributesModifiersFromEntity(EntityLivingBase entityLivingBase, BaseAttributeMap baseAttributeMap, int n) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        v0.heal(v0.getSoundVolume() + (float)(4 * (a2 + true)));
        super.removeAttributesModifiersFromEntity((EntityLivingBase)v0, (BaseAttributeMap)a, (int)a2);
    }

    public PotionAbsorption(int a, ResourceLocation a2, boolean a3, int a4) {
        super(a, a2, a3, a4);
        PotionAbsorption a5;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void applyAttributesModifiersToEntity(EntityLivingBase entityLivingBase, BaseAttributeMap baseAttributeMap, int n) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        v0.heal(v0.getSoundVolume() - (float)(4 * (a2 + true)));
        super.applyAttributesModifiersToEntity((EntityLivingBase)v0, (BaseAttributeMap)a, (int)a2);
    }
}

