/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.WeightedRandom$Item;

public class EnchantmentData
extends WeightedRandom$Item {
    public final int enchantmentLevel;
    public final Enchantment enchantmentobj;

    /*
     * WARNING - void declaration
     */
    public EnchantmentData(Enchantment enchantment, int n) {
        void a;
        EnchantmentData a2;
        EnchantmentData enchantmentData = a2;
        void v1 = a;
        super(v1.getMinLevel());
        enchantmentData.enchantmentobj = v1;
        enchantmentData.enchantmentLevel = n;
    }
}

