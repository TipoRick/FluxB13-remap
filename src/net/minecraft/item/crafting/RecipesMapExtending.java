/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class RecipesMapExtending
extends ShapedRecipes {
    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        RecipesMapExtending a4;
        if (!super.matches(a, a2)) {
            return false;
        }
        ItemStack a5 = null;
        int n = a3 = 0;
        while (n < a.getWidth() && a5 == null) {
            ItemStack a6 = a.getStackInSlot(a3);
            if (a6 != null && a6.getItem() == Items.filled_map) {
                a5 = a6;
            }
            n = ++a3;
        }
        if (a5 == null) {
            return false;
        }
        MapData a22 = Items.filled_map.getMapData(a5, a2);
        if (a22 == null) {
            return false;
        }
        if (a22.scale < 4) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        int a2;
        ItemStack a3 = null;
        int n = a2 = 0;
        while (n < a.getWidth() && a3 == null) {
            ItemStack a4 = a.getStackInSlot(a2);
            if (a4 != null && a4.getItem() == Items.filled_map) {
                a3 = a4;
            }
            n = ++a2;
        }
        a3 = a3.copy();
        a3.itemDamage = 1;
        if (a3.getTagCompound() == null) {
            a3.readFromNBT(new NBTTagCompound());
        }
        ItemStack itemStack = a3;
        itemStack.getTagCompound().setBoolean("map_is_scaling", true);
        return itemStack;
    }

    public RecipesMapExtending() {
        RecipesMapExtending a;
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3;
        ItemStack itemStack4;
        ItemStack itemStack5;
        ItemStack itemStack6;
        ItemStack itemStack7;
        ItemStack itemStack8;
        ItemStack[] itemStackArray = new ItemStack[9];
        itemStack8.setItem(Items.gunpowder);
        itemStackArray[0] = itemStack8;
        itemStack7.setItem(Items.gunpowder);
        itemStackArray[1] = itemStack7;
        itemStack6.setItem(Items.gunpowder);
        itemStackArray[2] = itemStack6;
        itemStack5.setItem(Items.gunpowder);
        itemStackArray[3] = itemStack5;
        itemStackArray[4] = new ItemStack(Items.filled_map, 0, Short.MAX_VALUE);
        itemStack4.setItem(Items.gunpowder);
        itemStackArray[5] = itemStack4;
        itemStack3.setItem(Items.gunpowder);
        itemStackArray[6] = itemStack3;
        itemStack2.setItem(Items.gunpowder);
        itemStackArray[7] = itemStack2;
        itemStack.setItem(Items.gunpowder);
        itemStackArray[8] = itemStack;
        super(3, 3, itemStackArray, new ItemStack(Items.map, 0, 0));
    }
}

