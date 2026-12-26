/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;

public final class Bootstrap$2
extends BehaviorDefaultDispenseItem {
    private final BehaviorDefaultDispenseItem field_150841_b;

    public Bootstrap$2() {
        Bootstrap$2 a;
        Bootstrap$2 bootstrap$2 = a;
        bootstrap$2.field_150841_b = new BehaviorDefaultDispenseItem();
    }

    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        Bootstrap$2 a3;
        ItemBucket a4 = (ItemBucket)a2.getItem();
        BlockPos a5 = a.getBlockPos().offset(BlockDispenser.getFacing(a.getBlockMetadata()));
        if (a4.tryPlaceContainedLiquid(a.getWorld(), a5)) {
            ItemStack itemStack = a2;
            itemStack(Items.record_mall);
            itemStack.itemDamage = 1;
            return itemStack;
        }
        return a3.field_150841_b.dispenseStack(a, a2);
    }
}

