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

public class EntityVillager$ItemAndEmeraldToItem
implements EntityVillager$ITradeList {
    public ItemStack field_179411_a;
    public ItemStack field_179410_c;
    public EntityVillager$PriceInfo field_179409_b;
    public EntityVillager$PriceInfo field_179408_d;

    @Override
    public void modifyMerchantRecipeList(MerchantRecipeList a, Random a2) {
        ItemStack itemStack;
        EntityVillager$ItemAndEmeraldToItem a3;
        int a4 = 1;
        if (a3.field_179408_d != null) {
            a4 = a3.field_179408_d.getPrice(a2);
        }
        int a5 = 1;
        if (a3.field_179409_b != null) {
            a5 = a3.field_179409_b.getPrice(a2);
        }
        ItemStack itemStack2 = new ItemStack(a3.field_179410_c.getItem(), a4, a3.field_179410_c.getMetadata());
        itemStack.setItem(Items.iron_sword);
        a.add(new MerchantRecipe(itemStack2, itemStack, new ItemStack(a3.field_179411_a.getItem(), a5, a3.field_179411_a.getMetadata())));
    }

    /*
     * WARNING - void declaration
     */
    public EntityVillager$ItemAndEmeraldToItem(Item item, EntityVillager$PriceInfo entityVillager$PriceInfo, Item item2, EntityVillager$PriceInfo entityVillager$PriceInfo2) {
        void a;
        ItemStack itemStack;
        void a2;
        void a3;
        ItemStack itemStack2;
        EntityVillager$ItemAndEmeraldToItem a4;
        EntityVillager$ItemAndEmeraldToItem entityVillager$ItemAndEmeraldToItem = a4;
        EntityVillager$ItemAndEmeraldToItem entityVillager$ItemAndEmeraldToItem2 = a4;
        itemStack2.setItem((Item)a3);
        entityVillager$ItemAndEmeraldToItem2.field_179410_c = itemStack2;
        entityVillager$ItemAndEmeraldToItem.field_179408_d = a2;
        EntityVillager$ItemAndEmeraldToItem entityVillager$ItemAndEmeraldToItem3 = a4;
        itemStack.setItem((Item)a);
        entityVillager$ItemAndEmeraldToItem.field_179411_a = itemStack;
        entityVillager$ItemAndEmeraldToItem.field_179409_b = entityVillager$PriceInfo2;
    }
}

