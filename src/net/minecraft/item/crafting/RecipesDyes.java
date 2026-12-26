/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class RecipesDyes {
    public static String method257(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 3;
        int cfr_ignored_0 = 2 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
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

    public void addRecipes(CraftingManager a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            if (n >= 16) break;
            Object[] objectArray = new Object[2];
            objectArray[0] = new ItemStack(Items.flint_and_steel, 1, 15 - a2);
            objectArray[1] = new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 0);
            a.addShapelessRecipe(new ItemStack(Blocks.wall_sign, 1, a2), objectArray);
            Object[] objectArray2 = new Object[7];
            objectArray2[0] = "###";
            objectArray2[1] = "#X#";
            objectArray2[2] = "###";
            objectArray2[3] = Character.valueOf('#');
            objectArray2[4] = new ItemStack(Blocks.dark_oak_stairs);
            objectArray2[5] = Character.valueOf('X');
            objectArray2[6] = new ItemStack(Items.flint_and_steel, 1, a2);
            a.addRecipe(new ItemStack(Blocks.end_portal_frame, 8, 15 - a2), objectArray2);
            Object[] objectArray3 = new Object[7];
            objectArray3[0] = "###";
            objectArray3[1] = "#X#";
            objectArray3[2] = "###";
            objectArray3[3] = Character.valueOf('#');
            objectArray3[4] = new ItemStack(Blocks.rail);
            objectArray3[5] = Character.valueOf('X');
            objectArray3[6] = new ItemStack(Items.flint_and_steel, 1, a2);
            a.addRecipe(new ItemStack(Blocks.stained_glass, 8, 15 - a2), objectArray3);
            ItemStack itemStack = new ItemStack(Blocks.stained_glass_pane, 16, a2);
            Object[] objectArray4 = new Object[4];
            objectArray4[0] = "###";
            objectArray4[1] = "###";
            objectArray4[2] = Character.valueOf('#');
            ItemStack itemStack2 = new ItemStack(Blocks.stained_glass, 1, a2);
            objectArray4[3] = itemStack2;
            a.addRecipe(itemStack, objectArray4);
            n = ++a2;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = new ItemStack(Blocks.yellow_flower, 1, BlockFlower$EnumFlowerType.ALLIUM.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.LIME.getDyeDamage()), objectArray);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.BLUE_ORCHID.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage()), objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = Items.boat;
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 3, EnumDyeColor.RED.getDyeDamage()), objectArray6);
        Object[] objectArray7 = new Object[2];
        objectArray7[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        objectArray7[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.BLUE.getDyeDamage()), objectArray7);
        Object[] objectArray8 = new Object[2];
        objectArray8[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        objectArray8[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.LIME.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.GRAY.getDyeDamage()), objectArray8);
        Object[] objectArray9 = new Object[2];
        objectArray9[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.MAGENTA.getDyeDamage());
        objectArray9[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.PURPLE.getDyeDamage()), objectArray9);
        Object[] objectArray10 = new Object[2];
        objectArray10[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.SILVER.getDyeDamage());
        objectArray10[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.BROWN.getDyeDamage()), objectArray10);
        Object[] objectArray11 = new Object[2];
        objectArray11[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BROWN.getDyeDamage());
        objectArray11[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.BLACK.getDyeDamage()), objectArray11);
        Object[] objectArray12 = new Object[3];
        objectArray12[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.SILVER.getDyeDamage());
        objectArray12[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        objectArray12[2] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 3, EnumDyeColor.BLACK.getDyeDamage()), objectArray12);
        Object[] objectArray13 = new Object[2];
        objectArray13[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage());
        objectArray13[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.ORANGE.getDyeDamage()), objectArray13);
        Object[] objectArray14 = new Object[2];
        objectArray14[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage());
        objectArray14[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.MAGENTA.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.LIGHT_BLUE.getDyeDamage()), objectArray14);
        Object[] objectArray15 = new Object[2];
        objectArray15[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage());
        objectArray15[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.YELLOW.getDyeDamage()), objectArray15);
        Object[] objectArray16 = new Object[2];
        objectArray16[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.YELLOW.getDyeDamage());
        objectArray16[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLUE.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.CYAN.getDyeDamage()), objectArray16);
        Object[] objectArray17 = new Object[3];
        objectArray17[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage());
        objectArray17[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        objectArray17[2] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLUE.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 3, EnumDyeColor.CYAN.getDyeDamage()), objectArray17);
        Object[] objectArray18 = new Object[4];
        objectArray18[0] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage());
        objectArray18[1] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        objectArray18[2] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage());
        objectArray18[3] = new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.RED.getDyeDamage());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 4, EnumDyeColor.CYAN.getDyeDamage()), objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.DANDELION.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.ORANGE.getDyeDamage()), objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.WHITE_TULIP.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.CYAN.getDyeDamage()), objectArray20);
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.POPPY.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLACK.getDyeDamage()), objectArray21);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.PINK_TULIP.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.PINK.getDyeDamage()), objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.HOUSTONIA.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GRAY.getDyeDamage()), objectArray23);
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.ORANGE_TULIP.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLACK.getDyeDamage()), objectArray24);
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.OXEYE_DAISY.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLUE.getDyeDamage()), objectArray25);
        Object[] objectArray26 = new Object[1];
        objectArray26[0] = new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.RED_TULIP.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.BLACK.getDyeDamage()), objectArray26);
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = new ItemStack(Blocks.double_plant, 1, BlockDoublePlant$EnumPlantType.ROSE.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.LIME.getDyeDamage()), objectArray27);
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = new ItemStack(Blocks.double_plant, 1, BlockDoublePlant$EnumPlantType.GRASS.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.CYAN.getDyeDamage()), objectArray28);
        Object[] objectArray29 = new Object[1];
        objectArray29[0] = new ItemStack(Blocks.double_plant, 1, BlockDoublePlant$EnumPlantType.SYRINGA.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.PINK.getDyeDamage()), objectArray29);
        Object[] objectArray30 = new Object[1];
        objectArray30[0] = new ItemStack(Blocks.double_plant, 1, BlockDoublePlant$EnumPlantType.FERN.getMeta());
        a.addShapelessRecipe(new ItemStack(Items.flint_and_steel, 2, EnumDyeColor.BLUE.getDyeDamage()), objectArray30);
        int n2 = a2 = 0;
        while (true) {
            if (n2 >= 16) break;
            ItemStack itemStack = new ItemStack(Blocks.anvil, 3, a2);
            Object[] objectArray31 = new Object[3];
            objectArray31[0] = "##";
            objectArray31[1] = Character.valueOf('#');
            ItemStack itemStack3 = new ItemStack(Blocks.wall_sign, 1, a2);
            objectArray31[2] = itemStack3;
            a.addRecipe(itemStack, objectArray31);
            n2 = ++a2;
        }
    }

    public RecipesDyes() {
        RecipesDyes a;
    }
}

