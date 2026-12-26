/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public final class Bootstrap$6
extends BehaviorDefaultDispenseItem {
    public Bootstrap$6() {
        Bootstrap$6 a;
    }

    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a2) {
        IBlockSource iBlockSource = a;
        World a3 = iBlockSource.getWorld();
        BlockPos a4 = iBlockSource.getBlockPos().offset(BlockDispenser.getFacing(a.getBlockMetadata()));
        EntityTNTPrimed a5 = new EntityTNTPrimed(a3, (double)a4.getY() + 0.5, a4.getX(), (double)a4.getZ() + 0.5, null);
        ItemStack itemStack = a2;
        a3.spawnEntityInWorld(a5);
        a3.playSoundAtEntity(a5, "game.tnt.primed", 1.0f, 1.0f);
        --itemStack.itemDamage;
        return itemStack;
    }
}

