/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDigging
extends Enchantment {
    @Override
    public int getMinEnchantability(int a) {
        EnchantmentDigging a2;
        return super.getMinEnchantability(a) + 50;
    }

    @Override
    public boolean canApply(ItemStack a) {
        EnchantmentDigging a2;
        if (a.getItem() == Items.shears) {
            return true;
        }
        return super.canApply(a);
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public int getMaxEnchantability(int n) {
        void a;
        return 1 + 10 * (a - 1);
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentDigging(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentDigging a4;
        EnchantmentDigging enchantmentDigging = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.BREAKABLE);
        enchantmentDigging.setName("digging");
    }
}

