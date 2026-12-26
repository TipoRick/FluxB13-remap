/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowDamage
extends Enchantment {
    /*
     * WARNING - void declaration
     */
    public EnchantmentArrowDamage(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentArrowDamage a4;
        EnchantmentArrowDamage enchantmentArrowDamage = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.WEAPON);
        enchantmentArrowDamage.setName("arrowDamage");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public int getMinEnchantability(int n) {
        void a;
        return 1 + (a - 1) * 10;
    }

    @Override
    public int getMaxEnchantability(int a) {
        EnchantmentArrowDamage a2;
        return a2.getMinEnchantability(a) + 15;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }
}

