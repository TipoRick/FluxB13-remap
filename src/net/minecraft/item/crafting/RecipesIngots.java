/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesIngots {
    private Object[][] recipeItems;

    public static String method2106(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        int n5 = 1 << 3 ^ 4;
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

    public RecipesIngots() {
        RecipesIngots a;
        Object[][] objectArrayArray = new Object[9][];
        Object[] objectArray = new Object[2];
        objectArray[0] = Blocks.brick_block;
        objectArray[1] = new ItemStack(Items.record_13, 9);
        objectArrayArray[0] = objectArray;
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = Blocks.iron_door;
        objectArray2[1] = new ItemStack(Items.magma_cream, 9);
        objectArrayArray[1] = objectArray2;
        Object[] objectArray3 = new Object[2];
        objectArray3[0] = Blocks.jungle_door;
        objectArray3[1] = new ItemStack(Items.blaze_powder, 9);
        objectArrayArray[2] = objectArray3;
        Object[] objectArray4 = new Object[2];
        objectArray4[0] = Blocks.furnace;
        objectArray4[1] = new ItemStack(Items.iron_sword, 9);
        objectArrayArray[3] = objectArray4;
        Object[] objectArray5 = new Object[2];
        objectArray5[0] = Blocks.stone_brick_stairs;
        objectArray5[1] = new ItemStack(Items.flint_and_steel, 9, EnumDyeColor.GREEN.getDyeDamage());
        objectArrayArray[4] = objectArray5;
        Object[] objectArray6 = new Object[2];
        objectArray6[0] = Blocks.diamond_block;
        objectArray6[1] = new ItemStack(Items.sign, 9);
        objectArrayArray[5] = objectArray6;
        Object[] objectArray7 = new Object[2];
        objectArray7[0] = Blocks.noteblock;
        objectArray7[1] = new ItemStack(Items.slime_ball, 9, 0);
        objectArrayArray[6] = objectArray7;
        Object[] objectArray8 = new Object[2];
        objectArray8[0] = Blocks.ladder;
        objectArray8[1] = new ItemStack(Items.fire_charge, 9);
        objectArrayArray[7] = objectArray8;
        Object[] objectArray9 = new Object[2];
        objectArray9[0] = Blocks.lit_redstone_ore;
        objectArray9[1] = new ItemStack(Items.hopper_minecart, 9);
        objectArrayArray[8] = objectArray9;
        a.recipeItems = objectArrayArray;
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager a) {
        ItemStack itemStack;
        RecipesIngots a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.recipeItems.length) {
            void a4;
            Block a5 = (Block)a2.recipeItems[a3][0];
            ItemStack itemStack2 = (ItemStack)a2.recipeItems[a3][1];
            Object[] objectArray = new Object[5];
            objectArray[0] = "###";
            objectArray[1] = "###";
            objectArray[2] = "###";
            objectArray[3] = Character.valueOf('#');
            objectArray[4] = a4;
            a.addRecipe(new ItemStack(a5), objectArray);
            Object[] objectArray2 = new Object[3];
            objectArray2[0] = "#";
            objectArray2[1] = Character.valueOf('#');
            objectArray2[2] = a5;
            a.addRecipe((ItemStack)a4, objectArray2);
            n = ++a3;
        }
        itemStack.setItem(Items.record_13);
        Object[] objectArray = new Object[5];
        objectArray[0] = "###";
        objectArray[1] = "###";
        objectArray[2] = "###";
        objectArray[3] = Character.valueOf('#');
        objectArray[4] = Items.cooked_porkchop;
        a.addRecipe(itemStack, objectArray);
        Object[] objectArray3 = new Object[3];
        objectArray3[0] = "#";
        objectArray3[1] = Character.valueOf('#');
        objectArray3[2] = Items.record_13;
        a.addRecipe(new ItemStack(Items.cooked_porkchop, 9), objectArray3);
    }
}

