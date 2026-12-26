/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;

public class ShapelessRecipes
implements IRecipe {
    private final List recipeItems;
    private final ItemStack recipeOutput;

    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        ShapelessRecipes a4;
        ArrayList a5 = Lists.newArrayList((Iterable)a4.recipeItems);
        int n = a3 = 0;
        while (n < a.getHeight()) {
            int a6;
            int n2 = a6 = 0;
            while (n2 < a.getSizeInventory()) {
                ItemStack a7 = a.getStackInRowAndColumn(a6, a3);
                if (a7 != null) {
                    boolean bl;
                    block5: {
                        boolean a8 = false;
                        for (ItemStack a9 : a5) {
                            if (a7.getItem() != a9.getItem()) continue;
                            if (a9.getMetadata() != Short.MAX_VALUE && a7.getMetadata() != a9.getMetadata()) continue;
                            bl = a8 = true;
                            a5.remove(a9);
                            break block5;
                        }
                        bl = a8;
                    }
                    if (!bl) {
                        return false;
                    }
                }
                n2 = ++a6;
            }
            n = ++a3;
        }
        return a5.isEmpty();
    }

    @Override
    public ItemStack getRecipeOutput() {
        ShapelessRecipes a;
        return a.recipeOutput;
    }

    /*
     * WARNING - void declaration
     */
    public ShapelessRecipes(ItemStack itemStack, List list) {
        void a;
        ShapelessRecipes a2;
        ShapelessRecipes shapelessRecipes = a2;
        shapelessRecipes.recipeOutput = a;
        shapelessRecipes.recipeItems = list;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        ShapelessRecipes a2;
        return a2.recipeOutput.copy();
    }

    @Override
    public int getRecipeSize() {
        ShapelessRecipes a;
        return a.recipeItems.size();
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
}

