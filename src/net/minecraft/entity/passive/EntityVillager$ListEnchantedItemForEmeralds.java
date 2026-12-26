/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.passive.EntityVillager$ITradeList;
import net.minecraft.entity.passive.EntityVillager$PriceInfo;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class EntityVillager$ListEnchantedItemForEmeralds
implements EntityVillager$ITradeList {
    public ItemStack field_179407_a;
    public EntityVillager$PriceInfo field_179406_b;

    /*
     * WARNING - void declaration
     */
    public EntityVillager$ListEnchantedItemForEmeralds(Item item, EntityVillager$PriceInfo entityVillager$PriceInfo) {
        void a;
        ItemStack itemStack;
        EntityVillager$ListEnchantedItemForEmeralds a2;
        EntityVillager$ListEnchantedItemForEmeralds entityVillager$ListEnchantedItemForEmeralds = a2;
        itemStack.setItem((Item)a);
        a2.field_179407_a = itemStack;
        a2.field_179406_b = entityVillager$PriceInfo;
    }

    @Override
    public void modifyMerchantRecipeList(MerchantRecipeList a, Random a2) {
        EntityVillager$ListEnchantedItemForEmeralds a3;
        int a4 = 1;
        if (a3.field_179406_b != null) {
            a4 = a3.field_179406_b.getPrice(a2);
        }
        ItemStack a5 = new ItemStack(Items.iron_sword, a4, 0);
        ItemStack itemStack = new ItemStack(a3.field_179407_a.getItem(), 1, a3.field_179407_a.getMetadata());
        Random random = a2;
        ItemStack a6 = EnchantmentHelper.addRandomEnchantment(random, itemStack, 5 + random.nextInt(15));
        a.add(new MerchantRecipe(a5, a6));
    }
}

