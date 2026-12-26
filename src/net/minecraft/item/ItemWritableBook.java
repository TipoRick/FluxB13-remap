/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemWritableBook
extends Item {
    public static boolean isNBTValid(NBTTagCompound a) {
        int a2;
        if (a == null) {
            return false;
        }
        if (!a.hasKey("pages", 9)) {
            return false;
        }
        NBTTagList a3 = a.getTagList("pages", 8);
        int n = a2 = 0;
        while (n < a3.getTagType()) {
            String a4 = a3.getStringTagAt(a2);
            if (a4 == null) {
                return false;
            }
            if (a4.length() > Short.MAX_VALUE) {
                return false;
            }
            n = ++a2;
        }
        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemWritableBook a4;
        EntityPlayer entityPlayer = a3;
        ItemStack itemStack = a;
        entityPlayer.displayGUIBook(itemStack);
        entityPlayer.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return itemStack;
    }

    public ItemWritableBook() {
        ItemWritableBook a;
        ItemWritableBook itemWritableBook = a;
        itemWritableBook.setMaxStackSize(1);
    }
}

