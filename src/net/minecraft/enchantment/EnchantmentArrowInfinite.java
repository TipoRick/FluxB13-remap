/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowInfinite
extends Enchantment {
    /*
     * WARNING - void declaration
     */
    public EnchantmentArrowInfinite(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentArrowInfinite a4;
        EnchantmentArrowInfinite enchantmentArrowInfinite = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.WEAPON);
        enchantmentArrowInfinite.setName("arrowInfinite");
    }

    @Override
    public int getMinEnchantability(int a) {
        return 50;
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 20;
    }
}

