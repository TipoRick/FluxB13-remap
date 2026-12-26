/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockOre
extends Block {
    @Override
    public int getDamageValue(World a, BlockPos a2) {
        return 0;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        BlockOre a4;
        if (a4 == Blocks.waterlily) {
            return Items.slime_ball;
        }
        if (a4 == Blocks.iron_bars) {
            return Items.blaze_powder;
        }
        if (a4 == Blocks.cobblestone) {
            return Items.flint_and_steel;
        }
        if (a4 == Blocks.bedrock) {
            return Items.iron_sword;
        }
        if (a4 == Blocks.jungle_fence) {
            return Items.golden_apple;
        }
        return Item.getItemFromBlock(a4);
    }

    @Override
    public int damageDropped(IBlockState a) {
        BlockOre a2;
        if (a2 == Blocks.cobblestone) {
            return EnumDyeColor.GREEN.getDyeDamage();
        }
        return 0;
    }

    public BlockOre() {
        a(Material.sponge.getMaterialMapColor());
        BlockOre a;
    }

    @Override
    public int quantityDropped(Random a) {
        BlockOre a2;
        if (a2 == Blocks.cobblestone) {
            return 4 + a.nextInt(5);
        }
        return 1;
    }

    @Override
    public int quantityDroppedWithBonus(int a, Random a2) {
        BlockOre a3;
        if (a > 0) {
            BlockOre blockOre = a3;
            if (Item.getItemFromBlock(a3) != blockOre.getItemDropped((IBlockState)blockOre.createBlockState().getValidStates().iterator().next(), a2, a)) {
                int a4 = a2.nextInt(a + 2) - 1;
                if (a4 < 0) {
                    a4 = 0;
                }
                return a3.quantityDropped(a2) * (a4 + 1);
            }
        }
        return a3.quantityDropped(a2);
    }

    public BlockOre(MapColor a) {
        BlockOre a2;
        BlockOre blockOre = a2;
        super(Material.sponge, a);
        blockOre.setCreativeTab(CreativeTabs.tabDecorations);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void dropBlockAsItemWithChance(World world, BlockPos blockPos, IBlockState iBlockState, float f, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        BlockOre a6;
        BlockOre blockOre = a6;
        super.dropBlockAsItemWithChance((World)a5, (BlockPos)a4, (IBlockState)a3, (float)a2, (int)a);
        if (blockOre.getItemDropped(iBlockState, a5.rand, (int)a) != Item.getItemFromBlock(a6)) {
            BlockOre blockOre2;
            int a7 = 0;
            if (a6 == Blocks.waterlily) {
                blockOre2 = a6;
                a7 = MathHelper.getRandomIntegerInRange(a5.rand, 0, 2);
            } else if (a6 == Blocks.iron_bars) {
                blockOre2 = a6;
                a7 = MathHelper.getRandomIntegerInRange(a5.rand, 3, 7);
            } else if (a6 == Blocks.bedrock) {
                blockOre2 = a6;
                a7 = MathHelper.getRandomIntegerInRange(a5.rand, 3, 7);
            } else if (a6 == Blocks.cobblestone) {
                blockOre2 = a6;
                a7 = MathHelper.getRandomIntegerInRange(a5.rand, 2, 5);
            } else {
                if (a6 == Blocks.jungle_fence) {
                    a7 = MathHelper.getRandomIntegerInRange(a5.rand, 2, 5);
                }
                blockOre2 = a6;
            }
            blockOre2.dropXpOnBlockBreak((World)a5, (BlockPos)a4, a7);
        }
    }
}

