/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;

public class EnchantmentThorns
extends Enchantment {
    public static int func_92095_b(int a, Random a2) {
        if (a > 10) {
            return a - 10;
        }
        return 1 + a2.nextInt(4);
    }

    @Override
    public boolean canApply(ItemStack a) {
        EnchantmentThorns a2;
        if (a.getItem() instanceof ItemArmor) {
            return true;
        }
        return super.canApply(a);
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentThorns a2;
        return super.getMinEnchantability(a) + 50;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentThorns(int n, ResourceLocation resourceLocation, int n2) {
        void a;
        void a2;
        void a3;
        EnchantmentThorns a4;
        EnchantmentThorns enchantmentThorns = a4;
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.ARMOR_LEGS);
        enchantmentThorns.setName("thorns");
    }

    @Override
    public void onUserHurt(EntityLivingBase a, Entity a2, int a3) {
        Random a4 = a.getRNG();
        ItemStack a5 = EnchantmentHelper.getEnchantedItem(Enchantment.depthStrider, a);
        if (EnchantmentThorns.func_92094_a(a3, a4)) {
            if (a2 != null) {
                a2.attackEntityFrom(DamageSource.causeThornsDamage(a), EnchantmentThorns.func_92095_b(a3, a4));
                a2.playSound("damage.thorns", 0.5f, 1.0f);
            }
            if (a5 != null) {
                a5.damageItem(3, a);
                return;
            }
        } else if (a5 != null) {
            a5.damageItem(1, a);
        }
    }

    @Override
    public int getMaxEnchantability(int a) {
        return 10 + 20 * (a - 1);
    }

    public static boolean func_92094_a(int a, Random a2) {
        if (a <= 0) {
            return false;
        }
        if (a2.nextFloat() < 0.15f * (float)a) {
            return true;
        }
        return false;
    }
}

