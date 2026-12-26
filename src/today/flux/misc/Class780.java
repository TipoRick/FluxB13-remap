/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$2$1;

public final class Class780
implements Iterable {
    public final BlockPos blockPos;
    public final BlockPos blockPos2;

    public Class780(BlockPos blockPos, BlockPos blockPos2) {
        Class780 a;
        a.blockPos = blockPos;
        a.blockPos2 = blockPos2;
    }

    public Iterator method2244() {
        Class780 a;
        return new BlockPos$2$1(a);
    }
}

