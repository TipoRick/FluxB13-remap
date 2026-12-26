/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public final class Bootstrap$5
extends BehaviorDefaultDispenseItem {
    private boolean field_150838_b = true;

    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        Bootstrap$5 a3;
        if (EnumDyeColor.RED == EnumDyeColor.byDyeDamage(a2.getMetadata())) {
            BlockPos a4;
            IBlockSource iBlockSource = a;
            World a5 = iBlockSource.getWorld();
            if (ItemDye.applyBonemeal(a2, a5, a4 = iBlockSource.getBlockPos().offset(BlockDispenser.getFacing(a.getBlockMetadata())))) {
                if (!a5.scheduledUpdatesAreImmediate) {
                    a5.playAuxSFX(2005, a4, 0);
                    return a2;
                }
            } else {
                a3.field_150838_b = false;
            }
            return a2;
        }
        return super.dispense(a, a2);
    }

    @Override
    public void playDispenseSound(IBlockSource a) {
        Bootstrap$5 a2;
        if (a2.field_150838_b) {
            a.getWorld().playAuxSFX(1000, a.getBlockPos(), 0);
            return;
        }
        a.getWorld().playAuxSFX(1001, a.getBlockPos(), 0);
    }

    public Bootstrap$5() {
        Bootstrap$5 a;
    }
}

