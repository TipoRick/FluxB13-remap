/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.RecipesBanners$RecipeAddPattern;
import net.minecraft.item.crafting.RecipesBanners$RecipeDuplicatePattern;

public class RecipesBanners {
    public RecipesBanners() {
        RecipesBanners a;
    }

    public static String method370(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = 1 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 1 << 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager a) {
        int n;
        EnumDyeColor[] enumDyeColorArray = EnumDyeColor.values();
        int n2 = enumDyeColorArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a2;
            EnumDyeColor enumDyeColor = enumDyeColorArray[n];
            Object[] objectArray = new Object[7];
            objectArray[0] = "###";
            objectArray[1] = "###";
            objectArray[2] = " | ";
            objectArray[3] = Character.valueOf('#');
            objectArray[4] = new ItemStack(Blocks.wall_sign, 1, a2.getMetadata());
            objectArray[5] = Character.valueOf('|');
            objectArray[6] = Items.golden_carrot;
            a.addRecipe(new ItemStack(Items.iron_ingot, 1, a2.getDyeDamage()), objectArray);
            n3 = ++n;
        }
        CraftingManager craftingManager = a;
        craftingManager.addRecipe(new RecipesBanners$RecipeDuplicatePattern(null));
        CraftingManager craftingManager2 = a;
        craftingManager.addRecipe(new RecipesBanners$RecipeAddPattern(null));
    }
}

