/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentArrowFire
extends Enchantment {
    @Override
    public int getMinEnchantability(int a) {
        return 50;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 20;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentArrowFire(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentArrowFire a4;
        EnchantmentArrowFire enchantmentArrowFire = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.WEAPON);
        enchantmentArrowFire.setName("arrowFire");
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }
}

