/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;

public class RecipeRepairItem
implements IRecipe {
    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        Object a2;
        ItemStack a3;
        int a4;
        ArrayList a5 = Lists.newArrayList();
        int n = a4 = 0;
        while (n < a.getWidth()) {
            block9: {
                block10: {
                    a3 = a.getStackInSlot(a4);
                    if (a3 == null) break block9;
                    ArrayList arrayList = a5;
                    arrayList.add(a3);
                    if (arrayList.size() <= 1) break block9;
                    a2 = (ItemStack)a5.get(0);
                    if (a3.getItem() != ((ItemStack)a2).getItem()) break block10;
                    if (((ItemStack)a2).itemDamage != 1) break block10;
                    if (a3.itemDamage == 1 && ((ItemStack)a2).getItem().isFull3D()) break block9;
                }
                return null;
            }
            n = ++a4;
        }
        if (a5.size() == 2) {
            ItemStack a6 = (ItemStack)a5.get(0);
            a3 = (ItemStack)a5.get(1);
            if (a6.getItem() == a3.getItem()) {
                if (a6.itemDamage == 1) {
                    if (a3.itemDamage == 1 && a6.getItem().isFull3D()) {
                        a2 = a6.getItem();
                        int a7 = ((Item)a2).getItemStackLimit() - a6.getMaxItemUseDuration();
                        int a8 = ((Item)a2).getItemStackLimit() - a3.getMaxItemUseDuration();
                        Object object = a2;
                        int a9 = a7 + a8 + ((Item)object).getItemStackLimit() * 5 / 100;
                        int a10 = ((Item)object).getItemStackLimit() - a9;
                        if (a10 < 0) {
                            a10 = 0;
                        }
                        return new ItemStack(a6.getItem(), 1, a10);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return null;
    }

    @Override
    public int getRecipeSize() {
        return 4;
    }

    @Override
    public ItemStack[] getRemainingItems(InventoryCrafting a) {
        int a2;
        ItemStack[] a3 = new ItemStack[a.getWidth()];
        int n = a2 = 0;
        while (n < a3.length) {
            ItemStack a4 = a.getStackInSlot(a2);
            if (a4 != null && a4.getItem().isDamageable()) {
                ItemStack itemStack;
                itemStack.setItem(a4.getItem().setFull3D());
                a3[a2] = itemStack;
            }
            n = ++a2;
        }
        return a3;
    }

    public RecipeRepairItem() {
        RecipeRepairItem a;
    }

    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        ArrayList a4 = Lists.newArrayList();
        int n = a3 = 0;
        while (n < a.getWidth()) {
            block5: {
                block6: {
                    ItemStack a5 = a.getStackInSlot(a3);
                    if (a5 == null) break block5;
                    ArrayList arrayList = a4;
                    arrayList.add(a5);
                    if (arrayList.size() <= 1) break block5;
                    ItemStack a6 = (ItemStack)a4.get(0);
                    if (a5.getItem() != a6.getItem()) break block6;
                    if (a6.itemDamage != 1) break block6;
                    if (a5.itemDamage == 1 && a6.getItem().isFull3D()) break block5;
                }
                return false;
            }
            n = ++a3;
        }
        if (a4.size() == 2) {
            return true;
        }
        return false;
    }
}

