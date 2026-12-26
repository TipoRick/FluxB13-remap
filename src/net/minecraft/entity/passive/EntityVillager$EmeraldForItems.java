/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.entity.passive.EntityVillager$ITradeList;
import net.minecraft.entity.passive.EntityVillager$PriceInfo;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class EntityVillager$EmeraldForItems
implements EntityVillager$ITradeList {
    public EntityVillager$PriceInfo price;
    public Item sellItem;

    @Override
    public void modifyMerchantRecipeList(MerchantRecipeList a, Random a2) {
        EntityVillager$EmeraldForItems a3;
        int a4 = 1;
        if (a3.price != null) {
            a4 = a3.price.getPrice(a2);
        }
        a.add(new MerchantRecipe(new ItemStack(a3.sellItem, a4, 0), Items.iron_sword));
    }

    /*
     * WARNING - void declaration
     */
    public EntityVillager$EmeraldForItems(Item item, EntityVillager$PriceInfo entityVillager$PriceInfo) {
        void a;
        EntityVillager$EmeraldForItems a2;
        EntityVillager$EmeraldForItems entityVillager$EmeraldForItems = a2;
        entityVillager$EmeraldForItems.sellItem = a;
        entityVillager$EmeraldForItems.price = entityVillager$PriceInfo;
    }
}

