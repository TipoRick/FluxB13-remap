/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.item.crafting;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood$FishType;
import net.minecraft.item.ItemStack;

public class FurnaceRecipes {
    private static final FurnaceRecipes smeltingBase = new FurnaceRecipes();
    private Map smeltingList;
    private Map experienceList;

    public void addSmeltingRecipeForBlock(Block a, ItemStack a2, float a3) {
        FurnaceRecipes a4;
        a4.addSmelting(Item.getItemFromBlock(a), a2, a3);
    }

    public Map getSmeltingList() {
        FurnaceRecipes a;
        return a.smeltingList;
    }

    public static FurnaceRecipes instance() {
        return smeltingBase;
    }

    private FurnaceRecipes() {
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3;
        int n;
        ItemStack itemStack4;
        ItemStack itemStack5;
        ItemStack itemStack6;
        ItemStack itemStack7;
        ItemStack itemStack8;
        ItemStack itemStack9;
        ItemStack itemStack10;
        ItemStack itemStack11;
        ItemStack itemStack12;
        ItemStack itemStack13;
        ItemStack itemStack14;
        ItemStack itemStack15;
        FurnaceRecipes a;
        FurnaceRecipes furnaceRecipes = a;
        furnaceRecipes.smeltingList = Maps.newHashMap();
        furnaceRecipes.experienceList = Maps.newHashMap();
        itemStack15.setItem(Items.magma_cream);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.nether_brick_stairs, itemStack15, 0.7f);
        itemStack14.setItem(Items.record_13);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.slime_block, itemStack14, 1.0f);
        itemStack13.setItem(Items.blaze_powder);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.iron_bars, itemStack13, 1.0f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.sand, new ItemStack(Blocks.rail), 0.1f);
        itemStack12.setItem(Items.diamond);
        furnaceRecipes.addSmelting(Items.writable_book, itemStack12, 0.35f);
        itemStack11.setItem(Items.prismarine_shard);
        furnaceRecipes.addSmelting(Items.minecart, itemStack11, 0.35f);
        itemStack10.setItem(Items.cake);
        furnaceRecipes.addSmelting(Items.water_bucket, itemStack10, 0.35f);
        itemStack9.setItem(Items.poisonous_potato);
        furnaceRecipes.addSmelting(Items.flint, itemStack9, 0.35f);
        itemStack8.setItem(Items.leather);
        furnaceRecipes.addSmelting(Items.diamond_sword, itemStack8, 0.35f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.barrier, new ItemStack(Blocks.torch), 0.1f);
        FurnaceRecipes furnaceRecipes2 = a;
        furnaceRecipes.addSmeltingRecipe(new ItemStack(Blocks.lit_redstone_lamp, 1, BlockStoneBrick.MOSSY_META), new ItemStack(Blocks.lit_redstone_lamp, 1, BlockStoneBrick.CHISELED_META), 0.1f);
        itemStack7.setItem(Items.clock);
        furnaceRecipes.addSmelting(Items.quartz, itemStack7, 0.3f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.flower_pot, new ItemStack(Blocks.dark_oak_stairs), 0.35f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.cactus, new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.MAGENTA.getDyeDamage()), 0.2f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.mossy_cobblestone, new ItemStack(Items.slime_ball, 1, 1), 0.15f);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.spruce_fence_gate, new ItemStack(Items.slime_ball, 1, 1), 0.15f);
        itemStack6.setItem(Items.iron_sword);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.bedrock, itemStack6, 1.0f);
        itemStack5.setItem(Items.record_mellohi);
        furnaceRecipes.addSmelting(Items.firework_charge, itemStack5, 0.35f);
        itemStack4.setItem(Items.cooked_beef);
        furnaceRecipes.addSmeltingRecipeForBlock(Blocks.detector_rail, itemStack4, 0.1f);
        FurnaceRecipes furnaceRecipes3 = a;
        furnaceRecipes.addSmeltingRecipe(new ItemStack(Blocks.red_mushroom_block, 1, 1), new ItemStack(Blocks.red_mushroom_block, 1, 0), 0.15f);
        ItemFishFood$FishType[] itemFishFood$FishTypeArray = ItemFishFood$FishType.values();
        int n2 = itemFishFood$FishTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemFishFood$FishType a2 = itemFishFood$FishTypeArray[n];
            if (a2.canCook()) {
                a.addSmeltingRecipe(new ItemStack(Items.brick, 1, a2.getUncookedHealAmount()), new ItemStack(Items.snowball, 1, a2.getUncookedHealAmount()), 0.35f);
            }
            n3 = ++n;
        }
        FurnaceRecipes furnaceRecipes4 = a;
        itemStack3.setItem(Items.slime_ball);
        furnaceRecipes4.addSmeltingRecipeForBlock(Blocks.waterlily, itemStack3, 0.1f);
        itemStack2.setItem(Items.sign);
        furnaceRecipes4.addSmeltingRecipeForBlock(Blocks.hay_block, itemStack2, 0.7f);
        furnaceRecipes4.addSmeltingRecipeForBlock(Blocks.cobblestone, new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage()), 0.2f);
        itemStack.setItem(Items.golden_apple);
        furnaceRecipes4.addSmeltingRecipeForBlock(Blocks.jungle_fence, itemStack, 0.2f);
    }

    private boolean compareItemStacks(ItemStack a, ItemStack a2) {
        if (a2.getItem() == a.getItem()) {
            if (a2.getMetadata() == Short.MAX_VALUE || a2.getMetadata() == a.getMetadata()) {
                return true;
            }
        }
        return false;
    }

    public float getSmeltingExperience(ItemStack a) {
        FurnaceRecipes a2;
        for (Map.Entry a3 : a2.experienceList.entrySet()) {
            if (!a2.compareItemStacks(a, (ItemStack)a3.getKey())) continue;
            return ((Float)a3.getValue()).floatValue();
        }
        return 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public void addSmelting(Item item, ItemStack itemStack, float f) {
        void a;
        void a2;
        void a3;
        FurnaceRecipes a4;
        a4.addSmeltingRecipe(new ItemStack((Item)a3, 1, Short.MAX_VALUE), (ItemStack)a2, (float)a);
    }

    public ItemStack getSmeltingResult(ItemStack a) {
        FurnaceRecipes a2;
        for (Map.Entry a3 : a2.smeltingList.entrySet()) {
            if (!a2.compareItemStacks(a, (ItemStack)a3.getKey())) continue;
            return (ItemStack)a3.getValue();
        }
        return null;
    }

    public void addSmeltingRecipe(ItemStack a, ItemStack a2, float a3) {
        FurnaceRecipes a4;
        a4.smeltingList.put(a, a2);
        a4.experienceList.put(a2, Float.valueOf(a3));
    }
}

