/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;

public class EnchantmentLootBonus
extends Enchantment {
    @Override
    public int getMinEnchantability(int a) {
        EnchantmentLootBonus a2;
        return super.getMinEnchantability(a) + 50;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentLootBonus(int n, ResourceLocation resourceLocation, int n2, EnumEnchantmentType enumEnchantmentType) {
        super((int)a4, (ResourceLocation)a3, (int)a2, (EnumEnchantmentType)a);
        void a;
        void a2;
        void a3;
        void a4;
        EnchantmentLootBonus a5;
        if (enumEnchantmentType == EnumEnchantmentType.BREAKABLE) {
            a5.setName("lootBonusDigger");
            return;
        }
        if (a == EnumEnchantmentType.ALL) {
            a5.setName("lootBonusFishing");
            return;
        }
        a5.setName("lootBonus");
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 15 + (a - 1) * 9;
    }

    @Override
    public boolean canApplyTogether(Enchantment a) {
        EnchantmentLootBonus a2;
        if (super.canApplyTogether(a) && a.effectId != EnchantmentLootBonus.projectileProtection.effectId) {
            return true;
        }
        return false;
    }
}

