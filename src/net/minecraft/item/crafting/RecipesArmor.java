/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesArmor {
    private Item[][] recipeItems;
    private String[][] recipePatterns;

    public RecipesArmor() {
        RecipesArmor a;
        String[][] stringArrayArray = new String[4][];
        String[] stringArray = new String[2];
        stringArray[0] = "XXX";
        stringArray[1] = "X X";
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "X X";
        stringArray2[1] = "XXX";
        stringArray2[2] = "XXX";
        stringArrayArray[1] = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "XXX";
        stringArray3[1] = "X X";
        stringArray3[2] = "X X";
        stringArrayArray[2] = stringArray3;
        String[] stringArray4 = new String[2];
        stringArray4[0] = "X X";
        stringArray4[1] = "X X";
        stringArrayArray[3] = stringArray4;
        a.recipePatterns = stringArrayArray;
        Item[][] itemArrayArray = new Item[5][];
        Item[] itemArray = new Item[4];
        itemArray[0] = Items.nether_star;
        itemArray[1] = Items.magma_cream;
        itemArray[2] = Items.blaze_powder;
        itemArray[3] = Items.record_13;
        itemArrayArray[0] = itemArray;
        Item[] itemArray2 = new Item[4];
        itemArray2[0] = Items.iron_helmet;
        itemArray2[1] = Items.golden_chestplate;
        itemArray2[2] = Items.diamond_boots;
        itemArray2[3] = Items.golden_leggings;
        itemArrayArray[1] = itemArray2;
        Item[] itemArray3 = new Item[4];
        itemArray3[0] = Items.iron_leggings;
        itemArray3[1] = Items.leather_chestplate;
        itemArray3[2] = Items.diamond_helmet;
        itemArray3[3] = Items.golden_boots;
        itemArrayArray[2] = itemArray3;
        Item[] itemArray4 = new Item[4];
        itemArray4[0] = Items.leather_leggings;
        itemArray4[1] = Items.leather_helmet;
        itemArray4[2] = Items.iron_boots;
        itemArray4[3] = Items.chainmail_boots;
        itemArrayArray[3] = itemArray4;
        Item[] itemArray5 = new Item[4];
        itemArray5[0] = Items.golden_helmet;
        itemArray5[1] = Items.leather_boots;
        itemArray5[2] = Items.diamond_chestplate;
        itemArray5[3] = Items.chainmail_leggings;
        itemArrayArray[4] = itemArray5;
        a.recipeItems = itemArrayArray;
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            int a3;
            RecipesArmor a4;
            if (n >= a4.recipeItems[0].length) break;
            Item a5 = a4.recipeItems[0][a2];
            int n2 = a3 = 0;
            while (true) {
                void a6;
                ItemStack itemStack;
                if (n2 >= a4.recipeItems.length - 1) break;
                Item item = a4.recipeItems[a3 + 1][a2];
                itemStack.setItem((Item)a6);
                Object[] objectArray = new Object[3];
                objectArray[0] = a4.recipePatterns[a3];
                objectArray[1] = Character.valueOf('X');
                objectArray[2] = a5;
                a.addRecipe(itemStack, objectArray);
                n2 = ++a3;
            }
            n = ++a2;
        }
    }

    public static String method338(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 1;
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
}

