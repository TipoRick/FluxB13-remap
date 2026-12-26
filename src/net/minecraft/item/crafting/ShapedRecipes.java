/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ShapedRecipes
implements IRecipe {
    private final ItemStack[] recipeItems;
    private final int recipeWidth;
    private final int recipeHeight;
    private boolean copyIngredientNBT;
    private final ItemStack recipeOutput;

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        ShapedRecipes a2;
        ShapedRecipes shapedRecipes = a2;
        ItemStack a3 = shapedRecipes.getRecipeOutput().copy();
        if (shapedRecipes.copyIngredientNBT) {
            int a4;
            int n = a4 = 0;
            while (n < a.getWidth()) {
                ItemStack a5 = a.getStackInSlot(a4);
                if (a5 != null && a5.isItemEnchantable()) {
                    a3.readFromNBT((NBTTagCompound)a5.getTagCompound().copy());
                }
                n = ++a4;
            }
        }
        return a3;
    }

    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        int n = a3 = 0;
        while (true) {
            int a4;
            ShapedRecipes a5;
            if (n > 3 - a5.recipeHeight) break;
            int n2 = a4 = 0;
            while (true) {
                if (n2 > 3 - a5.recipeWidth) break;
                if (a5.checkMatch(a, a3, a4, true)) {
                    return true;
                }
                if (a5.checkMatch(a, a3, a4, false)) {
                    return true;
                }
                n2 = ++a4;
            }
            n = ++a3;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ShapedRecipes(int n, int n2, ItemStack[] itemStackArray, ItemStack itemStack) {
        void a;
        void a2;
        void a3;
        ShapedRecipes a4;
        ShapedRecipes shapedRecipes = a4;
        ShapedRecipes shapedRecipes2 = a4;
        shapedRecipes2.recipeHeight = a3;
        shapedRecipes2.recipeWidth = a2;
        shapedRecipes.recipeItems = a;
        shapedRecipes.recipeOutput = itemStack;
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
    public ItemStack getRecipeOutput() {
        ShapedRecipes a;
        return a.recipeOutput;
    }

    @Override
    public int getRecipeSize() {
        ShapedRecipes a;
        ShapedRecipes shapedRecipes = a;
        return shapedRecipes.recipeHeight * shapedRecipes.recipeWidth;
    }

    /*
     * Unable to fully structure code
     */
    private boolean checkMatch(InventoryCrafting a, int a, int a, boolean a) {
        v0 = a = 0;
        while (true) {
            if (v0 >= 3) break;
            v1 = a = 0;
            while (true) {
                if (v1 >= 3) break;
                a = a - a;
                a = a - a;
                a = null;
                if (a < 0 || a < 0 || a >= a.recipeHeight || a >= a.recipeWidth) ** GOTO lbl27
                if (a) {
                    v2 = a;
                    a = v2.recipeItems[v2.recipeHeight - a - 1 + a * a.recipeHeight];
                    v3 = a;
                } else {
                    a = a.recipeItems[a + a * a.recipeHeight];
lbl27:
                    // 2 sources

                    v3 = a;
                }
                a = v3.getStackInRowAndColumn(a, a);
                if (a != null || a != null) {
                    if (a == null && a != null || a != null && a == null) {
                        return false;
                    }
                    if (a.getItem() != a.getItem()) {
                        return false;
                    }
                    if (a.getMetadata() != 32767 && a.getMetadata() != a.getMetadata()) {
                        return false;
                    }
                }
                v1 = ++a;
            }
            v0 = ++a;
        }
        return true;
    }
}

