/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.entity.passive.EntityVillager$ITradeList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class EntityVillager$ListEnchantedBookForEmeralds
implements EntityVillager$ITradeList {
    public EntityVillager$ListEnchantedBookForEmeralds() {
        EntityVillager$ListEnchantedBookForEmeralds a;
    }

    @Override
    public void modifyMerchantRecipeList(MerchantRecipeList a, Random a2) {
        ItemStack itemStack;
        Enchantment a3 = Enchantment.enchantmentsBookList[a2.nextInt(Enchantment.enchantmentsBookList.length)];
        int a4 = MathHelper.getRandomIntegerInRange(a2, a3.getMaxLevel(), a3.getWeight());
        ItemStack a5 = Items.enchanted_book.getEnchantedItemStack(new EnchantmentData(a3, a4));
        int a6 = 2 + a2.nextInt(5 + a4 * 10) + 3 * a4;
        if (a6 > 64) {
            a6 = 64;
        }
        itemStack.setItem(Items.iron_axe);
        a.add(new MerchantRecipe(itemStack, new ItemStack(Items.iron_sword, a6), a5));
    }
}

