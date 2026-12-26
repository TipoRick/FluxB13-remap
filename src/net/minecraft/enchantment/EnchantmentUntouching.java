/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentUntouching
extends Enchantment {
    @Override
    public boolean canApply(ItemStack a) {
        EnchantmentUntouching a2;
        if (a.getItem() == Items.shears) {
            return true;
        }
        return super.canApply(a);
    }

    @Override
    public int getMinEnchantability(int a) {
        return 15;
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentUntouching(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentUntouching a4;
        EnchantmentUntouching enchantmentUntouching = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.BREAKABLE);
        enchantmentUntouching.setName("untouching");
    }

    @Override
    public int getMaxEnchantability(int a) {
        EnchantmentUntouching a2;
        return super.getMinEnchantability(a) + 50;
    }

    @Override
    public boolean canApplyTogether(Enchantment a) {
        EnchantmentUntouching a2;
        if (super.canApplyTogether(a) && a.effectId != EnchantmentUntouching.fireProtection.effectId) {
            return true;
        }
        return false;
    }
}

