/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.client.gui.GuiKeyBindingList$1;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.world.World;

public class RecipesBanners$RecipeDuplicatePattern
implements IRecipe {
    private RecipesBanners$RecipeDuplicatePattern() {
        RecipesBanners$RecipeDuplicatePattern a;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        int a2;
        int n = a2 = 0;
        while (n < a.getWidth()) {
            ItemStack a3 = a.getStackInSlot(a2);
            if (a3 != null && TileEntityBanner.getBaseColor(a3) > 0) {
                a3.copy().itemDamage = 1;
                return a3.copy();
            }
            n = ++a2;
        }
        return null;
    }

    public RecipesBanners$RecipeDuplicatePattern(GuiKeyBindingList$1 a) {
        a2();
        RecipesBanners$RecipeDuplicatePattern a2;
    }

    @Override
    public ItemStack[] getRemainingItems(InventoryCrafting a) {
        int a2;
        ItemStack[] a3 = new ItemStack[a.getWidth()];
        int n = a2 = 0;
        while (n < a3.length) {
            ItemStack a4 = a.getStackInSlot(a2);
            if (a4 != null) {
                if (a4.getItem().isDamageable()) {
                    ItemStack itemStack;
                    itemStack.setItem(a4.getItem().setFull3D());
                    a3[a2] = itemStack;
                } else if (a4.isItemEnchantable() && TileEntityBanner.getBaseColor(a4) > 0) {
                    a3[a2] = a4.copy();
                    a3[a2].itemDamage = 1;
                }
            }
            n = ++a2;
        }
        return a3;
    }

    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        int a3;
        ItemStack a4 = null;
        ItemStack a5 = null;
        int n = a3 = 0;
        while (n < a.getWidth()) {
            ItemStack a6 = a.getStackInSlot(a3);
            if (a6 != null) {
                if (a6.getItem() != Items.iron_ingot) {
                    return false;
                }
                if (a4 != null && a5 != null) {
                    return false;
                }
                ItemStack itemStack = a6;
                int a7 = TileEntityBanner.getPatterns(itemStack);
                boolean a8 = TileEntityBanner.getBaseColor(itemStack) > 0;
                if (a4 != null) {
                    if (a8) {
                        return false;
                    }
                    if (a7 != TileEntityBanner.getPatterns(a4)) {
                        return false;
                    }
                    a5 = a6;
                } else if (a5 != null) {
                    if (!a8) {
                        return false;
                    }
                    if (a7 != TileEntityBanner.getPatterns(a5)) {
                        return false;
                    }
                    a4 = a6;
                } else if (a8) {
                    a4 = a6;
                } else {
                    a5 = a4;
                }
            }
            n = ++a3;
        }
        if (a4 != null && a5 != null) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return null;
    }

    @Override
    public int getRecipeSize() {
        return 2;
    }
}

