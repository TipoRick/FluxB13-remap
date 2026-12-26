/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentKnockback
extends Enchantment {
    @Override
    public int getMinEnchantability(int a) {
        EnchantmentKnockback a2;
        return super.getMinEnchantability(a) + 50;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentKnockback(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentKnockback a4;
        EnchantmentKnockback enchantmentKnockback = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.BOW);
        enchantmentKnockback.setName("knockback");
    }

    @Override
    public int getMaxLevel() {
        return 2;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 5 + 20 * (a - 1);
    }
}

