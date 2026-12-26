/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentWaterWorker
extends Enchantment {
    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    public int getMinEnchantability(int a) {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentWaterWorker(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentWaterWorker a4;
        EnchantmentWaterWorker enchantmentWaterWorker = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.DIGGER);
        enchantmentWaterWorker.setName("waterWorker");
    }

    @Override
    public int getMaxEnchantability(int a) {
        EnchantmentWaterWorker a2;
        return a2.getMinEnchantability(a) + 40;
    }
}

