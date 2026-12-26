/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesFood {
    public RecipesFood() {
        RecipesFood a;
    }

    /*
     * WARNING - void declaration
     */
    public void addRecipes(CraftingManager craftingManager) {
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3;
        ItemStack itemStack4;
        ItemStack itemStack5;
        ItemStack itemStack6;
        ItemStack itemStack7;
        ItemStack itemStack8;
        void a;
        ItemStack itemStack9;
        itemStack9.setItem(Items.diamond_axe);
        Object[] objectArray = new Object[3];
        objectArray[0] = Blocks.red_mushroom;
        objectArray[1] = Blocks.brown_mushroom;
        objectArray[2] = Items.bed;
        a.addShapelessRecipe(itemStack9, objectArray);
        Object[] objectArray2 = new Object[5];
        objectArray2[0] = "#X#";
        objectArray2[1] = Character.valueOf('X');
        objectArray2[2] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.WHITE.getDyeDamage());
        objectArray2[3] = Character.valueOf('#');
        objectArray2[4] = Items.fire_charge;
        a.addRecipe(new ItemStack(Items.compass, 8), objectArray2);
        itemStack8.setItem(Items.iron_shovel);
        Object[] objectArray3 = new Object[13];
        objectArray3[0] = " R ";
        objectArray3[1] = "CPM";
        objectArray3[2] = " B ";
        objectArray3[3] = Character.valueOf('R');
        itemStack7.setItem(Items.poisonous_potato);
        objectArray3[4] = itemStack7;
        objectArray3[5] = Character.valueOf('C');
        objectArray3[6] = Items.flower_pot;
        objectArray3[7] = Character.valueOf('P');
        objectArray3[8] = Items.record_mellohi;
        objectArray3[9] = Character.valueOf('M');
        objectArray3[10] = Blocks.red_mushroom;
        objectArray3[11] = Character.valueOf('B');
        objectArray3[12] = Items.bed;
        a.addRecipe(itemStack8, objectArray3);
        itemStack6.setItem(Items.iron_shovel);
        Object[] objectArray4 = new Object[13];
        objectArray4[0] = " R ";
        objectArray4[1] = "CPD";
        objectArray4[2] = " B ";
        objectArray4[3] = Character.valueOf('R');
        itemStack5.setItem(Items.poisonous_potato);
        objectArray4[4] = itemStack5;
        objectArray4[5] = Character.valueOf('C');
        objectArray4[6] = Items.flower_pot;
        objectArray4[7] = Character.valueOf('P');
        objectArray4[8] = Items.record_mellohi;
        objectArray4[9] = Character.valueOf('D');
        objectArray4[10] = Blocks.brown_mushroom;
        objectArray4[11] = Character.valueOf('B');
        objectArray4[12] = Items.bed;
        a.addRecipe(itemStack6, objectArray4);
        Object[] objectArray5 = new Object[5];
        objectArray5[0] = "MMM";
        objectArray5[1] = "MMM";
        objectArray5[2] = "MMM";
        objectArray5[3] = Character.valueOf('M');
        objectArray5[4] = Items.name_tag;
        a.addRecipe(new ItemStack(Blocks.redstone_ore), objectArray5);
        itemStack4.setItem(Items.wheat);
        Object[] objectArray6 = new Object[3];
        objectArray6[0] = "M";
        objectArray6[1] = Character.valueOf('M');
        objectArray6[2] = Items.name_tag;
        a.addRecipe(itemStack4, objectArray6);
        Object[] objectArray7 = new Object[3];
        objectArray7[0] = "M";
        objectArray7[1] = Character.valueOf('M');
        objectArray7[2] = Blocks.sandstone;
        a.addRecipe(new ItemStack(Items.bowl, 4), objectArray7);
        itemStack3.setItem(Items.egg);
        Object[] objectArray8 = new Object[3];
        objectArray8[0] = Blocks.sandstone;
        objectArray8[1] = Items.record_blocks;
        objectArray8[2] = Items.experience_bottle;
        a.addShapelessRecipe(itemStack3, objectArray8);
        itemStack2.setItem(Items.stone_shovel);
        Object[] objectArray9 = new Object[3];
        objectArray9[0] = Items.golden_hoe;
        objectArray9[1] = Blocks.red_mushroom;
        objectArray9[2] = Items.record_blocks;
        a.addShapelessRecipe(itemStack2, objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = Items.bucket;
        a.addShapelessRecipe(new ItemStack(Items.comparator, 2), objectArray10);
        itemStack.setItem(Items.baked_potato);
        Object[] objectArray11 = new Object[2];
        objectArray11[0] = Items.comparator;
        objectArray11[1] = Items.hopper_minecart;
        a.addShapelessRecipe(itemStack, objectArray11);
    }

    public static String method415(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 4 << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 2;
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

