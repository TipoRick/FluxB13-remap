/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockGravel
extends BlockFalling {
    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.stoneColor;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        BlockGravel a4;
        if (a3 > 3) {
            a3 = 3;
        }
        if (a2.nextInt(10 - a3 * 3) == 0) {
            return Items.cauldron;
        }
        return Item.getItemFromBlock(a4);
    }

    public BlockGravel() {
        BlockGravel a;
    }
}

