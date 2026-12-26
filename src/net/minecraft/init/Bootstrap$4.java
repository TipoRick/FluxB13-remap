/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockTNT;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public final class Bootstrap$4
extends BehaviorDefaultDispenseItem {
    private boolean field_150839_b = true;

    @Override
    public void playDispenseSound(IBlockSource a) {
        Bootstrap$4 a2;
        if (a2.field_150839_b) {
            a.getWorld().playAuxSFX(1000, a.getBlockPos(), 0);
            return;
        }
        a.getWorld().playAuxSFX(1001, a.getBlockPos(), 0);
    }

    public Bootstrap$4() {
        Bootstrap$4 a;
    }

    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        BlockPos a3;
        IBlockSource iBlockSource = a;
        World a4 = iBlockSource.getWorld();
        if (a4.isBlockFullCube(a3 = iBlockSource.getBlockPos().offset(BlockDispenser.getFacing(a.getBlockMetadata())))) {
            a4.setBlockState(a3, Blocks.fire.getDefaultState());
            if (a2.attemptDamageItem(1, a4.rand)) {
                a2.itemDamage = 0;
                return a2;
            }
        } else {
            if (a4.getBlockState(a3).getBlock() == Blocks.air) {
                Blocks.air.onBlockDestroyedByPlayer(a4, a3, Blocks.air.getDefaultState().withProperty(BlockTNT.EXPLODE, Boolean.valueOf(true)));
                a4.canLightningStrike(a3);
                return a2;
            }
            a.field_150839_b = false;
        }
        return a2;
    }
}

