/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public class Chunk$2
implements Callable {
    public final Chunk field_177456_b;
    public final BlockPos field_177457_a;

    /*
     * WARNING - void declaration
     */
    public Chunk$2(Chunk chunk, BlockPos blockPos) {
        Chunk$2 a;
        void a2;
        a.field_177456_b = a2;
        a.field_177457_a = blockPos;
    }

    public String call() throws Exception {
        Chunk$2 a;
        return CrashReportCategory.getCoordinateInfo(a.field_177457_a);
    }
}

