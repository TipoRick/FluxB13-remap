/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentOxygen
extends Enchantment {
    /*
     * WARNING - void declaration
     */
    public EnchantmentOxygen(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentOxygen a4;
        EnchantmentOxygen enchantmentOxygen = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.DIGGER);
        enchantmentOxygen.setName("oxygen");
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentOxygen a2;
        return a2.getMaxEnchantability(a) + 30;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 10 * a;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }
}

