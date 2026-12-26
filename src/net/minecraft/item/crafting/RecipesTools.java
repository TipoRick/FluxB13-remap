/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesTools {
    private String[][] recipePatterns;
    private Object[][] recipeItems;

    public static String method352(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 5;
        int n5 = 5 << 4 ^ 5;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager a) {
        ItemStack itemStack;
        int a2;
        int n = a2 = 0;
        while (true) {
            int a3;
            RecipesTools a4;
            if (n >= a4.recipeItems[0].length) break;
            Object a5 = a4.recipeItems[0][a2];
            int n2 = a3 = 0;
            while (true) {
                void a6;
                ItemStack itemStack2;
                if (n2 >= a4.recipeItems.length - 1) break;
                Item item = (Item)a4.recipeItems[a3 + 1][a2];
                itemStack2.setItem((Item)a6);
                Object[] objectArray = new Object[5];
                objectArray[0] = a4.recipePatterns[a3];
                objectArray[1] = Character.valueOf('#');
                objectArray[2] = Items.golden_carrot;
                objectArray[3] = Character.valueOf('X');
                objectArray[4] = a5;
                a.addRecipe(itemStack2, objectArray);
                n2 = ++a3;
            }
            n = ++a2;
        }
        itemStack.setItem(Items.shears);
        Object[] objectArray = new Object[4];
        objectArray[0] = " #";
        objectArray[1] = "# ";
        objectArray[2] = Character.valueOf('#');
        objectArray[3] = Items.magma_cream;
        a.addRecipe(itemStack, objectArray);
    }

    public RecipesTools() {
        RecipesTools a;
        String[][] stringArrayArray = new String[4][];
        String[] stringArray = new String[3];
        stringArray[0] = "XXX";
        stringArray[1] = " # ";
        stringArray[2] = " # ";
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "X";
        stringArray2[1] = "#";
        stringArray2[2] = "#";
        stringArrayArray[1] = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "XX";
        stringArray3[1] = "X#";
        stringArray3[2] = " #";
        stringArrayArray[2] = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[0] = "XX";
        stringArray4[1] = " #";
        stringArray4[2] = " #";
        stringArrayArray[3] = stringArray4;
        a.recipePatterns = stringArrayArray;
        Object[][] objectArrayArray = new Object[5][];
        Object[] objectArray = new Object[5];
        objectArray[0] = Blocks.dark_oak_fence;
        objectArray[1] = Blocks.barrier;
        objectArray[2] = Items.magma_cream;
        objectArray[3] = Items.blaze_powder;
        objectArray[4] = Items.record_13;
        objectArrayArray[0] = objectArray;
        Object[] objectArray2 = new Object[5];
        objectArray2[0] = Items.netherbrick;
        objectArray2[1] = Items.diamond_hoe;
        objectArray2[2] = Items.cookie;
        objectArray2[3] = Items.pumpkin_pie;
        objectArray2[4] = Items.blaze_rod;
        objectArrayArray[1] = objectArray2;
        Object[] objectArray3 = new Object[5];
        objectArray3[0] = Items.golden_axe;
        objectArray3[1] = Items.stone_sword;
        objectArray3[2] = Items.cooked_mutton;
        objectArray3[3] = Items.birch_door;
        objectArray3[4] = Items.gold_nugget;
        objectArrayArray[2] = objectArray3;
        Object[] objectArray4 = new Object[5];
        objectArray4[0] = Items.redstone;
        objectArray4[1] = Items.ender_pearl;
        objectArray4[2] = Items.iron_hoe;
        objectArray4[3] = Items.banner;
        objectArray4[4] = Items.spider_eye;
        objectArrayArray[3] = objectArray4;
        Object[] objectArray5 = new Object[5];
        objectArray5[0] = Items.carrot;
        objectArray5[1] = Items.bread;
        objectArray5[2] = Items.pumpkin_seeds;
        objectArray5[3] = Items.iron_horse_armor;
        objectArray5[4] = Items.lead;
        objectArrayArray[4] = objectArray5;
        a.recipeItems = objectArrayArray;
    }
}

