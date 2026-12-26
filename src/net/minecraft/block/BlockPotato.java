/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockCrops;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockPotato
extends BlockCrops {
    @Override
    public Item getSeed() {
        return Items.firework_charge;
    }

    @Override
    public Item getCrop() {
        return Items.firework_charge;
    }

    public BlockPotato() {
        BlockPotato a;
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        BlockPotato a6;
        World world = a;
        super.dropBlockAsItemWithChance(world, a2, a3, a4, a5);
        if (!world.scheduledUpdatesAreImmediate) {
            if ((Integer)a3.getValue(AGE) >= 7) {
                if (a.rand.nextInt(50) == 0) {
                    ItemStack itemStack;
                    itemStack.setItem(Items.golden_shovel);
                    BlockPotato.spawnAsEntity(a, a2, itemStack);
                }
            }
        }
    }
}

