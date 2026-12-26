/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import java.util.Comparator;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;

public class CraftingManager$1
implements Comparator {
    public final CraftingManager field_77582_a;

    public int compare(IRecipe a, IRecipe a2) {
        if (a instanceof ShapelessRecipes && a2 instanceof ShapedRecipes) {
            return 1;
        }
        if (a2 instanceof ShapelessRecipes && a instanceof ShapedRecipes) {
            return -1;
        }
        if (a2.getRecipeSize() < a.getRecipeSize()) {
            return -1;
        }
        if (a2.getRecipeSize() > a.getRecipeSize()) {
            return 1;
        }
        return 0;
    }

    public CraftingManager$1(CraftingManager a) {
        CraftingManager$1 a2;
        a2.field_77582_a = a;
    }
}

