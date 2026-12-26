/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 */
package net.minecraft.util;

import com.google.common.collect.AbstractIterator;
import net.minecraft.util.BlockPos$MutableBlockPos;
import today.flux.misc.Class780;

public class BlockPos$2$1
extends AbstractIterator {
    private BlockPos$MutableBlockPos theBlockPos;
    public final Class780 class780;

    public BlockPos$MutableBlockPos computeNext() {
        BlockPos$2$1 blockPos$2$1;
        BlockPos$2$1 a;
        if (a.theBlockPos == null) {
            a.theBlockPos = new BlockPos$MutableBlockPos(a.class780.blockPos.getY(), a.class780.blockPos.getX(), a.class780.blockPos.getZ());
            return a.theBlockPos;
        }
        BlockPos$2$1 blockPos$2$12 = a;
        if (blockPos$2$12.theBlockPos.equals(blockPos$2$12.class780.blockPos2)) {
            return (BlockPos$MutableBlockPos)a.endOfData();
        }
        BlockPos$2$1 blockPos$2$13 = a;
        int a2 = blockPos$2$13.theBlockPos.getY();
        int a3 = blockPos$2$13.theBlockPos.getX();
        int a4 = blockPos$2$13.theBlockPos.getZ();
        if (a2 < a.class780.blockPos2.getY()) {
            blockPos$2$1 = a;
            ++a2;
        } else if (a3 < a.class780.blockPos2.getX()) {
            BlockPos$2$1 blockPos$2$14 = a;
            blockPos$2$1 = blockPos$2$14;
            ++a3;
            a2 = blockPos$2$14.class780.blockPos.getY();
        } else {
            if (a4 < a.class780.blockPos2.getZ()) {
                BlockPos$2$1 blockPos$2$15 = a;
                a2 = blockPos$2$15.class780.blockPos.getY();
                ++a4;
                a3 = blockPos$2$15.class780.blockPos.getX();
            }
            blockPos$2$1 = a;
        }
        BlockPos$MutableBlockPos.access$102(blockPos$2$1.theBlockPos, a2);
        BlockPos$MutableBlockPos.access$002(a.theBlockPos, a3);
        BlockPos$MutableBlockPos.access$202(a.theBlockPos, a4);
        return a.theBlockPos;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos$2$1(Class780 class780) {
        BlockPos$2$1 a;
        void a2;
        a.class780 = a2;
        a.theBlockPos = null;
    }
}

