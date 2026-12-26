/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowKnockback
extends Enchantment {
    @Override
    public int getMaxLevel() {
        return 2;
    }

    @Override
    public int getMinEnchantability(int a) {
        return 12 + (a - 1) * 20;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentArrowKnockback(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentArrowKnockback a4;
        EnchantmentArrowKnockback enchantmentArrowKnockback = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.WEAPON);
        enchantmentArrowKnockback.setName("arrowKnockback");
    }

    @Override
    public int getMaxEnchantability(int a) {
        EnchantmentArrowKnockback a2;
        return a2.getMinEnchantability(a) + 25;
    }
}

