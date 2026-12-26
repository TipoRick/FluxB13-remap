/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;

public class RecipesMapCloning
implements IRecipe {
    public RecipesMapCloning() {
        RecipesMapCloning a;
    }

    @Override
    public int getRecipeSize() {
        return 9;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return null;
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

    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        int a4 = 0;
        ItemStack a5 = null;
        int n = a3 = 0;
        while (n < a.getWidth()) {
            ItemStack a6 = a.getStackInSlot(a3);
            if (a6 != null) {
                if (a6.getItem() == Items.filled_map) {
                    if (a5 != null) {
                        return false;
                    }
                    a5 = a6;
                } else {
                    if (a6.getItem() != Items.map) {
                        return false;
                    }
                    ++a4;
                }
            }
            n = ++a3;
        }
        if (a5 != null && a4 > 0) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        int a2;
        int a3 = 0;
        ItemStack a4 = null;
        int n = a2 = 0;
        while (n < a.getWidth()) {
            ItemStack a5 = a.getStackInSlot(a2);
            if (a5 != null) {
                if (a5.getItem() == Items.filled_map) {
                    if (a4 != null) {
                        return null;
                    }
                    a4 = a5;
                } else {
                    if (a5.getItem() != Items.map) {
                        return null;
                    }
                    ++a3;
                }
            }
            n = ++a2;
        }
        if (a4 != null) {
            if (a3 >= 1) {
                ItemStack a6 = new ItemStack(Items.filled_map, a3 + 1, a4.getMetadata());
                if (a4.hasEffect()) {
                    a6.setStackDisplayName(a4.getDisplayName());
                }
                return a6;
            }
        }
        return null;
    }
}

