/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import today.flux.misc.Class3097;

public final class BlockPos$1
implements Iterable {
    public final BlockPos field_179307_a;
    public final BlockPos field_179306_b;

    public Iterator iterator() {
        BlockPos$1 a;
        return new Class3097(a);
    }

    public BlockPos$1(BlockPos blockPos, BlockPos blockPos2) {
        BlockPos$1 a;
        a.field_179306_b = blockPos;
        a.field_179307_a = blockPos2;
    }
}

