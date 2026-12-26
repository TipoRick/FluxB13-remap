/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesWeapons {
    private Object[][] recipeItems;
    private String[][] recipePatterns;

    public static String method43(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 2 << 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 5);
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

    public RecipesWeapons() {
        RecipesWeapons a;
        String[][] stringArrayArray = new String[1][];
        String[] stringArray = new String[3];
        stringArray[0] = "X";
        stringArray[1] = "X";
        stringArray[2] = "#";
        stringArrayArray[0] = stringArray;
        a.recipePatterns = stringArrayArray;
        Object[][] objectArrayArray = new Object[2][];
        Object[] objectArray = new Object[5];
        objectArray[0] = Blocks.dark_oak_fence;
        objectArray[1] = Blocks.barrier;
        objectArray[2] = Items.magma_cream;
        objectArray[3] = Items.blaze_powder;
        objectArray[4] = Items.record_13;
        objectArrayArray[0] = objectArray;
        Object[] objectArray2 = new Object[5];
        objectArray2[0] = Items.rabbit_foot;
        objectArray2[1] = Items.record_wait;
        objectArray2[2] = Items.painting;
        objectArray2[3] = Items.prismarine_crystals;
        objectArray2[4] = Items.glowstone_dust;
        objectArrayArray[1] = objectArray2;
        a.recipeItems = objectArrayArray;
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            int a3;
            RecipesWeapons a4;
            if (n >= a4.recipeItems[0].length) break;
            Object a5 = a4.recipeItems[0][a2];
            int n2 = a3 = 0;
            while (true) {
                void a6;
                ItemStack itemStack;
                if (n2 >= a4.recipeItems.length - 1) break;
                Item item = (Item)a4.recipeItems[a3 + 1][a2];
                itemStack.setItem((Item)a6);
                Object[] objectArray = new Object[5];
                objectArray[0] = a4.recipePatterns[a3];
                objectArray[1] = Character.valueOf('#');
                objectArray[2] = Items.golden_carrot;
                objectArray[3] = Character.valueOf('X');
                objectArray[4] = a5;
                a.addRecipe(itemStack, objectArray);
                n2 = ++a3;
            }
            n = ++a2;
        }
        Object[] objectArray = new Object[7];
        objectArray[0] = " #X";
        objectArray[1] = "# X";
        objectArray[2] = " #X";
        objectArray[3] = Character.valueOf('X');
        objectArray[4] = Items.acacia_door;
        objectArray[5] = Character.valueOf('#');
        objectArray[6] = Items.golden_carrot;
        a.addRecipe(new ItemStack(Items.bow, 1), objectArray);
        Object[] objectArray2 = new Object[9];
        objectArray2[0] = "X";
        objectArray2[1] = "#";
        objectArray2[2] = "Y";
        objectArray2[3] = Character.valueOf('Y');
        objectArray2[4] = Items.apple;
        objectArray2[5] = Character.valueOf('X');
        objectArray2[6] = Items.cauldron;
        objectArray2[7] = Character.valueOf('#');
        objectArray2[8] = Items.golden_carrot;
        a.addRecipe(new ItemStack(Items.repeater, 4), objectArray2);
    }
}

