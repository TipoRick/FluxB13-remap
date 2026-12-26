/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 */
package net.minecraft.util;

import com.google.common.collect.AbstractIterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$2;

public class BlockPos$1$1
extends AbstractIterator {
    private BlockPos lastReturned;
    public final BlockPos$2 blockPos$2;

    public BlockPos computeNext() {
        BlockPos$1$1 blockPos$1$1;
        BlockPos$1$1 a;
        if (a.lastReturned == null) {
            BlockPos$1$1 blockPos$1$12 = a;
            blockPos$1$12.lastReturned = blockPos$1$12.blockPos$2.field_179311_b;
            return blockPos$1$12.lastReturned;
        }
        BlockPos$1$1 blockPos$1$13 = a;
        if (blockPos$1$13.lastReturned.equals(blockPos$1$13.blockPos$2.field_179312_a)) {
            return (BlockPos)a.endOfData();
        }
        BlockPos$1$1 blockPos$1$14 = a;
        int a2 = blockPos$1$14.lastReturned.getY();
        int a3 = blockPos$1$14.lastReturned.getX();
        int a4 = blockPos$1$14.lastReturned.getZ();
        if (a2 < a.blockPos$2.field_179312_a.getY()) {
            blockPos$1$1 = a;
            ++a2;
        } else if (a3 < a.blockPos$2.field_179312_a.getX()) {
            BlockPos$1$1 blockPos$1$15 = a;
            blockPos$1$1 = blockPos$1$15;
            ++a3;
            a2 = blockPos$1$15.blockPos$2.field_179311_b.getY();
        } else {
            if (a4 < a.blockPos$2.field_179312_a.getZ()) {
                BlockPos$1$1 blockPos$1$16 = a;
                a2 = blockPos$1$16.blockPos$2.field_179311_b.getY();
                ++a4;
                a3 = blockPos$1$16.blockPos$2.field_179311_b.getX();
            }
            blockPos$1$1 = a;
        }
        blockPos$1$1.lastReturned = new BlockPos(a2, a3, a4);
        return a.lastReturned;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos$1$1(BlockPos$2 blockPos$2) {
        BlockPos$1$1 a;
        void a2;
        a.blockPos$2 = a2;
        a.lastReturned = null;
    }
}

