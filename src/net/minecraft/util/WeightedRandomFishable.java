/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Random;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandom$Item;

public class WeightedRandomFishable
extends WeightedRandom$Item {
    private float maxDamagePercent;
    private boolean enchantable;
    private final ItemStack returnStack;

    public WeightedRandomFishable setEnchantable() {
        WeightedRandomFishable a;
        a.enchantable = true;
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public WeightedRandomFishable(ItemStack itemStack, int n) {
        super((int)a);
        void a;
        WeightedRandomFishable a2;
        a2.returnStack = itemStack;
    }

    public WeightedRandomFishable setMaxDamagePercent(float a) {
        WeightedRandomFishable a2;
        a2.maxDamagePercent = a;
        return a2;
    }

    public ItemStack getItemStack(Random a) {
        WeightedRandomFishable a2;
        WeightedRandomFishable weightedRandomFishable = a2;
        ItemStack a3 = weightedRandomFishable.returnStack.copy();
        if (weightedRandomFishable.maxDamagePercent > 0.0f) {
            WeightedRandomFishable weightedRandomFishable2 = a2;
            int a4 = (int)(weightedRandomFishable2.maxDamagePercent * (float)weightedRandomFishable2.returnStack.getItemDamage());
            Random random = a;
            int a5 = a3.getItemDamage() - random.nextInt(random.nextInt(a4) + 1);
            if (a5 > a4) {
                a5 = a4;
            }
            if (a5 < 1) {
                a5 = 1;
            }
            a3.setItemDamage(a5);
        }
        if (a2.enchantable) {
            EnchantmentHelper.addRandomEnchantment(a, a3, 30);
        }
        return a3;
    }
}

