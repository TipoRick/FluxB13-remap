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

public class EntityVillager$ListItemForEmeralds
implements EntityVillager$ITradeList {
    public EntityVillager$PriceInfo field_179402_b;
    public ItemStack field_179403_a;

    /*
     * WARNING - void declaration
     */
    public EntityVillager$ListItemForEmeralds(ItemStack itemStack, EntityVillager$PriceInfo entityVillager$PriceInfo) {
        void a;
        EntityVillager$ListItemForEmeralds a2;
        EntityVillager$ListItemForEmeralds entityVillager$ListItemForEmeralds = a2;
        entityVillager$ListItemForEmeralds.field_179403_a = a;
        entityVillager$ListItemForEmeralds.field_179402_b = entityVillager$PriceInfo;
    }

    @Override
    public void modifyMerchantRecipeList(MerchantRecipeList a, Random a2) {
        ItemStack a3;
        MerchantRecipeList merchantRecipeList;
        ItemStack a4;
        EntityVillager$ListItemForEmeralds a5;
        int a6 = 1;
        if (a5.field_179402_b != null) {
            a6 = a5.field_179402_b.getPrice(a2);
        }
        if (a6 < 0) {
            a4 = new ItemStack(Items.iron_sword, 1, 0);
            ItemStack itemStack = new ItemStack(a5.field_179403_a.getItem(), -a6, a5.field_179403_a.getMetadata());
            merchantRecipeList = a;
        } else {
            a4 = new ItemStack(Items.iron_sword, a6, 0);
            a3 = new ItemStack(a5.field_179403_a.getItem(), 1, a5.field_179403_a.getMetadata());
            merchantRecipeList = a;
        }
        merchantRecipeList.add(new MerchantRecipe(a4, a3));
    }

    /*
     * WARNING - void declaration
     */
    public EntityVillager$ListItemForEmeralds(Item item, EntityVillager$PriceInfo entityVillager$PriceInfo) {
        void a;
        ItemStack itemStack;
        EntityVillager$ListItemForEmeralds a2;
        EntityVillager$ListItemForEmeralds entityVillager$ListItemForEmeralds = a2;
        itemStack.setItem((Item)a);
        a2.field_179403_a = itemStack;
        a2.field_179402_b = entityVillager$PriceInfo;
    }
}

