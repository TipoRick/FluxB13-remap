/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$1$1;

public final class BlockPos$2
implements Iterable {
    public final BlockPos field_179312_a;
    public final BlockPos field_179311_b;

    public Iterator iterator() {
        BlockPos$2 a;
        return new BlockPos$1$1(a);
    }

    public BlockPos$2(BlockPos blockPos, BlockPos blockPos2) {
        BlockPos$2 a;
        a.field_179311_b = blockPos;
        a.field_179312_a = blockPos2;
    }
}

