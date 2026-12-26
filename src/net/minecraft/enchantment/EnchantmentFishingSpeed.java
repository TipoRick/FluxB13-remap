/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentFishingSpeed
extends Enchantment {
    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentFishingSpeed a2;
        return super.getMinEnchantability(a) + 50;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentFishingSpeed(int n, ResourceLocation resourceLocation, int n2, EnumEnchantmentType enumEnchantmentType) {
        void a;
        void a2;
        void a3;
        void a4;
        EnchantmentFishingSpeed a5;
        EnchantmentFishingSpeed enchantmentFishingSpeed = a5;
        super((int)a4, (ResourceLocation)a3, (int)a2, (EnumEnchantmentType)a);
        enchantmentFishingSpeed.setName("fishingSpeed");
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 15 + (a - 1) * 9;
    }
}

