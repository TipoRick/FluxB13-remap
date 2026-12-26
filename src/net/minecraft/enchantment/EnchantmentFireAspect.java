/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentFireAspect
extends Enchantment {
    @Override
    public int getMaxLevel() {
        return 2;
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentFireAspect a2;
        return super.getMinEnchantability(a) + 50;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentFireAspect(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentFireAspect a4;
        EnchantmentFireAspect enchantmentFireAspect = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.BOW);
        enchantmentFireAspect.setName("fire");
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 10 + 20 * (a - 1);
    }
}

