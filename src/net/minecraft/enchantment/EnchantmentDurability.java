/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDurability
extends Enchantment {
    @Override
    public boolean canApply(ItemStack a) {
        EnchantmentDurability a2;
        if (a.isItemStackDamageable()) {
            return true;
        }
        return super.canApply(a);
    }

    public static boolean negateDamage(ItemStack a, int a2, Random a3) {
        if (a.getItem() instanceof ItemArmor && a3.nextFloat() < 0.6f) {
            return false;
        }
        if (a3.nextInt(a2 + 1) > 0) {
            return true;
        }
        return false;
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentDurability a2;
        return super.getMinEnchantability(a) + 50;
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 5 + (a - 1) * 8;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentDurability(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentDurability a4;
        EnchantmentDurability enchantmentDurability = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.ARMOR_HEAD);
        enchantmentDurability.setName("durability");
    }
}

