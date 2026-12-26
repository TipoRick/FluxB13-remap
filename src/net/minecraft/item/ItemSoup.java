/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemSoup
extends ItemFood {
    @Override
    public ItemStack onItemUseFinish(ItemStack a, World a2, EntityPlayer a3) {
        ItemStack itemStack;
        ItemSoup a4;
        super.onItemRightClick(a, a2, a3);
        itemStack.setItem(Items.bed);
        return itemStack;
    }

    /*
     * WARNING - void declaration
     */
    public ItemSoup(int n) {
        void a;
        ItemSoup a2;
        ItemSoup itemSoup = a2;
        super((int)a, false);
        itemSoup.setMaxStackSize(1);
    }
}

