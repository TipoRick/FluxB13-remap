/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentWaterWalker
extends Enchantment {
    @Override
    public int getMinEnchantability(int a) {
        EnchantmentWaterWalker a2;
        return a2.getMaxEnchantability(a) + 15;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentWaterWalker(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentWaterWalker a4;
        EnchantmentWaterWalker enchantmentWaterWalker = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.ARMOR_TORSO);
        enchantmentWaterWalker.setName("waterWalker");
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return a * 10;
    }
}

